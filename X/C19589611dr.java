package X;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.AppDownloadServiceManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19589611dr implements IAppDownloadEventListener, IDownloadListener {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public final int h;
    public final String i;
    public final IAppDownloadEventListener j;
    public final IDownloadListener k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final String f3977m;
    public final String n;
    public final String o;
    public C19580911cS p;
    public long q;

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final String getNotifyProcessName() {
        String notifyProcessName;
        IAppDownloadEventListener iAppDownloadEventListener = this.j;
        String notifyProcessName2 = null;
        if (iAppDownloadEventListener != null) {
            notifyProcessName = iAppDownloadEventListener.getNotifyProcessName();
        } else {
            notifyProcessName = null;
        }
        if (!TextUtils.isEmpty(notifyProcessName)) {
            IAppDownloadEventListener iAppDownloadEventListener2 = this.j;
            if (iAppDownloadEventListener2 != null) {
                notifyProcessName2 = iAppDownloadEventListener2.getNotifyProcessName();
            }
            Intrinsics.checkNotNull(notifyProcessName2);
            return notifyProcessName2;
        }
        return "aweme_update";
    }

    public final void LIZ() {
        String strLIZIZ;
        String str = this.b;
        if (str != null && str.length() != 0) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.b);
                sb.append('/');
                sb.append(this.c);
                File file = new File(StringBuilderCache.release(sb));
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.dif1", "dowapkwpech", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
            UpdateLogKt.LIZIZ("patch download start");
            int downloadId = DownloadComponentManager.getDownloadId(this.a, this.b);
            this.q = System.currentTimeMillis();
            AbstractC19578111c0 abstractC19578111c0With = AppDownloadServiceManager.INSTANCE.getAppDownloadService().with(this.a, (Object) TokenCert.Companion.with("bpea-update_manager_downloader"));
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            abstractC19578111c0With.LIZJ = appContextManager.getStringAppName();
            abstractC19578111c0With.LJJJIL = this.c;
            abstractC19578111c0With.LJIIZILJ = appContextManager.getApplicationContext().getPackageName();
            abstractC19578111c0With.LJJJJI = this;
            abstractC19578111c0With.LJFF = this.b;
            abstractC19578111c0With.LJJIII = true;
            abstractC19578111c0With.LJJJJJ = this.p;
            if (!this.l) {
                C19580911cS c19580911cS = new C19580911cS(downloadId, this.e);
                this.p = c19580911cS;
                abstractC19578111c0With.LJIILJJIL = true;
                abstractC19578111c0With.LJJJJIZL = false;
                abstractC19578111c0With.LJJJJJ = c19580911cS;
            } else {
                abstractC19578111c0With.LJIILJJIL = false;
                abstractC19578111c0With.LJJJJIZL = false;
            }
            String str2 = this.i;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            abstractC19578111c0With.LJIJ = str2;
            abstractC19578111c0With.monitorScene("update_download_diff_apk");
            abstractC19578111c0With.mainThreadListener(this);
            abstractC19578111c0With.LJJIIJ = true;
            abstractC19578111c0With.download();
            UpdateManager updateManager = UpdateManager.LIZ;
            String str4 = this.o;
            int i = this.h;
            HashMap map = new HashMap();
            updateManager.getClass();
            C964300b5l c964300b5lLIZLLL = UpdateManager.LIZLLL();
            if (c964300b5lLIZLLL != null && (strLIZIZ = c964300b5lLIZLLL.LIZIZ()) != null) {
                str3 = strLIZIZ;
            }
            map.put("download_url", str3);
            UpdateManager.LJIILLIIL(i, str4, map);
            return;
        }
        UpdateLogKt.LIZIZ("diff download fail because of savePath null");
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppDownloadCancel(DownloadInfo downloadInfo) {
        IAppDownloadEventListener iAppDownloadEventListener = this.j;
        if (iAppDownloadEventListener != null) {
            iAppDownloadEventListener.onAppDownloadCancel(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onFirstStart(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onFirstSuccess(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onPause(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onPrepare(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onProgress(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onStart(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final boolean installIntercept(boolean z) {
        IAppDownloadEventListener iAppDownloadEventListener = this.j;
        if (iAppDownloadEventListener != null) {
            return iAppDownloadEventListener.installIntercept(z);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onCanceled(downloadInfo);
        }
        this.p = null;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(final DownloadInfo downloadInfo) {
        Long lValueOf;
        UpdateLogKt.LIZIZ("patch download succeeded");
        UpdateManager updateManager = UpdateManager.LIZ;
        String str = this.f3977m;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.q;
        if (downloadInfo != null) {
            lValueOf = Long.valueOf(downloadInfo.getTotalBytes());
        } else {
            lValueOf = null;
        }
        int i = this.h;
        updateManager.getClass();
        UpdateManager.LJIIZILJ(str, jCurrentTimeMillis, "patch", lValueOf, true, i);
        ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.12Hm
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.a.b);
                    sb.append('/');
                    sb.append(this.a.d);
                    File file = new File(StringBuilderCache.release(sb));
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.DiffUpdateDownloader$onSuccessed$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
                UpdateLogKt.LIZIZ("onSuccessed start patch");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = "345569";
                }
                String str2 = (String) callScope.getCallResult().value;
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                Context applicationContext = appContextManager.getApplicationContext();
                C19772512Ho c19772512Ho = new C19772512Ho(applicationContext, str2);
                c19772512Ho.LIZIZ = DeviceRegisterManager.getDeviceId();
                File file2 = new File(appContextManager.getApplicationContext().getApplicationInfo().sourceDir);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.a.b);
                sb2.append('/');
                sb2.append(this.a.c);
                File file3 = new File(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.a.b);
                sb3.append('/');
                sb3.append(this.a.d);
                File file4 = new File(StringBuilderCache.release(sb3));
                if (c19772512Ho.LIZIZ == null) {
                    c19772512Ho.LIZIZ = "";
                }
                C19772412Hn c19772412HnLIZ = C19772412Hn.LIZ();
                String str3 = c19772512Ho.LIZIZ;
                synchronized (c19772412HnLIZ) {
                    if (!c19772412HnLIZ.LIZIZ) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("aid", "3913");
                            jSONObject.put("device_id", str3);
                            jSONObject.put("host_aid", "3913");
                            jSONObject.put("channel", "diff-patch");
                            jSONObject.put("sdk_version_code", 1);
                            jSONObject.put("sdk_version_name", "1.0.1-alpha.12");
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.patch.mon.MonitorService", "in", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        SDKMonitorUtils.setConfigUrl("3913", C19772412Hn.LIZLLL);
                        SDKMonitorUtils.setDefaultReportUrl("3913", C19772412Hn.LJ);
                        SDKMonitorUtils.initMonitor(applicationContext, "3913", jSONObject, null);
                        c19772412HnLIZ.LIZIZ = true;
                    }
                }
                Context context = c19772512Ho.LIZ;
                C19772712Hq c19772712Hq = new C19772712Hq(context, c19772512Ho.LIZJ, file2, file3, file4);
                C19590311dy c19590311dy = new C19590311dy(jCurrentTimeMillis2, this.a, downloadInfo);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C19772612Hp c19772612Hp = c19772712Hq.LJIIIIZZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("start patch oldFile: ");
                sb4.append(file2);
                sb4.append("diffFile: ");
                sb4.append(file3);
                sb4.append("outputFile: ");
                sb4.append(file4);
                StringBuilderCache.release(sb4);
                c19772612Hp.getClass();
                try {
                    C19773212Hv c19773212Hv = new C19773212Hv(file2, file3, file4);
                    c19773212Hv.LJ = c19772712Hq.LJIIIIZZ;
                    C549060LYn.LIZ().getClass();
                    File file5 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "diff-patch-temp");
                    C0LY3.LIZIZ(file5);
                    c19773212Hv.LJFF = file5;
                    C19772812Hr c19772812Hr = c19772712Hq.LJII;
                    C1756980viH c1756980viH = c19773212Hv.LJII;
                    ArrayList arrayList = (ArrayList) ((HashMap) c1756980viH.LIZ).get("delete_old_pkg_signature");
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        ((HashMap) c1756980viH.LIZ).put("delete_old_pkg_signature", arrayList);
                    }
                    arrayList.add(c19772812Hr);
                    c19773212Hv.LIZ(c19772712Hq.LJFF);
                    c19772712Hq.LIZJ(jElapsedRealtime, c19773212Hv.LIZIZ, c19590311dy);
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        });
    }

    public final void LIZIZ(String str) {
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
        try {
            File file = new File(this.b + '/' + this.c);
            if (file.exists()) {
                zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            } else {
                zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = false;
            }
            UpdateLogKt.LIZIZ("deleteDiffCache from:" + str + " deleteSuccess:" + zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.dif1", "trdeldifca", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppInstalled(Context context, String str) {
        IAppDownloadEventListener iAppDownloadEventListener = this.j;
        if (iAppDownloadEventListener != null) {
            iAppDownloadEventListener.onAppInstalled(context, str);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onRetry(downloadInfo, baseException);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onRetryDelay(downloadInfo, baseException);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        C19580911cS c19580911cS = this.p;
        if (c19580911cS != null) {
            c19580911cS.LIZJ = true;
            c19580911cS.cancel();
        }
        Long lValueOf = null;
        this.p = null;
        UpdateManager updateManager = UpdateManager.LIZ;
        String str = this.f3977m;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.q;
        if (downloadInfo != null) {
            lValueOf = Long.valueOf(downloadInfo.getTotalBytes());
        }
        int i = this.h;
        updateManager.getClass();
        UpdateManager.LJIIZILJ(str, jCurrentTimeMillis, "patch", lValueOf, false, i);
        IDownloadListener iDownloadListener = this.k;
        if (iDownloadListener != null) {
            iDownloadListener.onFailed(downloadInfo, baseException);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppInstallError(int i, String str, String str2, String str3) {
        IAppDownloadEventListener iAppDownloadEventListener = this.j;
        if (iAppDownloadEventListener != null) {
            iAppDownloadEventListener.onAppInstallError(i, str, str2, str3);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public void onAppDownloadEvent(int i, String str, int i2, long j) {
        IAppDownloadEventListener iAppDownloadEventListener = this.j;
        if (iAppDownloadEventListener != null) {
            iAppDownloadEventListener.onAppDownloadEvent(i, str, i2, j);
        }
    }

    public C19589611dr(String url, String savePath, String realVersionName, int i, int i2, int i3, String str, IAppDownloadEventListener iAppDownloadEventListener, IDownloadListener iDownloadListener, boolean z) {
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(realVersionName, "realVersionName");
        this.a = url;
        this.b = savePath;
        this.c = "install_dmt.apk.diff";
        this.d = "install_dmt.apk";
        this.e = realVersionName;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = str;
        this.j = iAppDownloadEventListener;
        this.k = iDownloadListener;
        this.l = z;
        if (z) {
            str2 = "pre_download";
        } else {
            str2 = "download";
        }
        this.f3977m = str2;
        if (z) {
            str3 = "pre_patch";
        } else {
            str3 = "patch";
        }
        this.n = str3;
        if (z) {
            str4 = "pre_patch_downloaderStart";
        } else {
            str4 = "patch_downloaderStart";
        }
        this.o = str4;
        this.q = System.currentTimeMillis();
    }
}
