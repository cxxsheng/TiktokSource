package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343291GhI implements InterfaceC2342201GfX {
    public final C2342861Ggb LIZ;

    @Override // X.InterfaceC2342201GfX
    public final void LIZ() {
    }

    public C2343291GhI(C2342861Ggb stickerViewManager) {
        Intrinsics.checkNotNullParameter(stickerViewManager, "stickerViewManager");
        this.LIZ = stickerViewManager;
    }

    @Override // X.InterfaceC2342201GfX
    public final void LIZIZ(C2341321Ge7 c2341321Ge7) {
        boolean zAreEqual;
        int iIntValue;
        Integer numLIZ;
        if (c2341321Ge7 != null) {
            C2343441GhX c2343441GhXLIZIZ = c2341321Ge7.LIZIZ();
            if (c2343441GhXLIZIZ != null) {
                zAreEqual = Intrinsics.areEqual(c2343441GhXLIZIZ.LIZIZ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual) {
                C2342861Ggb c2342861Ggb = this.LIZ;
                C2343441GhX c2343441GhXLIZIZ2 = c2341321Ge7.LIZIZ();
                if (c2343441GhXLIZIZ2 != null && (numLIZ = c2343441GhXLIZIZ2.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 3;
                }
                c2342861Ggb.LJFF.postDelayed(c2342861Ggb.LJI, iIntValue * 1000);
                C2342861Ggb c2342861Ggb2 = this.LIZ;
                C2343311GhK c2343311GhK = c2342861Ggb2.LJIIJJI;
                if (c2343311GhK == null) {
                    c2343311GhK = new C2343311GhK(c2342861Ggb2);
                    c2342861Ggb2.LJIIJJI = c2343311GhK;
                }
                c2342861Ggb2.LJII = c2343311GhK;
                return;
            }
            if (c2341321Ge7.LIZJ() != null) {
                List<C953080anf> listLIZ = c2341321Ge7.LIZJ().LIZ();
                int i = 1;
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    if (this.LIZ.LIZIZ(c2341321Ge7.LIZJ())) {
                        i = 2;
                    }
                    this.LIZ.LIZLLL(c2341321Ge7.LIZJ(), i);
                    return;
                }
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
