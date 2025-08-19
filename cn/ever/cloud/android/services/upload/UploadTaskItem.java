package cn.ever.cloud.android.services.upload;

import cn.ever.cloud.android.services.task.entity.PauseReason;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.utils.error.EpError;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadTaskItem {
    public final Long cloudId;
    public final EpError error;
    public final long groupId;
    public final String groupKey;
    public final long id;
    public final UploadMedia media;
    public final PauseReason pauseReason;
    public final TaskState status;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.id), this.media, Long.valueOf(this.groupId), this.groupKey, this.status, this.cloudId, this.error, this.pauseReason};
    }

    public final UploadTaskItem copy(long j, UploadMedia media, long j2, String groupKey, TaskState status, Long l, EpError epError, PauseReason pauseReason) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        Intrinsics.checkNotNullParameter(status, "status");
        return new UploadTaskItem(j, media, j2, groupKey, status, l, epError, pauseReason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadTaskItem) {
            return CheckNpe.checkEqual(((UploadTaskItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UploadTaskItem:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Long getCloudId() {
        return this.cloudId;
    }

    public final EpError getError() {
        return this.error;
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final long getId() {
        return this.id;
    }

    public final UploadMedia getMedia() {
        return this.media;
    }

    public final PauseReason getPauseReason() {
        return this.pauseReason;
    }

    public final TaskState getStatus() {
        return this.status;
    }

    public UploadTaskItem(long j, UploadMedia media, long j2, String groupKey, TaskState status, Long l, EpError epError, PauseReason pauseReason) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = j;
        this.media = media;
        this.groupId = j2;
        this.groupKey = groupKey;
        this.status = status;
        this.cloudId = l;
        this.error = epError;
        this.pauseReason = pauseReason;
    }
}
