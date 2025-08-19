package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GhL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343321GhL implements InterfaceC2342211GfY {
    public final C2342871Ggc LIZ;

    @Override // X.InterfaceC2342211GfY
    public final void LIZ() {
    }

    public C2343321GhL(C2342871Ggc stickerViewManager) {
        Intrinsics.checkNotNullParameter(stickerViewManager, "stickerViewManager");
        this.LIZ = stickerViewManager;
    }

    @Override // X.InterfaceC2342211GfY
    public final void LIZIZ(C2341331Ge8 c2341331Ge8) {
        C2343451GhY c2343451GhYLIZIZ;
        List<C953090ang> listLIZ;
        if (c2341331Ge8 != null && (c2343451GhYLIZIZ = c2341331Ge8.LIZIZ()) != null && Intrinsics.areEqual(c2343451GhYLIZIZ.LIZIZ(), Boolean.TRUE)) {
            if (c2341331Ge8.LIZJ() != null && (listLIZ = c2341331Ge8.LIZJ().LIZ()) != null && !listLIZ.isEmpty()) {
                C2342871Ggc c2342871Ggc = this.LIZ;
                QmiHandler.removeCallbacks2(c2342871Ggc.LJFF, c2342871Ggc.LJI);
                C2342871Ggc c2342871Ggc2 = this.LIZ;
                C2343301GhJ c2343301GhJ = c2342871Ggc2.LJIIJ;
                if (c2343301GhJ == null) {
                    c2343301GhJ = new C2343301GhJ(c2342871Ggc2);
                    c2342871Ggc2.LJIIJ = c2343301GhJ;
                }
                c2342871Ggc2.LJII = c2343301GhJ;
                this.LIZ.LIZLLL(c2341331Ge8.LIZJ(), 2);
                return;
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
