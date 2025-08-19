package cn.ever.cloud.android.persistence.table;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DbUploadTaskItem {
    public final String assetId;
    public final Long cloudId;
    public final boolean deleteOnEnd;
    public final Integer errorCode;
    public final String errorMessage;
    public final long groupId;
    public final String groupKey;
    public final long id;
    public final String itemKey;
    public final long linkId;
    public final String path;
    public final Integer pauseReason;
    public final boolean predefineAlbumEdit;
    public final int state;
    public final long tagId;
    public final String uri;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.id), this.assetId, this.path, this.uri, Long.valueOf(this.tagId), Long.valueOf(this.linkId), this.itemKey, Long.valueOf(this.groupId), this.groupKey, Integer.valueOf(this.state), this.cloudId, this.errorCode, this.errorMessage, this.pauseReason, Boolean.valueOf(this.predefineAlbumEdit), Boolean.valueOf(this.deleteOnEnd)};
    }

    public final DbUploadTaskItem copy(long j, String assetId, String str, String str2, long j2, long j3, String itemKey, long j4, String groupKey, int i, Long l, Integer num, String str3, Integer num2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        return new DbUploadTaskItem(j, assetId, str, str2, j2, j3, itemKey, j4, groupKey, i, l, num, str3, num2, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DbUploadTaskItem) {
            return CheckNpe.checkEqual(((DbUploadTaskItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DbUploadTaskItem:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final Long getCloudId() {
        return this.cloudId;
    }

    public final boolean getDeleteOnEnd() {
        return this.deleteOnEnd;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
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

    public final String getItemKey() {
        return this.itemKey;
    }

    public final long getLinkId() {
        return this.linkId;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getPauseReason() {
        return this.pauseReason;
    }

    public final boolean getPredefineAlbumEdit() {
        return this.predefineAlbumEdit;
    }

    public final int getState() {
        return this.state;
    }

    public final long getTagId() {
        return this.tagId;
    }

    public final String getUri() {
        return this.uri;
    }

    public DbUploadTaskItem(long j, String assetId, String str, String str2, long j2, long j3, String itemKey, long j4, String groupKey, int i, Long l, Integer num, String str3, Integer num2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        this.id = j;
        this.assetId = assetId;
        this.path = str;
        this.uri = str2;
        this.tagId = j2;
        this.linkId = j3;
        this.itemKey = itemKey;
        this.groupId = j4;
        this.groupKey = groupKey;
        this.state = i;
        this.cloudId = l;
        this.errorCode = num;
        this.errorMessage = str3;
        this.pauseReason = num2;
        this.predefineAlbumEdit = z;
        this.deleteOnEnd = z2;
    }
}
