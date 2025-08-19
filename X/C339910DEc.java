package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339910DEc {
    public final C0D2E LIZ;
    public final C0DE8 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C339910DEc)) {
            return false;
        }
        C339910DEc c339910DEc = (C339910DEc) obj;
        return Intrinsics.areEqual(this.LIZ, c339910DEc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c339910DEc.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0DE8 c0de8 = this.LIZIZ;
        return iHashCode + (c0de8 == null ? 0 : c0de8.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductFeedHeaderVO(headerBanner=");
        sb.append(this.LIZ);
        sb.append(", anchorInflowFeedItem=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C339910DEc(C0D2E headerBanner, C0DE8 c0de8) {
        Intrinsics.checkNotNullParameter(headerBanner, "headerBanner");
        this.LIZ = headerBanner;
        this.LIZIZ = c0de8;
    }
}
