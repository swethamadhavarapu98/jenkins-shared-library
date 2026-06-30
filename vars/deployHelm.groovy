def call(String imageName) {

    sh """
        helm upgrade --install sampleapp ./helm/sampleapp \
        --set image.repository=${imageName} \
        --set image.tag=latest

        kubectl rollout status deployment/jenkins-pipeline-demo --timeout=120s
        kubectl get pods
        kubectl get svc
    """
}
