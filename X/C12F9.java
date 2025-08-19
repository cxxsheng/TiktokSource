package X;

import android.content.Context;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12F9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12F9 {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final C19765312Eu LIZJ;
    public final C12F7 LIZLLL;
    public File LJ;
    public boolean LJFF;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r6 = this;
            java.lang.String r1 = "/install_dmt.apk"
            r5 = 1
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L35
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L35
            r0.<init>()     // Catch: java.lang.Throwable -> L35
            com.ss.android.ugc.aweme.update.UpdateManager r0 = com.ss.android.ugc.aweme.update.UpdateManager.LIZ     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = com.ss.android.ugc.aweme.update.UpdateManager.LJIIIIZZ()     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = O.O.C(r0, r1)     // Catch: java.lang.Throwable -> L35
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = "check download apk"
            com.ss.android.ugc.aweme.update.UpdateLogKt.LJFF(r0)     // Catch: java.lang.Throwable -> L35
            boolean r0 = r2.exists()     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L44
            X.12Eu r0 = r6.LIZJ     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L44
            java.lang.Integer r0 = r0.LJIIIIZZ()     // Catch: java.lang.Throwable -> L35
            int r1 = com.ss.android.ugc.aweme.update.UpdateManager.LJFF     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L44
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L35
            if (r0 != r1) goto L44
            goto L45
        L35:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.upd.di.CommonUpdateDialogActionHandler"
            java.lang.String r0 = "gurea2apk"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L44:
            r2 = 0
        L45:
            r6.LJ = r2
            if (r2 != 0) goto L4a
            r5 = 0
        L4a:
            r6.LJFF = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12F9.LIZ():void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.12FA] */
    public C12F9(Context context, int i, boolean z, String enterFrom, C19765312Eu c19765312Eu, final C12FB c12fb) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = c19765312Eu;
        this.LIZLLL = new C12F7(i, c19765312Eu, new C12FB() { // from class: X.12FA
            @Override // X.C12FB
            public final void LIZ(DownloadInfo downloadInfo) {
                C12FB c12fb2 = c12fb;
                if (c12fb2 != null) {
                    c12fb2.LIZ(downloadInfo);
                }
            }

            @Override // X.C12FB
            public final void LIZIZ(DownloadInfo downloadInfo) {
                C12FB c12fb2 = c12fb;
                if (c12fb2 != null) {
                    c12fb2.LIZIZ(downloadInfo);
                }
            }

            @Override // X.C12FB
            public final void onProgress(DownloadInfo downloadInfo) {
                C12FB c12fb2 = c12fb;
                if (c12fb2 != null) {
                    c12fb2.onProgress(downloadInfo);
                }
            }

            @Override // X.C12FB
            public final void onSuccessed(DownloadInfo downloadInfo) {
                C12F9 c12f9 = this;
                if (c12f9.LIZIZ) {
                    c12f9.LIZ();
                }
                C12FB c12fb2 = c12fb;
                if (c12fb2 != null) {
                    c12fb2.onSuccessed(downloadInfo);
                }
            }
        });
        LIZ();
    }
}
