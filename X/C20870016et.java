package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20870016et {
    public static final /* synthetic */ int LJI = 0;
    public final InterfaceC20864116dw LIZ;
    public final InterfaceC20870116eu LIZIZ;
    public final InterfaceC20895316iy LIZJ;
    public final InterfaceC20895416iz LIZLLL;
    public final C20870416ex LJ;
    public final C20870216ev LJFF;

    static {
        new C20894016il();
    }

    public C20870016et() {
        this(null, null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20870016et)) {
            return false;
        }
        C20870016et c20870016et = (C20870016et) obj;
        return Intrinsics.areEqual(this.LIZ, c20870016et.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20870016et.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20870016et.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20870016et.LIZLLL) && Intrinsics.areEqual(this.LJ, c20870016et.LJ) && Intrinsics.areEqual(this.LJFF, c20870016et.LJFF);
    }

    public final int hashCode() {
        InterfaceC20864116dw interfaceC20864116dw = this.LIZ;
        int iHashCode = (interfaceC20864116dw == null ? 0 : interfaceC20864116dw.hashCode()) * 31;
        InterfaceC20870116eu interfaceC20870116eu = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC20870116eu == null ? 0 : interfaceC20870116eu.hashCode())) * 31;
        InterfaceC20895316iy interfaceC20895316iy = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (interfaceC20895316iy == null ? 0 : interfaceC20895316iy.hashCode())) * 31;
        InterfaceC20895416iz interfaceC20895416iz = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (interfaceC20895416iz == null ? 0 : interfaceC20895416iz.hashCode())) * 31;
        C20870416ex c20870416ex = this.LJ;
        int iHashCode5 = (iHashCode4 + (c20870416ex == null ? 0 : c20870416ex.hashCode())) * 31;
        C20870216ev c20870216ev = this.LJFF;
        return iHashCode5 + (c20870216ev != null ? c20870216ev.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevLinkSwitchExtraContext(multiLinkAnchorSwitchContext=");
        sb.append(this.LIZ);
        sb.append(", multiLinkAudienceSwitchContext=");
        sb.append(this.LIZIZ);
        sb.append(", pkAnchorSwitchContext=");
        sb.append(this.LIZJ);
        sb.append(", pkAudienceSwitchContext=");
        sb.append(this.LIZLLL);
        sb.append(", revLinkAnchorLaunchParam=");
        sb.append(this.LJ);
        sb.append(", revLinkAudienceLaunchParam=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20870016et(C20891416iL c20891416iL, C20871616f9 c20871616f9, C20892516iW c20892516iW, C20892016iR c20892016iR, C20870416ex c20870416ex, C20870216ev c20870216ev, int i) {
        c20891416iL = (i & 1) != 0 ? null : c20891416iL;
        c20871616f9 = (i & 2) != 0 ? null : c20871616f9;
        c20892516iW = (i & 4) != 0 ? null : c20892516iW;
        c20892016iR = (i & 8) != 0 ? null : c20892016iR;
        c20870416ex = (i & 16) != 0 ? null : c20870416ex;
        c20870216ev = (i & 32) != 0 ? null : c20870216ev;
        this.LIZ = c20891416iL;
        this.LIZIZ = c20871616f9;
        this.LIZJ = c20892516iW;
        this.LIZLLL = c20892016iR;
        this.LJ = c20870416ex;
        this.LJFF = c20870216ev;
    }
}
