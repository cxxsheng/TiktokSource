package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823780WDd {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final InterfaceC823770WDc LIZLLL;
    public final C0WOS LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C823780WDd)) {
            return false;
        }
        C823780WDd c823780WDd = (C823780WDd) obj;
        return this.LIZ == c823780WDd.LIZ && Intrinsics.areEqual(this.LIZIZ, c823780WDd.LIZIZ) && this.LIZJ == c823780WDd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c823780WDd.LIZLLL) && Intrinsics.areEqual(this.LJ, c823780WDd.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        InterfaceC823770WDc interfaceC823770WDc = this.LIZLLL;
        int iHashCode2 = (iHashCode + (interfaceC823770WDc == null ? 0 : interfaceC823770WDc.hashCode())) * 31;
        C0WOS c0wos = this.LJ;
        return iHashCode2 + (c0wos != null ? c0wos.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDislikeReasonWrapper(iconRes=");
        sb.append(this.LIZ);
        sb.append(", descRes=");
        sb.append(this.LIZIZ);
        sb.append(", dislikeReason=");
        sb.append(this.LIZJ);
        sb.append(", iItemClickListener=");
        sb.append(this.LIZLLL);
        sb.append(", secondInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C823780WDd(int i, String str, int i2, InterfaceC823770WDc interfaceC823770WDc) {
        this(i, str, i2, interfaceC823770WDc, null);
    }

    public C823780WDd(int i, String descRes, int i2, InterfaceC823770WDc interfaceC823770WDc, C0WOS c0wos) {
        Intrinsics.checkNotNullParameter(descRes, "descRes");
        this.LIZ = i;
        this.LIZIZ = descRes;
        this.LIZJ = i2;
        this.LIZLLL = interfaceC823770WDc;
        this.LJ = c0wos;
    }
}
