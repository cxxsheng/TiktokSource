package X;

import Y.AComparatorS104S0101000_39;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.android.gamecp.downloadad.api.constant.AdBaseConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.depend.AbsInnerEventListener;
import com.ss.android.socialbase.downloader.depend.AbsReserveWifiStatusListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.md5.TTMd5;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19550511Ue {
    public static volatile C19550511Ue LIZLLL;
    public final C19550011Tz LIZIZ = C19550011Tz.LJIIIIZZ();
    public final C19550711Ug LIZ = new Object() { // from class: X.11Ug
    };
    public final C19550811Uh LIZJ = new Object() { // from class: X.11Uh
    };

    public static DownloadInfo LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return AppDownloader.getInstance().getAppDownloadInfo(C11XO.LIZ(), str);
    }

    public static DownloadInfo LIZJ(String str) {
        if (TextUtils.isEmpty(null)) {
            return LIZIZ(str);
        }
        return Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(str, null);
    }

    public static C19550511Ue LIZLLL(final Context context) {
        if (LIZLLL == null) {
            synchronized (C19550511Ue.class) {
                if (LIZLLL == null) {
                    C11UO.LIZ(new Runnable() { // from class: X.11Uf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C19550511Ue.LIZLLL = new C19550511Ue(context);
                        }
                    });
                }
            }
        }
        return LIZLLL;
    }

    public final void LIZ(InterfaceC19539211Pv interfaceC19539211Pv) {
        C19550011Tz c19550011Tz = this.LIZIZ;
        if (interfaceC19539211Pv != null) {
            c19550011Tz.LIZLLL.add(new SoftReference(interfaceC19539211Pv));
        } else {
            c19550011Tz.getClass();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.11Ug] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.11Uh] */
    public C19550511Ue(final Context context) {
        System.currentTimeMillis();
        JSONObject jSONObject = C11XO.LIZ;
        if (context != null && context.getApplicationContext() != null) {
            C11XO.LIZIZ = context.getApplicationContext();
            Downloader.getInstance(C11XO.LIZ());
            C11UL c11ul = C11MF.LIZ;
            c11ul.getClass();
            C19569611ad c19569611ad = C11L7.LIZ;
            c19569611ad.LIZJ(new RunnableC19530311Mk(c11ul), true);
            AppDownloader.getInstance().init(C11XO.LIZ(), "game_misc_config", new C19557311Wu(), new AbsAppDownloadEventHandler(context) { // from class: X.11WL
                public static final String b = C11WL.class.getSimpleName();
                public final Context a;

                @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.downloader.depend.IBizCallback
                public final String getMonitorScene() {
                    return "game_promote_download";
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
                public final boolean isForbidInvalidatePackageInstall() {
                    if (C11WN.LIZIZ == null) {
                        synchronized (C11WN.class) {
                            if (C11WN.LIZIZ == null) {
                                C11WN.LIZIZ = new C11WN();
                            }
                        }
                    }
                    C11WN.LIZIZ.getClass();
                    C19567811aL c19567811aL = C19565611Zz.LIZ;
                    C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
                    if (c11pa == null || c11pa.getTTDownloaderAdSettings().optInt("forbid_invalidte_download_file_install", 0) != 1) {
                        return false;
                    }
                    return true;
                }

                {
                    this.a = context.getApplicationContext();
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
                public final void handleDownloadCancel(final DownloadInfo downloadInfo) {
                    final C11XA c11xaLJIIIZ;
                    if (downloadInfo == null) {
                        return;
                    }
                    final C19550011Tz c19550011TzLJIIIIZZ = C19550011Tz.LJIIIIZZ();
                    c19550011TzLJIIIIZZ.getClass();
                    if (TextUtils.isEmpty(downloadInfo.getTaskKey())) {
                        c11xaLJIIIZ = C11MF.LIZ.LJI(downloadInfo);
                    } else {
                        c11xaLJIIIZ = C11MF.LIZ.LJIIIZ(downloadInfo.getTaskKey());
                    }
                    c19550011TzLJIIIIZZ.LIZ.post(new Runnable() { // from class: X.11Py
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Iterator<Object> it = c19550011TzLJIIIIZZ.LIZLLL.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (next instanceof InterfaceC19539211Pv) {
                                    ((InterfaceC19539211Pv) next).onCanceled(downloadInfo);
                                } else if (next instanceof SoftReference) {
                                    SoftReference softReference = (SoftReference) next;
                                    if (softReference.get() instanceof InterfaceC19539211Pv) {
                                        ((InterfaceC19539211Pv) softReference.get()).onCanceled(downloadInfo);
                                    }
                                }
                            }
                            C11XA c11xa = c11xaLJIIIZ;
                            if (c11xa == null) {
                                return;
                            }
                            C19550011Tz c19550011Tz = c19550011TzLJIIIIZZ;
                            DownloadInfo downloadInfo2 = downloadInfo;
                            c19550011Tz.getClass();
                            C11PW c11pw = new C11PW();
                            c11pw.LIZIZ(downloadInfo2);
                            c11pw.LIZ(c11xa);
                            List<InterfaceC19539611Pz> listLJII = C19550011Tz.LJII(c11xaLJIIIZ);
                            if (listLJII != null) {
                                Iterator it2 = ((ArrayList) listLJII).iterator();
                                while (it2.hasNext()) {
                                    ((InterfaceC19539611Pz) it2.next()).LJIIIZ(c11pw);
                                }
                            }
                        }
                    });
                    C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
                    if (c11xaLJI != null && !c11xaLJI.LJJLJLI) {
                        C11YS.LJIJI(c11xaLJI, downloadInfo, null);
                    }
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
                public final void handleAppInstalled(Context context2, String str) {
                    C11W1.LJ(b, "handleAppInstalled", "接收到了底层库返回的安装完成事件");
                    C11X9.LJIILIIL().LJIILL(str, 1);
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
                public final boolean installIntercept(int i, boolean z) {
                    C11WO c11wo = (C11WO) C19565611Zz.LIZ(C11WO.class);
                    if (c11wo != null && c11wo.installInterceptChecker(z)) {
                        return true;
                    }
                    return false;
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler
                public final void handleAppInstalled(DownloadInfo downloadInfo, Context context2, String str) {
                    super.handleAppInstalled(downloadInfo, context2, str);
                }

                @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
                public final void handleAppInstallError(int i, int i2, String str, String str2, String str3) {
                    final DownloadInfo downloadInfo;
                    Context context2 = this.a;
                    if (context2 != null && (downloadInfo = Downloader.getInstance(context2).getDownloadInfo(i)) != null && downloadInfo.getStatus() == -3) {
                        downloadInfo.setPackageName(str2);
                        if (C11WN.LIZIZ == null) {
                            synchronized (C11WN.class) {
                                if (C11WN.LIZIZ == null) {
                                    C11WN.LIZIZ = new C11WN();
                                }
                            }
                        }
                        C11WN c11wn = C11WN.LIZIZ;
                        Context context3 = this.a;
                        c11wn.getClass();
                        C19567811aL c19567811aL = C19565611Zz.LIZ;
                        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
                        if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("forbid_invalidte_download_file_install", 0) == 1) {
                            try {
                                DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
                                if (downloadFile.exists()) {
                                    downloadFile.delete();
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.AdDownloadSecurityManager", "dealInvalidateDownloadFile", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            if (c11wn.LIZ == null) {
                                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler, "AdDownloadSecurityManager_dealInvalidateDownloadFile_mMainHandler");
                                c11wn.LIZ = transmitHandler;
                            }
                            final String url = downloadInfo.getUrl();
                            Downloader.getInstance(context3).clearDownloadData(downloadInfo.getId());
                            final InterfaceC19564511Zo interfaceC19564511Zo = (InterfaceC19564511Zo) C19565611Zz.LIZIZ(InterfaceC19564511Zo.class);
                            c11wn.LIZ.post(new Runnable() { // from class: X.11Vh
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C19563311Zc c19563311ZcLJIILLIIL;
                                    boolean z;
                                    InterfaceC19564511Zo interfaceC19564511Zo2 = interfaceC19564511Zo;
                                    if (interfaceC19564511Zo2 != null) {
                                        interfaceC19564511Zo2.LIZ(3, C11XO.LIZ(), null, "下载失败，请重试！", 0);
                                    }
                                    C19560511Ya c19560511YaLJFF = C19550011Tz.LJIIIIZZ().LJFF(url);
                                    C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
                                    if (c11xaLJI != null) {
                                        C11UI c11ui = c11xaLJI.LIZ;
                                        c19563311ZcLJIILLIIL = C11ZL.LJIILLIIL(c11ui.LJJI, c11ui.LJFF, c11ui.LJJIFFI);
                                    } else {
                                        c19563311ZcLJIILLIIL = null;
                                    }
                                    if (c19560511YaLJFF != null && ((ConcurrentHashMap) c19560511YaLJFF.LJ).size() != 0) {
                                        Iterator it = ((ArrayList) C11YZ.LIZJ(InterfaceC19536711Ow.class, c19560511YaLJFF.LJ)).iterator();
                                        while (it.hasNext()) {
                                            InterfaceC19536711Ow interfaceC19536711Ow = (InterfaceC19536711Ow) it.next();
                                            if (c19563311ZcLJIILLIIL != null && c19563311ZcLJIILLIIL.LIZ()) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            interfaceC19536711Ow.LJFF(z);
                                        }
                                        DownloadInfo downloadInfo2 = c19560511YaLJFF.LJI;
                                        if (downloadInfo2 != null) {
                                            downloadInfo2.setStatus(-4);
                                        }
                                    }
                                }
                            });
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:76:0x01f8  */
                @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void handleDownloadEvent(int r16, int r17, java.lang.String r18, int r19, long r20) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 546
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C11WL.handleDownloadEvent(int, int, java.lang.String, int, long):void");
                }
            }, new C19553711Vk());
            C11X3 c11x3 = new C11X3();
            AppDownloader.getInstance().setAppDownloadLaunchResumeListener(c11x3);
            Downloader.getInstance(context).registerDownloadCacheSyncListener(c11x3);
            AppDownloader.getInstance().setReserveWifiStatusListener(new AbsReserveWifiStatusListener() { // from class: X.11Mu
                @Override // com.ss.android.socialbase.downloader.depend.AbsReserveWifiStatusListener, com.ss.android.socialbase.downloader.depend.IBizCallback
                public final String getMonitorScene() {
                    return "game_promote_download";
                }

                @Override // com.ss.android.socialbase.downloader.downloader.IReserveWifiStatusListener
                public final void onStatusChanged(DownloadInfo downloadInfo, int i, int i2) throws JSONException {
                    C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.putOpt("reserve_wifi_source", Integer.valueOf(i2));
                        jSONObject2.putOpt("reserve_wifi_status", Integer.valueOf(i));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.ReserveWifiStatusImpl", "onStatusChanged", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C19531211Mt.LIZ.getClass();
                    AdEventHandler.LJIILJJIL(0, c11xaLJI, "pause_reserve_wifi", jSONObject2);
                }
            });
            DownloadComponentManager.setDownloadEventListener(new AbsInnerEventListener() { // from class: X.11Uj
                @Override // com.ss.android.socialbase.downloader.depend.AbsInnerEventListener, com.ss.android.socialbase.downloader.depend.IBizCallback
                public final String getMonitorScene() {
                    return "game_promote_download";
                }

                @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
                public void onUnityEvent(int i, String str, JSONObject jSONObject2) {
                    C11XA c11xaLJI;
                    DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i);
                    if (downloadInfo == null || (c11xaLJI = C11MF.LIZ.LJI(downloadInfo)) == null) {
                        return;
                    }
                    C19531211Mt.LIZ.getClass();
                    AdEventHandler.LJIILJJIL(0, c11xaLJI, str, jSONObject2);
                }

                @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
                public void onEvent(int i, String str, JSONObject jSONObject2) throws JSONException {
                    C11XA c11xaLJI;
                    int iCheckMd5;
                    DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i);
                    if (downloadInfo == null || (c11xaLJI = C11MF.LIZ.LJI(downloadInfo)) == null) {
                        return;
                    }
                    if ("install_view_result".equals(str)) {
                        jSONObject2 = C11ZL.LJIIIZ(jSONObject2);
                        C11X9.LJIILJJIL(jSONObject2, downloadInfo);
                        C11X9.LJI(c11xaLJI, downloadInfo, jSONObject2);
                        if (DownloadSetting.obtain(downloadInfo.getId()).optInt("install_view_result_check_ttmd5", 1) == 1) {
                            String string = KevaSpAopHook.getSharedPreferences(C11XO.LIZ(), "sp_game_promote_ttdownloader_md5", 0).getString(String.valueOf(c11xaLJI.LIZ.LIZ), null);
                            if (TextUtils.isEmpty(string)) {
                                string = C11LB.LIZ(downloadInfo.getTargetFilePath());
                            }
                            String targetFilePath = downloadInfo.getTargetFilePath();
                            if (TextUtils.isEmpty(targetFilePath)) {
                                iCheckMd5 = 5;
                            } else {
                                iCheckMd5 = TTMd5.checkMd5(string, new File(targetFilePath));
                            }
                            C11ZL.LJJIIJ(jSONObject2, "ttmd5_status", Integer.valueOf(iCheckMd5));
                        }
                        C11ZL.LJJIIJ(jSONObject2, "model_id", Long.valueOf(c11xaLJI.LIZ.LIZ));
                    }
                    if ("install_prepare_view_result".equals(str)) {
                        jSONObject2 = C11ZL.LJIIIZ(jSONObject2);
                        C11X9.LJIILJJIL(jSONObject2, downloadInfo);
                        if (jSONObject2.optInt("by_user") == 1) {
                            C11ZL.LJJIIJ(jSONObject2, "install_way", "manual_install");
                        } else {
                            C11ZL.LJJIIJ(jSONObject2, "install_way", "auto_install");
                        }
                        C11ZL.LJJIIJ(jSONObject2, "model_id", Long.valueOf(c11xaLJI.LIZ.LIZ));
                    }
                    C19531211Mt.LIZ.getClass();
                    AdEventHandler.LJIIJJI(null, str, jSONObject2, c11xaLJI);
                }
            });
            AppDownloader appDownloader = AppDownloader.getInstance();
            if (C11X6.b == null) {
                synchronized (C11X6.class) {
                    if (C11X6.b == null) {
                        C11X6.b = new C11X6();
                    }
                }
            }
            appDownloader.setBeforeAppInstallInterceptor(C11X6.b);
            AppDownloader.getInstance().setMockNotificationProgressHandler(C11YX.LIZ());
            final C11MM c11mm = C11MN.LIZ;
            c11mm.getClass();
            c19569611ad.LJ(new Runnable() { // from class: X.11MP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SharedPreferences sharedPreferencesLIZIZ = C11L3.LIZIZ("sp_game_download_install_correct");
                    if (sharedPreferencesLIZIZ != null) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(sharedPreferencesLIZIZ.getString("nativemodel_install_correct_timestamp", ""));
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String strOptString = jSONObject2.optString(next, GeckoXAdapter.INVALID_BUCKET_ID);
                                if (!TextUtils.equals(strOptString, GeckoXAdapter.INVALID_BUCKET_ID)) {
                                    C11MM c11mm2 = c11mm;
                                    long jLongValue = Long.valueOf(next).longValue();
                                    long jLongValue2 = Long.valueOf(strOptString).longValue();
                                    c11mm2.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue2;
                                    C11XA c11xaLJFF = C11MF.LIZ.LJFF(jLongValue);
                                    if (c11xaLJFF != null && C11X4.LJIILIIL(c11xaLJFF).optInt("check_install_correct", 1) == 1) {
                                        if (jCurrentTimeMillis > C11X4.LJIILIIL(c11xaLJFF).optLong("check_install_correct_delay_time", 1800000L)) {
                                            C11X9 c11x9LJIILIIL = C11X9.LJIILIIL();
                                            c11x9LJIILIIL.LJ();
                                            C11L7.LIZ.LJ(new C19551211Ul(c11x9LJIILIIL, c11xaLJFF, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), 5000L);
                                        } else {
                                            C11X9 c11x9LJIILIIL2 = C11X9.LJIILIIL();
                                            c11x9LJIILIIL2.LJ();
                                            C11L7.LIZ.LJ(new C19551211Ul(c11x9LJIILIIL2, c11xaLJFF, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), jCurrentTimeMillis);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadInstallCorrectHelper$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            final C11YR c11yrLJ = C11YR.LJ();
            c11yrLJ.getClass();
            try {
                c19569611ad.LIZ().schedule(new Runnable() { // from class: X.11Un
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = 10;
                        do {
                            C19567811aL c19567811aL = C19565611Zz.LIZ;
                            C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
                            if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("enable_download_task_queue", 0) == 1) {
                                C11YR c11yr = c11yrLJ;
                                c11yr.getClass();
                                final C19551511Uo c19551511Uo = new C19551511Uo(c11yr);
                                C11L7.LIZ.LIZLLL(new Runnable() { // from class: X.11Uq
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        SharedPreferences sharedPreferencesLIZIZ = C11L3.LIZIZ("sp_game_opt_download_task_queue");
                                        if (sharedPreferencesLIZIZ != null) {
                                            AtomicBoolean atomicBoolean = C11YR.LJ;
                                            if (sharedPreferencesLIZIZ.getInt("download_task_queue_opt_open", 0) == 1) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            atomicBoolean.set(z);
                                            String str = C11YR.LJFF;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("-------------real get Download Task Queue open-----------");
                                            sb.append(atomicBoolean.get());
                                            C11W1.LJ(str, "getDownloadTaskQueueOptOpenFromSP", StringBuilderCache.release(sb));
                                            final C19551511Uo c19551511Uo2 = (C19551511Uo) c19551511Uo;
                                            c19551511Uo2.getClass();
                                            if (!atomicBoolean.get()) {
                                                atomicBoolean.set(true);
                                                C19569611ad c19569611ad2 = C11L7.LIZ;
                                                c19569611ad2.LJ(new Runnable() { // from class: X.11Uu
                                                    public CallbackRunnable _d_p;

                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        int iOptInt;
                                                        C11YR c11yr2 = c19551511Uo2.LIZ;
                                                        c11yr2.getClass();
                                                        C19567811aL c19567811aL2 = C19565611Zz.LIZ;
                                                        C11PA c11pa2 = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
                                                        if (c11pa2 == null || (iOptInt = c11pa2.getTTDownloaderAdSettings().optInt("max_concurrency_thread_count", 0)) == 0) {
                                                            iOptInt = AdBaseConstants.LIZ;
                                                        }
                                                        ArrayList arrayList = new ArrayList();
                                                        ArrayList arrayList2 = new ArrayList();
                                                        ArrayList arrayList3 = new ArrayList();
                                                        for (C11XA c11xa : C11MF.LIZ.LJ.values()) {
                                                            if (c11xa != null && C11YS.LJIILJJIL(c11xa.LIZ) && c11xa.LIZ.LJJIZ > 0) {
                                                                DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xa.LJFF);
                                                                if (DownloadStatus.isDownloading(downloadInfo.getStatus())) {
                                                                    arrayList.add(c11xa);
                                                                } else if (-2 != downloadInfo.getStatus() && -5 != downloadInfo.getStatus()) {
                                                                    if (DownloadStatus.isFailedStatus(downloadInfo.getStatus()) || (DownloadUtils.isDownloadSuccessAndFileNotExist(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName()) && !C11ZL.LJJII(c11xa))) {
                                                                        int iIncrementAndGet = C11YR.LIZLLL.incrementAndGet();
                                                                        String str2 = C11YR.LJFF;
                                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                                        sb2.append("add failed task and failedTaskSize: ");
                                                                        sb2.append(iIncrementAndGet);
                                                                        C11W1.LJ(str2, "doTaskQueueInit", StringBuilderCache.release(sb2));
                                                                        arrayList3.add(c11xa);
                                                                    }
                                                                } else {
                                                                    int iIncrementAndGet2 = C11YR.LIZJ.incrementAndGet();
                                                                    String str3 = C11YR.LJFF;
                                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                                    sb3.append("add manual pause task and manualTaskSize: ");
                                                                    sb3.append(iIncrementAndGet2);
                                                                    C11W1.LJ(str3, "doTaskQueueInit", StringBuilderCache.release(sb3));
                                                                    arrayList2.add(c11xa);
                                                                }
                                                            }
                                                        }
                                                        Collections.sort(arrayList, new AComparatorS104S0101000_39(c11yr2, 1, 0));
                                                        Collections.sort(arrayList3, new AComparatorS104S0101000_39(c11yr2, 1, 0));
                                                        Collections.sort(arrayList2, new AComparatorS104S0101000_39(c11yr2, 4, 0));
                                                        Iterator it = arrayList.iterator();
                                                        while (it.hasNext()) {
                                                            C11XA c11xa2 = (C11XA) it.next();
                                                            if (c11xa2 != null) {
                                                                CopyOnWriteArrayList<C11XA> copyOnWriteArrayList = C11YR.LIZ;
                                                                if (copyOnWriteArrayList.size() < iOptInt) {
                                                                    copyOnWriteArrayList.add(c11xa2);
                                                                } else {
                                                                    C11YR.LIZIZ.addFirst(c11xa2);
                                                                    String str4 = C11YR.LJFF;
                                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                                    sb4.append("in init stage and do call back package is:");
                                                                    sb4.append(c11xa2.LIZ.LJFF);
                                                                    C11W1.LJ(str4, "doTaskQueueInit", StringBuilderCache.release(sb4));
                                                                    JSONObject jSONObjectLIZLLL = C11YR.LIZLLL(c11xa2);
                                                                    InterfaceC19552211Uv interfaceC19552211Uv = C11XO.LJIILIIL;
                                                                    C11U1 c11u1 = C19530411Ml.LIZ;
                                                                    JSONObject jSONObject2 = c11xa2.LIZ.LJJJJJL;
                                                                    c11u1.getClass();
                                                                    interfaceC19552211Uv.handleDownloadTask(C11U1.LJI(jSONObject2, 11), jSONObjectLIZLLL);
                                                                }
                                                            }
                                                        }
                                                        Iterator it2 = arrayList3.iterator();
                                                        while (it2.hasNext()) {
                                                            Object next = it2.next();
                                                            if (next != null) {
                                                                C11YR.LIZIZ.addLast(next);
                                                            }
                                                        }
                                                        String str5 = C11YR.LJFF;
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("recover from close to open downloading list is: ");
                                                        sb5.append(C11YR.LIZIZ());
                                                        C11W1.LJ(str5, "doTaskQueueInit", StringBuilderCache.release(sb5));
                                                        Iterator it3 = arrayList2.iterator();
                                                        while (it3.hasNext()) {
                                                            Object next2 = it3.next();
                                                            if (next2 != null) {
                                                                C11YR.LIZIZ.addLast(next2);
                                                            }
                                                        }
                                                        String str6 = C11YR.LJFF;
                                                        StringBuilder sb6 = StringBuilderCache.get();
                                                        sb6.append("recover from close to open waiting list is: ");
                                                        sb6.append(C11YR.LIZJ());
                                                        C11W1.LJ(str6, "doTaskQueueInit", StringBuilderCache.release(sb6));
                                                        C11YR.LJIIL();
                                                    }
                                                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                                c19551511Uo2.LIZ.getClass();
                                                c19569611ad2.LIZLLL(new Runnable() { // from class: X.11Ur
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        SharedPreferences sharedPreferencesLIZIZ2 = C11L3.LIZIZ("sp_game_opt_download_task_queue");
                                                        if (sharedPreferencesLIZIZ2 != null) {
                                                            SharedPreferences.Editor editorEdit = sharedPreferencesLIZIZ2.edit();
                                                            editorEdit.putInt("download_task_queue_opt_open", C11YR.LJ.get() ? 1 : 0);
                                                            editorEdit.apply();
                                                        }
                                                    }
                                                }, false);
                                                return;
                                            }
                                            if (!atomicBoolean.get()) {
                                                return;
                                            }
                                            C11L7.LIZ.LJ(new Runnable() { // from class: X.11Us
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    SharedPreferences sharedPreferencesLIZIZ2 = C11L3.LIZIZ("sp_game_opt_download_task_queue");
                                                    if (sharedPreferencesLIZIZ2 != null) {
                                                        try {
                                                            JSONArray jSONArray = new JSONArray(sharedPreferencesLIZIZ2.getString("downloading_task_list", ""));
                                                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                                                String string = JSONArrayProtectorUtils.getString(jSONArray, i2);
                                                                if (!TextUtils.isEmpty(string)) {
                                                                    C11YR.LIZ.add(C11MF.LIZ.LJFF(Long.parseLong(string)));
                                                                }
                                                            }
                                                            String str2 = C11YR.LJFF;
                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                            sb2.append("downloading queue is: ");
                                                            c19551511Uo2.LIZ.getClass();
                                                            sb2.append(C11YR.LIZIZ());
                                                            C11W1.LJ(str2, "realInitDownloadTaskQueue", StringBuilderCache.release(sb2));
                                                            JSONArray jSONArray2 = new JSONArray(sharedPreferencesLIZIZ2.getString("waiting_task_list", ""));
                                                            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                                                                String string2 = JSONArrayProtectorUtils.getString(jSONArray2, i3);
                                                                if (!TextUtils.isEmpty(string2)) {
                                                                    C11YR.LIZIZ.add(C11MF.LIZ.LJFF(Long.parseLong(string2)));
                                                                }
                                                            }
                                                            String str3 = C11YR.LJFF;
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append("waiting queue is: ");
                                                            c19551511Uo2.LIZ.getClass();
                                                            sb3.append(C11YR.LIZJ());
                                                            C11W1.LJ(str3, "realInitDownloadTaskQueue", StringBuilderCache.release(sb3));
                                                        } catch (Exception e) {
                                                            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager$5$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                        }
                                                    }
                                                }
                                            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                        }
                                    }
                                }, false);
                                return;
                            }
                            i--;
                            if (i == 0) {
                                return;
                            } else {
                                SystemClock.sleep(5000L);
                            }
                        } while (i > 0);
                    }
                }, 5000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.do.DownloadComponentManager", "submitCustomScheduledTask", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            C11X9.LJIILIIL();
            return;
        }
        throw new IllegalArgumentException("Context is null");
    }
}
