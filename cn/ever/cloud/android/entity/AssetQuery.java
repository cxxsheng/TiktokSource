package cn.ever.cloud.android.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AssetQuery {
    public final long albumId;
    public final PageParams pageParams;

    private Object[] getObjects() {
        return new Object[]{this.pageParams, Long.valueOf(this.albumId)};
    }

    public final AssetQuery copy(PageParams pageParams, long j) {
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        return new AssetQuery(pageParams, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AssetQuery) {
            return CheckNpe.checkEqual(((AssetQuery) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AssetQuery:%s,%s", getObjects());
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final PageParams getPageParams() {
        return this.pageParams;
    }

    public AssetQuery(PageParams pageParams, long j) {
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.pageParams = pageParams;
        this.albumId = j;
    }
}
