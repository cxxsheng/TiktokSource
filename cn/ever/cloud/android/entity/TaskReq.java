package cn.ever.cloud.android.entity;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TaskReq {
    public final List<String> assetIds;
    public String downloadFolder;
    public final String taskKey;
    public final Boolean useMobile;

    public final List<String> getAssetIds() {
        return this.assetIds;
    }

    public final String getDownloadFolder() {
        return this.downloadFolder;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final Boolean getUseMobile() {
        return this.useMobile;
    }

    public static final class Builder {
        public List<String> assetIds = CollectionsKt__CollectionsKt.emptyList();
        public String downloadFolder;
        public String taskKey;
        public Boolean useMobile;

        public final TaskReq build() {
            String str = this.taskKey;
            Intrinsics.checkNotNull(str);
            return new TaskReq(str, this.assetIds, this.useMobile, this.downloadFolder);
        }

        public final Builder downloadFolder(String str) {
            this.downloadFolder = str;
            return this;
        }

        public final Builder useMobile(Boolean bool) {
            this.useMobile = bool;
            return this;
        }

        public final Builder assets(List<String> assetIds) {
            Intrinsics.checkNotNullParameter(assetIds, "assetIds");
            this.assetIds = assetIds;
            return this;
        }

        public final Builder taskKey(String taskKey) {
            Intrinsics.checkNotNullParameter(taskKey, "taskKey");
            this.taskKey = taskKey;
            return this;
        }
    }

    public final void setDownloadFolder(String str) {
        this.downloadFolder = str;
    }

    public TaskReq(String str, List<String> list, Boolean bool, String str2) {
        this.taskKey = str;
        this.assetIds = list;
        this.useMobile = bool;
        this.downloadFolder = str2;
    }
}
