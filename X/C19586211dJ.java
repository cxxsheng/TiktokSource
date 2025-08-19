package X;

import com.aweme.im.platform.host.business.download.wrapper.DownloadSceneStub;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.im.monitor.ResourceDownloadMonitorManager;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11dJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19586211dJ implements C15EJ {
    public final AbsDownloadTask LIZ;
    public final /* synthetic */ AbsDownloadTask LIZIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    public final C19586211dJ LJJIJIIJI() {
        this.LIZIZ.needCommonParams(true);
        return this;
    }

    public final int LJIILLIIL() {
        AbsDownloadTask absDownloadTask = this.LIZIZ;
        Lazy lazy = ResourceDownloadMonitorManager.LIZ;
        Intrinsics.checkNotNullExpressionValue(absDownloadTask.LJIJJLI, "getMonitorScene(...)");
        Intrinsics.checkNotNullExpressionValue(absDownloadTask.LIZJ, "getName(...)");
        Intrinsics.checkNotNullExpressionValue(absDownloadTask.LJ, "getUrl(...)");
        return absDownloadTask.download();
    }

    public C19586211dJ(AbsDownloadTask absDownloadTask) {
        this.LIZIZ = absDownloadTask;
        this.LIZ = absDownloadTask;
    }

    public final C19586211dJ LJJIIZ(IDownloadListener iDownloadListener) {
        this.LIZIZ.mainThreadListener(iDownloadListener);
        return this;
    }

    public final C19586211dJ LJJIIZI(String str) {
        this.LIZIZ.LIZLLL(str);
        return this;
    }

    public final C19586211dJ LJJIJIL(IDownloadListener iDownloadListener) {
        this.LIZIZ.subThreadListener(iDownloadListener);
        return this;
    }

    public final C19586211dJ LJIILIIL(IDownloadDepend iDownloadDepend) {
        AbsDownloadTask absDownloadTask = this.LIZIZ;
        if (!(iDownloadDepend instanceof IDownloadDepend)) {
            iDownloadDepend = null;
        }
        absDownloadTask.LJJII = iDownloadDepend;
        return this;
    }

    public final int LJJIIJZLJL(DownloadSceneStub type) {
        DownloadScene downloadScene;
        Intrinsics.checkNotNullParameter(type, "type");
        AbsDownloadTask absDownloadTask = this.LIZIZ;
        Lazy lazy = ResourceDownloadMonitorManager.LIZ;
        Intrinsics.checkNotNullExpressionValue(absDownloadTask.LJIJJLI, "getMonitorScene(...)");
        Intrinsics.checkNotNullExpressionValue(absDownloadTask.LIZJ, "getName(...)");
        Intrinsics.checkNotNullExpressionValue(absDownloadTask.LJ, "getUrl(...)");
        switch (C19592111eG.LIZ[type.ordinal()]) {
            case 1:
                downloadScene = DownloadScene.IMAGE;
                break;
            case 2:
                downloadScene = DownloadScene.VIDEO;
                break;
            case 3:
                downloadScene = DownloadScene.ZIP;
                break;
            case 4:
                downloadScene = DownloadScene.PDF;
                break;
            case 5:
                downloadScene = DownloadScene.APK;
                break;
            case 6:
                downloadScene = DownloadScene.DEFAULT;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return absDownloadTask.download(downloadScene);
    }

    public final C19586211dJ LJJIJIIJIL(boolean z, String str, InterfaceC1737520vCt interfaceC1737520vCt) {
        C1750110vXC c1750110vXC;
        AbsDownloadTask absDownloadTask = this.LIZIZ;
        if (interfaceC1737520vCt != null) {
            c1750110vXC = new C1750110vXC(interfaceC1737520vCt);
        } else {
            c1750110vXC = null;
        }
        absDownloadTask.LJJIIZ = z;
        absDownloadTask.LJJIJ = str;
        absDownloadTask.LJJIIZI = true;
        absDownloadTask.LJJIJIIJI = c1750110vXC;
        absDownloadTask.LJIJ = "";
        return this;
    }
}
