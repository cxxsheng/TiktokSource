package X;

import cn.ever.cloud.sdk.entity.EcAsset;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Khl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C528780Khl {
    public EcAsset LIZ;
    public final String LIZIZ;

    public final int LIZ() {
        return this.LIZ.getHeight();
    }

    public final String LIZIZ() {
        return this.LIZ.getMime();
    }

    public final String LIZLLL() {
        return this.LIZ.getThumbnailUrl();
    }

    public final int LJ() {
        return this.LIZ.getWidth();
    }

    public final boolean LJFF() {
        return this.LIZ.hasCloud();
    }

    public final boolean LJII() {
        return this.LIZ.isVideo();
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public final String LIZJ() {
        String uri = this.LIZ.getUri();
        if (uri == null) {
            return this.LIZ.getPath();
        }
        return uri;
    }

    public final boolean LJI() {
        if (this.LIZ.getMediaId() == null) {
            return false;
        }
        return EcFileUtils.LIZ(LIZJ());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Hold EcAsset(hash): ");
        sb.append(this.LIZ.hashCode());
        sb.append(" assetInfo: assetId = ");
        sb.append(this.LIZIZ);
        sb.append(", uriPath: ");
        sb.append(LIZJ());
        sb.append(", previewUrl: ");
        sb.append(this.LIZ.getPreviewUrl());
        sb.append(" thumbnailUrl: ");
        sb.append(this.LIZ.getThumbnailUrl());
        sb.append(" hasCloud: ");
        sb.append(this.LIZ.hasCloud());
        return StringBuilderCache.release(sb);
    }

    public C528780Khl(EcAsset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.LIZ = asset;
        this.LIZIZ = asset.getAssetId();
    }

    public final boolean equals(Object obj) {
        C528780Khl c528780Khl;
        if ((obj instanceof C528780Khl) && (c528780Khl = (C528780Khl) obj) != null) {
            return Intrinsics.areEqual(c528780Khl.LIZIZ, this.LIZIZ);
        }
        return false;
    }
}
