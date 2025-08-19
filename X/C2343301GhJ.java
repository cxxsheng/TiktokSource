package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343301GhJ implements InterfaceC2342211GfY {
    public final C2342871Ggc LIZ;

    @Override // X.InterfaceC2342211GfY
    public final void LIZ() {
    }

    public C2343301GhJ(C2342871Ggc stickerViewManager) {
        Intrinsics.checkNotNullParameter(stickerViewManager, "stickerViewManager");
        this.LIZ = stickerViewManager;
    }

    @Override // X.InterfaceC2342211GfY
    public final void LIZIZ(C2341331Ge8 c2341331Ge8) {
        boolean zAreEqual;
        int iIntValue;
        Integer numLIZ;
        if (c2341331Ge8 != null) {
            C2343451GhY c2343451GhYLIZIZ = c2341331Ge8.LIZIZ();
            if (c2343451GhYLIZIZ != null) {
                zAreEqual = Intrinsics.areEqual(c2343451GhYLIZIZ.LIZIZ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual) {
                C2342871Ggc c2342871Ggc = this.LIZ;
                C2343451GhY c2343451GhYLIZIZ2 = c2341331Ge8.LIZIZ();
                if (c2343451GhYLIZIZ2 != null && (numLIZ = c2343451GhYLIZIZ2.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 3;
                }
                c2342871Ggc.LJFF.postDelayed(c2342871Ggc.LJI, iIntValue * 1000);
                C2342871Ggc c2342871Ggc2 = this.LIZ;
                C2343321GhL c2343321GhL = c2342871Ggc2.LJIIJJI;
                if (c2343321GhL == null) {
                    c2343321GhL = new C2343321GhL(c2342871Ggc2);
                    c2342871Ggc2.LJIIJJI = c2343321GhL;
                }
                c2342871Ggc2.LJII = c2343321GhL;
                return;
            }
            if (c2341331Ge8.LIZJ() != null) {
                List<C953090ang> listLIZ = c2341331Ge8.LIZJ().LIZ();
                int i = 1;
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    if (this.LIZ.LIZIZ(c2341331Ge8.LIZJ())) {
                        i = 2;
                    }
                    this.LIZ.LIZLLL(c2341331Ge8.LIZJ(), i);
                    return;
                }
            }
            C2342171GfU c2342171GfU = this.LIZ.LIZ;
            c2342171GfU.c.requestDismiss(c2342171GfU);
            C2342871Ggc c2342871Ggc3 = this.LIZ;
            C2342881Ggd stickerViewState = c2342871Ggc3.LIZ();
            Intrinsics.checkNotNullParameter(stickerViewState, "stickerViewState");
            c2342871Ggc3.LJII = stickerViewState;
        }
    }
}
