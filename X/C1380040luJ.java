package X;

import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.DownloadStatus;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0luJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380040luJ implements InterfaceC1379840ltz {
    public final /* synthetic */ C1380200luZ LIZ;
    public final /* synthetic */ Function0<Unit> LIZIZ;
    public final /* synthetic */ StickerPanelUIComponent LIZJ;

    @Override // X.InterfaceC1379840ltz
    public final void onFail() {
        this.LIZ.LIZ(DownloadStatus.DOWNLOAD_FAIL);
        this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC1379840ltz
    public final void onStart() {
        C1380200luZ c1380200luZ = this.LIZ;
        c1380200luZ.LIZJ = 0;
        c1380200luZ.LIZ(DownloadStatus.DOWNLOADING);
        this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC1379840ltz
    public final void onSuccess() {
        C1380200luZ c1380200luZ = this.LIZ;
        c1380200luZ.LIZJ = 100;
        c1380200luZ.LIZ(DownloadStatus.DOWNLOADED);
        this.LIZIZ.invoke();
        this.LIZJ.D0(true);
    }

    @Override // X.InterfaceC1379840ltz
    public final void onProgress(int i) {
        this.LIZ.LIZJ = i;
        this.LIZIZ.invoke();
    }

    public C1380040luJ(C1380200luZ c1380200luZ, Function0<Unit> function0, StickerPanelUIComponent stickerPanelUIComponent) {
        this.LIZ = c1380200luZ;
        this.LIZIZ = function0;
        this.LIZJ = stickerPanelUIComponent;
    }
}
