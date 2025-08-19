package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0waj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790740waj {
    public final C1791600wc7 LIZ;
    public final C1790720wah LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790740waj)) {
            return false;
        }
        C1790740waj c1790740waj = (C1790740waj) obj;
        return Intrinsics.areEqual(this.LIZ, c1790740waj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1790740waj.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1790720wah c1790720wah = this.LIZIZ;
        return iHashCode + (c1790720wah == null ? 0 : c1790720wah.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyVerifyResult(pzResult=");
        sb.append(this.LIZ);
        sb.append(", strategyVerifyMobParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1790740waj(C1791600wc7 pzResult, C1790720wah c1790720wah) {
        Intrinsics.checkNotNullParameter(pzResult, "pzResult");
        this.LIZ = pzResult;
        this.LIZIZ = c1790720wah;
    }
}
