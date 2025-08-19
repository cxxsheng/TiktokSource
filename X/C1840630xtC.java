package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840630xtC {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1840010xsC LIZJ;
    public final boolean LIZLLL;
    public final C961410b16 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840630xtC)) {
            return false;
        }
        C1840630xtC c1840630xtC = (C1840630xtC) obj;
        return this.LIZ == c1840630xtC.LIZ && this.LIZIZ == c1840630xtC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1840630xtC.LIZJ) && this.LIZLLL == c1840630xtC.LIZLLL && Intrinsics.areEqual(this.LJ, c1840630xtC.LJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        InterfaceC1840010xsC interfaceC1840010xsC = this.LIZJ;
        int iHashCode = (((i + (interfaceC1840010xsC == null ? 0 : interfaceC1840010xsC.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C961410b16 c961410b16 = this.LJ;
        return iHashCode + (c961410b16 != null ? c961410b16.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePostscriptPanelConfig(show=");
        sb.append(this.LIZ);
        sb.append(", shouldEnterChatAfterCreateGroup=");
        sb.append(this.LIZIZ);
        sb.append(", externalHandleCallback=");
        sb.append(this.LIZJ);
        sb.append(", needIntercept=");
        sb.append(this.LIZLLL);
        sb.append(", defaultUIData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1840630xtC(boolean z, InterfaceC1840010xsC interfaceC1840010xsC, boolean z2, C961410b16 c961410b16, int i) {
        z = (i & 2) != 0 ? false : z;
        interfaceC1840010xsC = (i & 4) != 0 ? null : interfaceC1840010xsC;
        z2 = (i & 8) != 0 ? false : z2;
        c961410b16 = (i & 16) != 0 ? null : c961410b16;
        this.LIZ = true;
        this.LIZIZ = z;
        this.LIZJ = interfaceC1840010xsC;
        this.LIZLLL = z2;
        this.LJ = c961410b16;
    }
}
