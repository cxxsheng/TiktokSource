package cn.ever.cloud.android.services.upload;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadMedia {
    public final String assetId;
    public final boolean deleteOnEnd;
    public final String itemKey;
    public final long linkId;
    public final String path;
    public final boolean predefineAlbumEdit;
    public final long tagId;
    public final String uri;

    private Object[] getObjects() {
        return new Object[]{this.assetId, this.path, this.uri, Long.valueOf(this.tagId), Long.valueOf(this.linkId), this.itemKey, Boolean.valueOf(this.predefineAlbumEdit), Boolean.valueOf(this.deleteOnEnd)};
    }

    public final UploadMedia copy(String assetId, String str, String str2, long j, long j2, String itemKey, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        return new UploadMedia(assetId, str, str2, j, j2, itemKey, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadMedia) {
            return CheckNpe.checkEqual(((UploadMedia) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UploadMedia:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final boolean getDeleteOnEnd() {
        return this.deleteOnEnd;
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

    public final boolean getPredefineAlbumEdit() {
        return this.predefineAlbumEdit;
    }

    public final long getTagId() {
        return this.tagId;
    }

    public final String getUri() {
        return this.uri;
    }

    public UploadMedia(String assetId, String str, String str2, long j, long j2, String itemKey, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        this.assetId = assetId;
        this.path = str;
        this.uri = str2;
        this.tagId = j;
        this.linkId = j2;
        this.itemKey = itemKey;
        this.predefineAlbumEdit = z;
        this.deleteOnEnd = z2;
    }
}
