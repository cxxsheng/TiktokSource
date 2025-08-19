package cn.ever.cloud.android.services.download;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DownloadMedia {
    public final long cloudId;
    public boolean downloadPass;
    public final String itemKey;
    public final String md5;
    public final long size;
    public final String targetPath;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.cloudId), this.itemKey, this.md5, Long.valueOf(this.size), this.targetPath};
    }

    public final DownloadMedia copy(long j, String itemKey, String md5, long j2, String targetPath) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        return new DownloadMedia(j, itemKey, md5, j2, targetPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DownloadMedia) {
            return CheckNpe.checkEqual(((DownloadMedia) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DownloadMedia:%s,%s,%s,%s,%s", getObjects());
    }

    public final long getCloudId() {
        return this.cloudId;
    }

    public final boolean getDownloadPass() {
        return this.downloadPass;
    }

    public final String getItemKey() {
        return this.itemKey;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getTargetPath() {
        return this.targetPath;
    }

    public final void setDownloadPass(boolean z) {
        this.downloadPass = z;
    }

    public DownloadMedia(long j, String itemKey, String md5, long j2, String targetPath) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        this.cloudId = j;
        this.itemKey = itemKey;
        this.md5 = md5;
        this.size = j2;
        this.targetPath = targetPath;
    }
}
