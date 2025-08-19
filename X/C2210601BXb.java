package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2210601BXb {
    public final C1791600wc7 LIZ;
    public final InterfaceC1790950wb4 LIZIZ;
    public final InterfaceC1790950wb4 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2210601BXb)) {
            return false;
        }
        C2210601BXb c2210601BXb = (C2210601BXb) obj;
        return Intrinsics.areEqual(this.LIZ, c2210601BXb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2210601BXb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2210601BXb.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC1790950wb4 interfaceC1790950wb4 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC1790950wb4 == null ? 0 : interfaceC1790950wb4.hashCode())) * 31;
        InterfaceC1790950wb4 interfaceC1790950wb42 = this.LIZJ;
        return iHashCode2 + (interfaceC1790950wb42 != null ? interfaceC1790950wb42.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzVerifyResult(pzResult=");
        sb.append(this.LIZ);
        sb.append(", pzComponent=");
        sb.append(this.LIZIZ);
        sb.append(", reusedPzComponent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2210601BXb(C1791600wc7 pzResult, InterfaceC1790950wb4 interfaceC1790950wb4, InterfaceC1790950wb4 interfaceC1790950wb42) {
        Intrinsics.checkNotNullParameter(pzResult, "pzResult");
        this.LIZ = pzResult;
        this.LIZIZ = interfaceC1790950wb4;
        this.LIZJ = interfaceC1790950wb42;
    }
}
