package X;

import Y.AObjectS46S0000000_43;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* renamed from: X.16kC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20902916kC {
    public final InterfaceC1487320ohL LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(323));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(324));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(325));

    public final InterfaceC20903016kD LIZIZ() {
        return (InterfaceC20903016kD) this.LIZJ.getValue();
    }

    public final boolean LIZJ() {
        return ((Boolean) this.LIZIZ.getValue()).booleanValue();
    }

    public final boolean LIZLLL() {
        if (LIZJ() && LIZIZ().getInvitePanelShowOpt()) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (LIZJ() && LIZIZ().getLinkResetOpt()) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && roomContext.Qv()) {
            return LIZJ();
        }
        return LIZIZ().getListRetryEnable();
    }

    public final boolean LJI() {
        if (LIZJ() && LIZIZ().getPkResetOpt()) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        C17G4 roomContext;
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZ;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && roomContext.Qv()) {
            if (LIZJ() && LIZIZ().getBattleStatsRetryEnable()) {
                return true;
            }
            return false;
        }
        if (((Boolean) this.LIZLLL.getValue()).booleanValue() && LIZIZ().getBattleStatsRetryEnable()) {
            return true;
        }
        return false;
    }

    public C20902916kC(InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
    }
}
