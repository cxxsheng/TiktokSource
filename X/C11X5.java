package X;

import com.ss.android.socialbase.appdownloader.depend.AbsBeforeAppInstallInterceptor;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallInterceptCallback;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.11X5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11X5 extends AbsBeforeAppInstallInterceptor {
    public static InterfaceC19549411Tt a;
    public static IAppInstallInterceptCallback b;
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsBeforeAppInstallInterceptor, com.ss.android.socialbase.downloader.depend.IBizCallback
    public final String getMonitorScene() {
        return "game_promote_download";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.11e3] */
    @Override // com.ss.android.socialbase.appdownloader.depend.IBeforeAppInstallInterceptor
    public final void intercept(DownloadInfo downloadInfo, final IAppInstallInterceptCallback iAppInstallInterceptCallback) {
        C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
        if (c11xaLJI != null && c11xaLJI.LJJLI && a != null) {
            C11PW c11pw = new C11PW();
            c11pw.LIZIZ(downloadInfo);
            c11pw.LIZ(c11xaLJI);
            a.LIZ(c11pw, new C11RM() { // from class: X.11e3
                @Override // X.C11RM
                public final void onDenied() {
                    iAppInstallInterceptCallback.onInterceptFinish();
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
                @Override // X.C11RM
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onGranted() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 628
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19590811e3.onGranted():void");
                }
            });
            return;
        }
        iAppInstallInterceptCallback.onInterceptFinish();
    }
}
