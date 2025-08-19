package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810090x5w {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final C1353630lDi LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1810090x5w)) {
            return false;
        }
        C1810090x5w c1810090x5w = (C1810090x5w) obj;
        return Intrinsics.areEqual(this.LIZ, c1810090x5w.LIZ) && this.LIZIZ == c1810090x5w.LIZIZ && this.LIZJ == c1810090x5w.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1810090x5w.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C1353630lDi c1353630lDi = this.LIZLLL;
        return iHashCode + (c1353630lDi == null ? 0 : c1353630lDi.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppShareResult(shareId='");
        sb.append(this.LIZ);
        sb.append("', isSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", isCancel= ");
        sb.append(this.LIZJ);
        sb.append(",  extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1810090x5w(String shareId, boolean z, boolean z2, C1353630lDi c1353630lDi) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        this.LIZ = shareId;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = c1353630lDi;
    }
}
