package X;

import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20900116jk {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public InterfaceC20897816jN LIZJ;

    public final InterfaceC20912116lg LIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.U1();
        }
        return null;
    }

    public final boolean LIZJ() {
        InterfaceC20912116lg interfaceC20912116lgLIZ = LIZ();
        if (interfaceC20912116lgLIZ != null) {
            return interfaceC20912116lgLIZ.Gh0();
        }
        return false;
    }

    public final boolean LIZLLL() {
        InterfaceC20912116lg interfaceC20912116lgLIZ = LIZ();
        if (interfaceC20912116lgLIZ == null || !interfaceC20912116lgLIZ.LJJLI()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIIZZ() {
        InterfaceC20912116lg interfaceC20912116lgLIZ = LIZ();
        if (interfaceC20912116lgLIZ == null || !interfaceC20912116lgLIZ.LLLF()) {
            return false;
        }
        return true;
    }

    public final boolean LJFF() {
        C20905416kb c20905416kbH;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        AbstractC20930616of abstractC20930616ofLIZ = null;
        if (interfaceC20901816k1 != null && (c20905416kbH = interfaceC20901816k1.h()) != null) {
            abstractC20930616ofLIZ = c20905416kbH.LIZ();
        }
        return !Intrinsics.areEqual(abstractC20930616ofLIZ, C20930916oi.LIZIZ);
    }

    public final boolean LJI() {
        C20898416jT c20898416jTYi1;
        InterfaceC20897816jN interfaceC20897816jN = this.LIZJ;
        if (interfaceC20897816jN != null && (c20898416jTYi1 = interfaceC20897816jN.Yi1()) != null && c20898416jTYi1.LJFF()) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        AbstractC20930516oe abstractC20930516oeOv0;
        InterfaceC20912116lg interfaceC20912116lgLIZ = LIZ();
        if (interfaceC20912116lgLIZ != null && (abstractC20930516oeOv0 = interfaceC20912116lgLIZ.Ov0()) != null) {
            return abstractC20930516oeOv0 instanceof C20958016t5;
        }
        return false;
    }

    public final boolean LIZIZ() {
        NextLiveData<Boolean> nextLiveDataZN0;
        InterfaceC20896516jA interfaceC20896516jA = this.LIZ;
        if (interfaceC20896516jA == null || (nextLiveDataZN0 = interfaceC20896516jA.zN0()) == null || !Intrinsics.areEqual(nextLiveDataZN0.getValue(), Boolean.TRUE)) {
            return false;
        }
        String userId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        Intrinsics.checkNotNullParameter(userId, "userId");
        C20938216pt c20938216ptBA = ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).bA(userId);
        if (c20938216ptBA == null || !c20938216ptBA.LIZ) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        AbstractC20930616of abstractC20930616ofLIZ;
        C20905416kb c20905416kbH;
        C20905416kb c20905416kbH2;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        AbstractC20930616of abstractC20930616ofLIZ2 = null;
        if (interfaceC20901816k1 != null && (c20905416kbH2 = interfaceC20901816k1.h()) != null) {
            abstractC20930616ofLIZ = c20905416kbH2.LIZ();
        } else {
            abstractC20930616ofLIZ = null;
        }
        if (!Intrinsics.areEqual(abstractC20930616ofLIZ, C20930916oi.LIZIZ)) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
            if (interfaceC20901816k12 != null && (c20905416kbH = interfaceC20901816k12.h()) != null) {
                abstractC20930616ofLIZ2 = c20905416kbH.LIZ();
            }
            if (!Intrinsics.areEqual(abstractC20930616ofLIZ2, C20931016oj.LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C20900116jk(InterfaceC20896516jA interfaceC20896516jA, C20900616jp c20900616jp) {
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = c20900616jp;
    }
}
