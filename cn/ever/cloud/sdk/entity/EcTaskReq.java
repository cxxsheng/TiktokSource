package cn.ever.cloud.sdk.entity;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes6.dex */
public final class EcTaskReq {
    public final String downloadSavePath;
    public final String taskKey;
    public final List<String> uniformIds;
    public final Boolean useMobile;

    public final String getDownloadSavePath() {
        return this.downloadSavePath;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final List<String> getUniformIds() {
        return this.uniformIds;
    }

    public final Boolean getUseMobile() {
        return this.useMobile;
    }

    public static final class Builder {
        public String downloadSavePath;
        public Boolean useMobile;
        public List<String> assetIds = CollectionsKt__CollectionsKt.emptyList();
        public String taskKey = String.valueOf(Random.Default.nextLong());

        public final EcTaskReq build() {
            return new EcTaskReq(this.taskKey, this.assetIds, this.useMobile, this.downloadSavePath);
        }

        public final Builder assets(List<String> assetIds) {
            Intrinsics.checkNotNullParameter(assetIds, "assetIds");
            this.assetIds = assetIds;
            return this;
        }

        public final Builder downloadSavePath(String downloadSavePath) {
            Intrinsics.checkNotNullParameter(downloadSavePath, "downloadSavePath");
            this.downloadSavePath = downloadSavePath;
            return this;
        }

        public final Builder taskKey(String taskKey) {
            Intrinsics.checkNotNullParameter(taskKey, "taskKey");
            this.taskKey = taskKey;
            return this;
        }

        public final Builder useMobile(boolean z) {
            this.useMobile = Boolean.valueOf(z);
            return this;
        }
    }

    public EcTaskReq(String str, List<String> list, Boolean bool, String str2) {
        this.taskKey = str;
        this.uniformIds = list;
        this.useMobile = bool;
        this.downloadSavePath = str2;
    }
}
