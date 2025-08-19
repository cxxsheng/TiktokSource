package X;

import android.graphics.drawable.Drawable;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHighlightMaskBitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016400cRn {
    public final Drawable LIZ;
    public final NearbyHighlightMaskBitmap LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1016400cRn)) {
            return false;
        }
        C1016400cRn c1016400cRn = (C1016400cRn) obj;
        return Intrinsics.areEqual(this.LIZ, c1016400cRn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1016400cRn.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        NearbyHighlightMaskBitmap nearbyHighlightMaskBitmap = this.LIZIZ;
        return iHashCode + (nearbyHighlightMaskBitmap == null ? 0 : nearbyHighlightMaskBitmap.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawableWrapper(drawable=");
        sb.append(this.LIZ);
        sb.append(", highlightMaskBitmap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1016400cRn(Drawable drawable, NearbyHighlightMaskBitmap nearbyHighlightMaskBitmap) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.LIZ = drawable;
        this.LIZIZ = nearbyHighlightMaskBitmap;
    }
}
