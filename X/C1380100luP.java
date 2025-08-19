package X;

import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.DownloadStatus;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0luP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380100luP implements InterfaceC1379860lu1 {
    public final /* synthetic */ C1380200luZ LIZ;
    public final /* synthetic */ Function0<Unit> LIZIZ;
    public final /* synthetic */ StickerPanelUIComponent LIZJ;

    public final void LIZ() {
        this.LIZ.LIZ(DownloadStatus.DOWNLOADING);
        this.LIZ.LIZJ = 0;
        this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC1379860lu1
    public final void onSuccess() {
        this.LIZ.LIZ(DownloadStatus.DOWNLOADED);
        this.LIZ.LIZJ = 100;
        this.LIZIZ.invoke();
        this.LIZJ.D0(true);
    }

    @Override // X.InterfaceC1379860lu1
    public final void onProgress(int i) {
        this.LIZ.LIZJ = i;
        this.LIZIZ.invoke();
    }

    public C1380100luP(C1380200luZ c1380200luZ, Function0<Unit> function0, StickerPanelUIComponent stickerPanelUIComponent) {
        this.LIZ = c1380200luZ;
        this.LIZIZ = function0;
        this.LIZJ = stickerPanelUIComponent;
    }
}
