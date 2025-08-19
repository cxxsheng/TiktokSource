package X;

import android.content.Context;
import android.text.TextUtils;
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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12F3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12F3 {
    public static boolean LJI;
    public final int LIZ;
    public final C12FB LIZIZ;
    public final boolean LIZJ;
    public int LIZLLL;
    public final C12F5 LJ = new IAppDownloadEventListener() { // from class: X.12F5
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
            C12F3.LJI = false;
            C12FB c12fb = this.a.LIZIZ;
            if (c12fb != null) {
                c12fb.LIZIZ(downloadInfo);
            }
        }

        @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
        public final void onAppInstalled(Context context, String str) {
            UpdateLogKt.LIZIZ("app installed");
            UpdateManager updateManager = UpdateManager.LIZ;
            int i = this.a.LIZ;
            HashMap map = new HashMap();
            updateManager.getClass();
            String strLJFF = UpdateManager.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            map.put("download_url", strLJFF);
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
            updateManager.getClass();
            String strLJFF = UpdateManager.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            map.put("download_url", strLJFF);
            UpdateManager.LJIILLIIL(i2, "installError", map);
        }
    };
    public final C12FG LJFF = new IDownloadListener() { // from class: X.12FG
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
            C12F3.LJI = false;
            C12FB c12fb = this.a.LIZIZ;
            if (c12fb != null) {
                c12fb.LIZIZ(downloadInfo);
            }
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onStart(DownloadInfo downloadInfo) {
            UpdateLogKt.LIZIZ("download start");
            C12F3.LJI = true;
            C12FB c12fb = this.a.LIZIZ;
            if (c12fb != null) {
                c12fb.LIZ(downloadInfo);
            }
        }

        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
        public final void onProgress(DownloadInfo downloadInfo) {
            Integer numValueOf;
            C12FB c12fb = this.a.LIZIZ;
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
            C12F3.LJI = false;
            C12FB c12fb = this.a.LIZIZ;
            if (c12fb != null) {
                c12fb.onSuccessed(downloadInfo);
            }
            UpdateLogKt.LIZIZ("download success");
            UpdateManager updateManager = UpdateManager.LIZ;
            int i = this.a.LIZ;
            HashMap map = new HashMap();
            updateManager.getClass();
            String strLJFF = UpdateManager.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            map.put("download_url", strLJFF);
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
            C12F3.LJI = false;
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
            updateManager.getClass();
            String strLJFF = UpdateManager.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            map.put("download_url", strLJFF);
            UpdateManager.LJIILLIIL(i, "downloaderFailed", map);
            if (this.a.LIZLLL == 1) {
                UpdateLogKt.LIZIZ("diff update fail and start to full download");
                this.a.LIZIZ();
            }
            C12FB c12fb = this.a.LIZIZ;
            if (c12fb != null) {
                c12fb.LIZIZ(downloadInfo);
            }
        }
    };

    public final void LIZ() {
        String strLIZIZ;
        String strLIZ;
        int iIntValue;
        UpdateManager.LIZ.getClass();
        C964300b5l c964300b5lLIZLLL = UpdateManager.LIZLLL();
        String strLJIIIZ = null;
        if (c964300b5lLIZLLL != null) {
            strLIZIZ = c964300b5lLIZLLL.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C964300b5l c964300b5lLIZLLL2 = UpdateManager.LIZLLL();
        if (c964300b5lLIZLLL2 != null) {
            strLIZ = c964300b5lLIZLLL2.LIZ();
        } else {
            strLIZ = null;
        }
        C19765312Eu c19765312Eu = UpdateManager.LIZJ;
        if (c19765312Eu != null) {
            strLJIIIZ = c19765312Eu.LJIIIZ();
        }
        if (!TextUtils.isEmpty(strLIZIZ) && !TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(strLJIIIZ)) {
            this.LIZLLL = 1;
            Intrinsics.checkNotNull(strLIZIZ);
            String strLJIIIIZZ = UpdateManager.LJIIIIZZ();
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "";
            }
            Intrinsics.checkNotNull(strLJIIIZ);
            int iLJII = UpdateManager.LJII();
            Integer numLJI = UpdateManager.LJI();
            if (numLJI != null) {
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = 0;
            }
            new C19589611dr(strLIZIZ, strLJIIIIZZ, strLJIIIZ, iLJII, iIntValue, this.LIZ, strLIZ, this.LJ, this.LJFF, this.LIZJ).LIZ();
            return;
        }
        UpdateLogKt.LIZIZ("diff condition fail and start to full download");
        LIZIZ();
    }

    public final void LIZIZ() {
        String strLJIIIZ;
        int iIntValue;
        UpdateManager.LIZ.getClass();
        String strLJFF = UpdateManager.LJFF();
        if (strLJFF == null) {
            return;
        }
        C19765312Eu c19765312Eu = UpdateManager.LIZJ;
        String strLJI = null;
        if (c19765312Eu != null && (strLJIIIZ = c19765312Eu.LJIIIZ()) != null) {
            C19765312Eu c19765312Eu2 = UpdateManager.LIZJ;
            if (c19765312Eu2 != null) {
                strLJI = c19765312Eu2.LJI();
            }
            if (strLJFF.length() > 0 && strLJIIIZ.length() > 0) {
                this.LIZLLL = 0;
                int iLJII = UpdateManager.LJII();
                Integer numLJI = UpdateManager.LJI();
                if (numLJI != null) {
                    iIntValue = numLJI.intValue();
                } else {
                    iIntValue = 0;
                }
                new C19589711ds(strLJFF, strLJIIIZ, iLJII, iIntValue, this.LIZ, strLJI, this.LJ, this.LJFF, this.LIZJ).LIZ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.12F5] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.12FG] */
    public C12F3(int i, C12FB c12fb, boolean z) {
        this.LIZ = i;
        this.LIZIZ = c12fb;
        this.LIZJ = z;
    }
}
