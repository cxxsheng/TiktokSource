package X;

import com.ss.android.socialbase.appdownloader.depend.AbsBeforeAppInstallInterceptor;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallInterceptCallback;
import com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.11X6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11X6 extends AbsBeforeAppInstallInterceptor {
    public static volatile C11X6 b;
    public final List<IBeforeAppInstallInterceptor> a;

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsBeforeAppInstallInterceptor, com.ss.android.socialbase.downloader.depend.IBizCallback
    public final String getMonitorScene() {
        return "game_promote_download";
    }

    public C11X6() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new AbsBeforeAppInstallInterceptor() { // from class: X.11X7
            @Override // com.ss.android.socialbase.appdownloader.depend.AbsBeforeAppInstallInterceptor, com.ss.android.socialbase.downloader.depend.IBizCallback
            public final String getMonitorScene() {
                return "game_promote_download";
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor
            public final void intercept(DownloadInfo downloadInfo, IAppInstallInterceptCallback iAppInstallInterceptCallback) {
                C11XA c11xaLJI;
                if (downloadInfo != null && (c11xaLJI = C11MF.LIZ.LJI(downloadInfo)) != null) {
                    downloadInfo.setLinkMode(c11xaLJI.LIZJ.LIZ);
                }
                if (iAppInstallInterceptCallback != null) {
                    iAppInstallInterceptCallback.onInterceptFinish();
                }
            }
        });
        arrayList.add(new C11YH());
        arrayList.add(new C11X5());
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor
    public final void intercept(DownloadInfo downloadInfo, IAppInstallInterceptCallback iAppInstallInterceptCallback) {
        if (downloadInfo != null && !((ArrayList) this.a).isEmpty()) {
            LIZ(downloadInfo, 0, iAppInstallInterceptCallback);
        } else if (iAppInstallInterceptCallback != null) {
            iAppInstallInterceptCallback.onInterceptFinish();
        }
    }

    public final void LIZ(final DownloadInfo downloadInfo, final int i, final IAppInstallInterceptCallback iAppInstallInterceptCallback) {
        if (i != ((ArrayList) this.a).size() && i >= 0) {
            ((IBeforeAppInstallInterceptor) ((ArrayList) this.a).get(i)).intercept(downloadInfo, new IAppInstallInterceptCallback() { // from class: X.11X8
                @Override // com.ss.android.socialbase.appdownloader.depend.IAppInstallInterceptCallback
                public final void onInterceptFinish() {
                    this.LIZLLL.LIZ(downloadInfo, i + 1, iAppInstallInterceptCallback);
                }
            });
        } else {
            iAppInstallInterceptCallback.onInterceptFinish();
        }
    }
}
