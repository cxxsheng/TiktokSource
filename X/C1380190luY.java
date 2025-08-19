package X;

import android.view.KeyEvent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;

/* renamed from: X.0luY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380190luY implements InterfaceC429700GmL {
    public boolean a;
    public final /* synthetic */ StickerPanelUIComponent b;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    public C1380190luY(StickerPanelUIComponent stickerPanelUIComponent) {
        this.b = stickerPanelUIComponent;
    }

    @Override // X.InterfaceC429700GmL
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        StickerPanelUIComponent stickerPanelUIComponent;
        int i2;
        if (i == 4 && (i2 = (stickerPanelUIComponent = this.b).p) != 0) {
            if (i2 == 1) {
                stickerPanelUIComponent.D0(true);
            } else if (i2 == 2) {
                stickerPanelUIComponent.X0();
                return true;
            }
            return true;
        }
        return false;
    }
}
