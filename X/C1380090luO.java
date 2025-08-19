package X;

import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.DownloadStatus;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0luO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380090luO implements InterfaceC1379840ltz {
    public final /* synthetic */ C1380230luc LIZ;
    public final /* synthetic */ Function0<Unit> LIZIZ;
    public final /* synthetic */ StickerPanelUIComponent LIZJ;

    @Override // X.InterfaceC1379840ltz
    public final void onFail() {
        C1380230luc c1380230luc = this.LIZ;
        DownloadStatus downloadStatus = DownloadStatus.DOWNLOAD_FAIL;
        c1380230luc.getClass();
        Intrinsics.checkNotNullParameter(downloadStatus, "<set-?>");
        c1380230luc.LIZIZ = downloadStatus;
        this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC1379840ltz
    public final void onStart() {
        C1380230luc c1380230luc = this.LIZ;
        c1380230luc.LIZJ = 0;
        DownloadStatus downloadStatus = DownloadStatus.DOWNLOADING;
        Intrinsics.checkNotNullParameter(downloadStatus, "<set-?>");
        c1380230luc.LIZIZ = downloadStatus;
        this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC1379840ltz
    public final void onSuccess() {
        C1380230luc c1380230luc = this.LIZ;
        DownloadStatus downloadStatus = DownloadStatus.DOWNLOADED;
        c1380230luc.getClass();
        Intrinsics.checkNotNullParameter(downloadStatus, "<set-?>");
        c1380230luc.LIZIZ = downloadStatus;
        this.LIZIZ.invoke();
        this.LIZJ.D0(true);
    }

    @Override // X.InterfaceC1379840ltz
    public final void onProgress(int i) {
        this.LIZ.LIZJ = i;
        this.LIZIZ.invoke();
    }

    public C1380090luO(C1380230luc c1380230luc, Function0<Unit> function0, StickerPanelUIComponent stickerPanelUIComponent) {
        this.LIZ = c1380230luc;
        this.LIZIZ = function0;
        this.LIZJ = stickerPanelUIComponent;
    }
}
