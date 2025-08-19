package cn.ever.cloud.sdk;

/* loaded from: classes5.dex */
public final class StrategyConfig {
    public final Integer downloadConcurrent;
    public final Integer downloadFailedRetry;
    public final Long maxUploadFileBytes;
    public final Long maxUploadVideoDuration;
    public final Integer uploadConcurrent;
    public final Integer uploadFailedRetry;

    public final Integer getDownloadConcurrent() {
        return this.downloadConcurrent;
    }

    public final Integer getDownloadFailedRetry() {
        return this.downloadFailedRetry;
    }

    public final Long getMaxUploadFileBytes() {
        return this.maxUploadFileBytes;
    }

    public final Long getMaxUploadVideoDuration() {
        return this.maxUploadVideoDuration;
    }

    public final Integer getUploadConcurrent() {
        return this.uploadConcurrent;
    }

    public final Integer getUploadFailedRetry() {
        return this.uploadFailedRetry;
    }

    public static final class Builder {
        public final StrategyConfig build() {
            return new StrategyConfig(null, null, null, null, null, null);
        }
    }

    public StrategyConfig(Integer num, Integer num2, Integer num3, Integer num4, Long l, Long l2) {
        this.uploadConcurrent = num;
        this.uploadFailedRetry = num2;
        this.downloadConcurrent = num3;
        this.downloadFailedRetry = num4;
        this.maxUploadFileBytes = l;
        this.maxUploadVideoDuration = l2;
    }
}
