package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GhK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343311GhK implements InterfaceC2342201GfX {
    public final C2342861Ggb LIZ;

    @Override // X.InterfaceC2342201GfX
    public final void LIZ() {
    }

    public C2343311GhK(C2342861Ggb stickerViewManager) {
        Intrinsics.checkNotNullParameter(stickerViewManager, "stickerViewManager");
        this.LIZ = stickerViewManager;
    }

    @Override // X.InterfaceC2342201GfX
    public final void LIZIZ(C2341321Ge7 c2341321Ge7) {
        C2343441GhX c2343441GhXLIZIZ;
        List<C953080anf> listLIZ;
        if (c2341321Ge7 != null && (c2343441GhXLIZIZ = c2341321Ge7.LIZIZ()) != null && Intrinsics.areEqual(c2343441GhXLIZIZ.LIZIZ(), Boolean.TRUE)) {
            if (c2341321Ge7.LIZJ() != null && (listLIZ = c2341321Ge7.LIZJ().LIZ()) != null && !listLIZ.isEmpty()) {
                C2342861Ggb c2342861Ggb = this.LIZ;
                QmiHandler.removeCallbacks2(c2342861Ggb.LJFF, c2342861Ggb.LJI);
                C2342861Ggb c2342861Ggb2 = this.LIZ;
                C2343291GhI c2343291GhI = c2342861Ggb2.LJIIJ;
                if (c2343291GhI == null) {
                    c2343291GhI = new C2343291GhI(c2342861Ggb2);
                    c2342861Ggb2.LJIIJ = c2343291GhI;
                }
                c2342861Ggb2.LJII = c2343291GhI;
                this.LIZ.LIZLLL(c2341321Ge7.LIZJ(), 2);
                return;
            }
            C2342161GfT c2342161GfT = this.LIZ.LIZ;
            c2342161GfT.c.requestDismiss(c2342161GfT);
            C2342861Ggb c2342861Ggb3 = this.LIZ;
            C2342891Gge stickerViewState = c2342861Ggb3.LIZ();
            Intrinsics.checkNotNullParameter(stickerViewState, "stickerViewState");
            c2342861Ggb3.LJII = stickerViewState;
        }
    }
}
