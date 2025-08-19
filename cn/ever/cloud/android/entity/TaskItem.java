package cn.ever.cloud.android.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TaskItem {
    public final String assetId;
    public final String completePath;
    public final Integer errCode;
    public final String errMsg;
    public final int state;
    public final String taskKey;

    private Object[] getObjects() {
        return new Object[]{this.taskKey, this.assetId, Integer.valueOf(this.state), this.errCode, this.errMsg, this.completePath};
    }

    public final TaskItem copy(String taskKey, String assetId, int i, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        return new TaskItem(taskKey, assetId, i, num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TaskItem) {
            return CheckNpe.checkEqual(((TaskItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TaskItem:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final String getCompletePath() {
        return this.completePath;
    }

    public final Integer getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final int getState() {
        return this.state;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public TaskItem(String taskKey, String assetId, int i, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        this.taskKey = taskKey;
        this.assetId = assetId;
        this.state = i;
        this.errCode = num;
        this.errMsg = str;
        this.completePath = str2;
    }
}
