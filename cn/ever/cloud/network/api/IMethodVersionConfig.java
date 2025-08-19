package cn.ever.cloud.network.api;

/* loaded from: classes6.dex */
public interface IMethodVersionConfig {

    public static final class DefaultImpls {
        public static String ofGetAssetEnc(IMethodVersionConfig iMethodVersionConfig) {
            return null;
        }

        public static String ofGetUpdates(IMethodVersionConfig iMethodVersionConfig) {
            return null;
        }

        public static String ofGetVideoPlayer(IMethodVersionConfig iMethodVersionConfig) {
            return null;
        }

        public static String ofPostSyncCommand(IMethodVersionConfig iMethodVersionConfig) {
            return null;
        }

        public static String ofUploadComplete(IMethodVersionConfig iMethodVersionConfig) {
            return null;
        }

        public static String ofUploadState(IMethodVersionConfig iMethodVersionConfig) {
            return null;
        }
    }

    String ofGetAssetEnc();

    String ofGetUpdates();

    String ofGetVideoPlayer();

    String ofPostSyncCommand();

    String ofUploadComplete();

    String ofUploadState();
}
