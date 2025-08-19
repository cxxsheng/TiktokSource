package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;

/* renamed from: X.12F7, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12F7 {
    public static boolean LJI;
    public final int LIZ;
    public final C19765312Eu LIZIZ;
    public final C12FB LIZJ;
    public int LIZLLL;
    public final C12F6 LJ = new IAppDownloadEventListener() { // from class: X.12F6
        @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
        public final String getNotifyProcessName() {
            return "aweme_update";
        }

        @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
        public final boolean installIntercept(boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("install intercept byUser:");
            sb.append(z);
            UpdateLogKt.LIZIZ(StringBuilderCache.release(sb));
            return false;
        }

        @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
        public final void onAppDownloadCancel(DownloadInfo downloadInfo) {
            UpdateLogKt.LIZIZ("app download cancel");
            C12F7.LJI = false;
            C12FB c12fb = this.a.LIZJ;
            if (c12fb != null) {
                c12fb.LIZIZ(downloadInfo);
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
        public final void onAppInstalled(Context context, String str) {
            String strLJIILIIL;
            UpdateLogKt.LIZIZ("app installed");
            UpdateManager updateManager = UpdateManager.LIZ;
            int i = this.a.LIZ;
            HashMap map = new HashMap();
            C19765312Eu c19765312Eu = this.a.LIZIZ;
            if (c19765312Eu == null || (strLJIILIIL = c19765312Eu.LJIILIIL()) == null) {
                strLJIILIIL = "";
            }
            map.put("download_url", strLJIILIIL);
            updateManager.getClass();
            UpdateManager.LJIILLIIL(i, "installed", map);
        }

        @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
        public void onAppDownloadEvent(int i, String str, int i2, long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("app download event: ");
            sb.append(i);
            sb.append(" status: ");
            sb.append(i2);
            sb.append(" timecost: ");
            sb.append(j);
            UpdateLogKt.LIZIZ(StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
        public final void onAppInstallError(int i, String str, String str2, String str3) {
            String strLJIILIIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("app install error event: ");
            sb.append(i);
            sb.append(" originPackageName: ");
            sb.append(str);
            sb.append(" filePackageName: ");
            sb.append(str2);
            sb.append(" extra: ");
            sb.append(str3);
            UpdateLogKt.LIZIZ(StringBuilderCache.release(sb));
            UpdateManager updateManager = UpdateManager.LIZ;
            int i2 = this.a.LIZ;
            HashMap map = new HashMap();
            C19765312Eu c19765312Eu = this.a.LIZIZ;
            if (c19765312Eu == null || (strLJIILIIL = c19765312Eu.LJIILIIL()) == null) {
                strLJIILIIL = "";
            }
            map.put("download_url", strLJIILIIL);
            updateManager.getClass();
            UpdateManager.LJIILLIIL(i2, "installError", map);
        }
    };
    public final C12FF LJFF = new IDownloadListener() { // from class: X.12FF
        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onFirstStart(DownloadInfo downloadInfo) {
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onFirstSuccess(DownloadInfo downloadInfo) {
            UpdateLogKt.LIZIZ("download first success");
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onPause(DownloadInfo downloadInfo) {
            UpdateLogKt.LIZIZ("download pause");
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onPrepare(DownloadInfo downloadInfo) {
            UpdateLogKt.LIZIZ("download on prepare");
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onCanceled(DownloadInfo downloadInfo) {
            UpdateLogKt.LIZIZ("download canceled");
            C12F7.LJI = false;
            C12FB c12fb = this.a.LIZJ;
            if (c12fb != null) {
                c12fb.LIZIZ(downloadInfo);
            }
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onStart(DownloadInfo downloadInfo) {
            UpdateLogKt.LIZIZ("download start");
            C12F7.LJI = true;
            C12FB c12fb = this.a.LIZJ;
            if (c12fb != null) {
                c12fb.LIZ(downloadInfo);
            }
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onProgress(DownloadInfo downloadInfo) {
            Integer numValueOf;
            C12FB c12fb = this.a.LIZJ;
            if (c12fb != null) {
                c12fb.onProgress(downloadInfo);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download progress ");
            if (downloadInfo != null) {
                numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            UpdateLogKt.LIZIZ(StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onSuccessed(DownloadInfo downloadInfo) {
            String strLJIILIIL;
            C12F7.LJI = false;
            C12FB c12fb = this.a.LIZJ;
            if (c12fb != null) {
                c12fb.onSuccessed(downloadInfo);
            }
            UpdateLogKt.LIZIZ("download success");
            UpdateManager updateManager = UpdateManager.LIZ;
            int i = this.a.LIZ;
            HashMap map = new HashMap();
            C19765312Eu c19765312Eu = this.a.LIZIZ;
            if (c19765312Eu == null || (strLJIILIIL = c19765312Eu.LJIILIIL()) == null) {
                strLJIILIIL = "";
            }
            map.put("download_url", strLJIILIIL);
            updateManager.getClass();
            UpdateManager.LJIILLIIL(i, "downloaderSuccess", map);
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
            UpdateLogKt.LIZIZ("download on retry");
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
            UpdateLogKt.LIZIZ("download retry delay");
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            String errorMessage;
            String strLJIILIIL;
            C12F7.LJI = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download Failed ");
            if (baseException != null) {
                errorMessage = baseException.getErrorMessage();
            } else {
                errorMessage = null;
            }
            sb.append(errorMessage);
            UpdateLogKt.LIZIZ(StringBuilderCache.release(sb));
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            if (baseException != null) {
                baseException.printStackTrace(printWriter);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stack trace: ");
            sb2.append(stringWriter);
            UpdateLogKt.LIZIZ(StringBuilderCache.release(sb2));
            UpdateManager updateManager = UpdateManager.LIZ;
            int i = this.a.LIZ;
            HashMap map = new HashMap();
            C19765312Eu c19765312Eu = this.a.LIZIZ;
            if (c19765312Eu == null || (strLJIILIIL = c19765312Eu.LJIILIIL()) == null) {
                strLJIILIIL = "";
            }
            map.put("download_url", strLJIILIIL);
            updateManager.getClass();
            UpdateManager.LJIILLIIL(i, "downloaderFailed", map);
            if (this.a.LIZLLL == 1) {
                UpdateLogKt.LIZIZ("diff update fail and start to full download");
                this.a.LIZ();
            }
            C12FB c12fb = this.a.LIZJ;
            if (c12fb != null) {
                c12fb.LIZIZ(downloadInfo);
            }
        }
    };

    public final void LIZ() {
        String strLJIILIIL;
        int iIntValue;
        int iIntValue2;
        C19765312Eu c19765312Eu = this.LIZIZ;
        if (c19765312Eu != null && (strLJIILIIL = c19765312Eu.LJIILIIL()) != null) {
            UpdateManager.LIZ.getClass();
            String strLJIIIZ = this.LIZIZ.LJIIIZ();
            if (strLJIIIZ == null) {
                return;
            }
            String strLJI = this.LIZIZ.LJI();
            if (strLJIILIIL.length() > 0 && strLJIIIZ.length() > 0) {
                this.LIZLLL = 0;
                Integer numLJIIIIZZ = this.LIZIZ.LJIIIIZZ();
                if (numLJIIIIZZ != null) {
                    iIntValue = numLJIIIIZZ.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer numLJII = this.LIZIZ.LJII();
                if (numLJII != null) {
                    iIntValue2 = numLJII.intValue();
                } else {
                    iIntValue2 = 0;
                }
                new C19589711ds(strLJIILIIL, strLJIIIZ, iIntValue, iIntValue2, this.LIZ, strLJI, this.LJ, this.LJFF, false).LIZ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.12F6] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.12FF] */
    public C12F7(int i, C19765312Eu c19765312Eu, C12FA c12fa) {
        this.LIZ = i;
        this.LIZIZ = c19765312Eu;
        this.LIZJ = c12fa;
    }
}
