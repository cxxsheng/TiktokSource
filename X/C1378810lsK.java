package X;

import android.view.KeyEvent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelScene;

/* renamed from: X.0lsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378810lsK implements InterfaceC429700GmL {
    public boolean a;
    public final /* synthetic */ InfiniStickerPanelScene b;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    public C1378810lsK(InfiniStickerPanelScene infiniStickerPanelScene) {
        this.b = infiniStickerPanelScene;
    }

    @Override // X.InterfaceC429700GmL
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        InfiniStickerPanelScene infiniStickerPanelScene;
        int i2;
        if (i == 4 && (i2 = (infiniStickerPanelScene = this.b).f13477J) != 0) {
            if (i2 == 1) {
                InfiniStickerPanelScene.LLJZIJLIL(infiniStickerPanelScene, true);
            } else if (i2 == 2) {
                infiniStickerPanelScene.LLLIILIL();
                return true;
            }
            return true;
        }
        return false;
    }
}
