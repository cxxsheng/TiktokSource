package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.AppDownloadServiceManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.UpdateTokenCertHelper;
import com.ss.android.ugc.aweme.update.ab.UpdateInstallSaveVideoAB;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19589711ds implements IAppDownloadEventListener, IDownloadListener {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final IAppDownloadEventListener h;
    public final IDownloadListener i;
    public final boolean j;
    public long k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f3978m;

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final String getNotifyProcessName() {
        String notifyProcessName;
        IAppDownloadEventListener iAppDownloadEventListener = this.h;
        String notifyProcessName2 = null;
        if (iAppDownloadEventListener != null) {
            notifyProcessName = iAppDownloadEventListener.getNotifyProcessName();
        } else {
            notifyProcessName = null;
        }
        if (!TextUtils.isEmpty(notifyProcessName)) {
            IAppDownloadEventListener iAppDownloadEventListener2 = this.h;
            if (iAppDownloadEventListener2 != null) {
                notifyProcessName2 = iAppDownloadEventListener2.getNotifyProcessName();
            }
            Intrinsics.checkNotNull(notifyProcessName2);
            return notifyProcessName2;
        }
        return "aweme_update";
    }

    public final void LIZ() {
        UpdateLogKt.LIZIZ("downloadApk in downloader");
        UpdateManager.LIZ.getClass();
        String strLJIIIIZZ = UpdateManager.LJIIIIZZ();
        if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJIIIIZZ);
                sb.append('/');
                sb.append(this.b);
                File file = new File(StringBuilderCache.release(sb));
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd18", "dowapk", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
            int downloadId = DownloadComponentManager.getDownloadId(this.a, strLJIIIIZZ);
            this.k = System.currentTimeMillis();
            AbstractC19578111c0 abstractC19578111c0With = AppDownloadServiceManager.INSTANCE.getAppDownloadService().with(this.a, (Object) TokenCert.Companion.with("bpea-update_manager_downloader"));
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            abstractC19578111c0With.LIZJ = appContextManager.getStringAppName();
            abstractC19578111c0With.LJJJIL = this.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("install_with_same_version_code", 1);
            jSONObject.put("auto_install_when_resume", 0);
            abstractC19578111c0With.LJJJJ = jSONObject;
            abstractC19578111c0With.LJIIZILJ = appContextManager.getApplicationContext().getPackageName();
            abstractC19578111c0With.LJJJJI = this;
            abstractC19578111c0With.LJFF = strLJIIIIZZ;
            abstractC19578111c0With.LJJIII = false;
            if (!this.j) {
                abstractC19578111c0With.LJIILJJIL = true;
                if (((Boolean) UpdateInstallSaveVideoAB.LIZ.getValue()).booleanValue()) {
                    abstractC19578111c0With.LJJJJIZL = false;
                } else {
                    abstractC19578111c0With.LJJJJIZL = true;
                }
                abstractC19578111c0With.LJJJJJ = new C19580911cS(downloadId, this.c);
            } else {
                abstractC19578111c0With.LJIILJJIL = false;
            }
            String str = this.g;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            abstractC19578111c0With.LJIJ = str;
            abstractC19578111c0With.monitorScene("update_download_apk");
            abstractC19578111c0With.mainThreadListener(this);
            abstractC19578111c0With.LJJIIJ = true;
            abstractC19578111c0With.LJJIL = true;
            abstractC19578111c0With.download();
            UpdateManager updateManager = UpdateManager.LIZ;
            String str3 = this.f3978m;
            int i = this.f;
            HashMap map = new HashMap();
            updateManager.getClass();
            String strLJFF = UpdateManager.LJFF();
            if (strLJFF != null) {
                str2 = strLJFF;
            }
            map.put("download_url", str2);
            UpdateManager.LJIILLIIL(i, str3, map);
            return;
        }
        UpdateLogKt.LIZIZ("download fail because of savePath null");
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppDownloadCancel(DownloadInfo downloadInfo) {
        IAppDownloadEventListener iAppDownloadEventListener = this.h;
        if (iAppDownloadEventListener != null) {
            iAppDownloadEventListener.onAppDownloadCancel(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onCanceled(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onFirstStart(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onFirstSuccess(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onPause(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onPrepare(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onProgress(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onStart(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final boolean installIntercept(boolean z) {
        IAppDownloadEventListener iAppDownloadEventListener = this.h;
        if (iAppDownloadEventListener != null) {
            return iAppDownloadEventListener.installIntercept(z);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        Long lValueOf;
        File fileLJIIL;
        UpdateManager updateManager = UpdateManager.LIZ;
        String str = this.l;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
        if (downloadInfo != null) {
            lValueOf = Long.valueOf(downloadInfo.getTotalBytes());
        } else {
            lValueOf = null;
        }
        int i = this.f;
        updateManager.getClass();
        UpdateManager.LJIIZILJ(str, jCurrentTimeMillis, "apk", lValueOf, true, i);
        int i2 = this.d;
        int i3 = this.e;
        UpdateManager.LJFF = i2;
        Lazy lazy = UpdateManager.LIZIZ;
        ((Keva) lazy.getValue()).storeInt("download_version", i2);
        UpdateManager.LJI = i3;
        ((Keva) lazy.getValue()).storeInt("package_type", i3);
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onSuccessed(downloadInfo);
        }
        if (!this.j && ((Boolean) UpdateInstallSaveVideoAB.LIZ.getValue()).booleanValue() && (fileLJIIL = UpdateManager.LJIIL()) != null) {
            UpdateTokenCertHelper updateTokenCertHelper = UpdateTokenCertHelper.LIZ;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            int i4 = this.d;
            updateTokenCertHelper.getClass();
            UpdateTokenCertHelper.LIZIZ(applicationContext, fileLJIIL, i4, false);
            UpdateLogKt.LIZJ("全量包，跳转系统安装页面");
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppInstalled(Context context, String str) {
        IAppDownloadEventListener iAppDownloadEventListener = this.h;
        if (iAppDownloadEventListener != null) {
            iAppDownloadEventListener.onAppInstalled(context, str);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onRetry(downloadInfo, baseException);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onRetryDelay(downloadInfo, baseException);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        Long lValueOf;
        UpdateManager updateManager = UpdateManager.LIZ;
        String str = this.l;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
        if (downloadInfo != null) {
            lValueOf = Long.valueOf(downloadInfo.getTotalBytes());
        } else {
            lValueOf = null;
        }
        int i = this.f;
        updateManager.getClass();
        UpdateManager.LJIIZILJ(str, jCurrentTimeMillis, "apk", lValueOf, false, i);
        IDownloadListener iDownloadListener = this.i;
        if (iDownloadListener != null) {
            iDownloadListener.onFailed(downloadInfo, baseException);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppInstallError(int i, String str, String str2, String str3) {
        IAppDownloadEventListener iAppDownloadEventListener = this.h;
        if (iAppDownloadEventListener != null) {
            iAppDownloadEventListener.onAppInstallError(i, str, str2, str3);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public void onAppDownloadEvent(int i, String str, int i2, long j) {
        IAppDownloadEventListener iAppDownloadEventListener = this.h;
        if (iAppDownloadEventListener != null) {
            iAppDownloadEventListener.onAppDownloadEvent(i, str, i2, j);
        }
    }

    public C19589711ds(String url, String realVersionName, int i, int i2, int i3, String str, IAppDownloadEventListener iAppDownloadEventListener, IDownloadListener iDownloadListener, boolean z) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(realVersionName, "realVersionName");
        this.a = url;
        this.b = "install_dmt.apk";
        this.c = realVersionName;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = str;
        this.h = iAppDownloadEventListener;
        this.i = iDownloadListener;
        this.j = z;
        this.k = System.currentTimeMillis();
        if (z) {
            str2 = "pre_download";
        } else {
            str2 = "download";
        }
        this.l = str2;
        if (z) {
            str3 = "pre_downloaderStart";
        } else {
            str3 = "downloaderStart";
        }
        this.f3978m = str3;
    }
}
