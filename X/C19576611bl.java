package X;

import Y.ARunnableS375S0100000_39;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.BaseDownloadMonitorListener;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.exception.Safe;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.service.IAppDownloadService;
import com.ss.android.ugc.appdownload.impl.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler;
import com.ss.android.ugc.aweme.ad.download.depend.DownloadConfigDepend;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19576611bl implements IAdNativeDownloadHandler {
    public Context LIZ;
    public C19567911aM LIZIZ;
    public C19570211aj LIZJ;
    public DownloadConfigDepend LIZLLL;
    public C19571611ax LJ;
    public InterfaceC19568211aP LJFF;
    public boolean LJI;

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final IAppDownloadEventHandler getAppDownloadEventHandler() {
        IAppDownloadEventHandler appDownloadEventHandler = AppDownloader.getInstance().getAppDownloadEventHandler();
        Intrinsics.checkNotNullExpressionValue(appDownloadEventHandler, "getAppDownloadEventHandler(...)");
        return appDownloadEventHandler;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final InterfaceC19773912Ic getDownloadDepend() {
        C19571611ax c19571611ax = this.LJ;
        if (c19571611ax == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownloadDepend");
            return null;
        }
        return c19571611ax;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final AdWebViewDownloadManager getWebViewDownloadManager() {
        AdWebViewDownloadManager adWebViewDownloadManager = ((C19550111Ua) getITTDownloader()).getAdWebViewDownloadManager();
        Intrinsics.checkNotNullExpressionValue(adWebViewDownloadManager, "getAdWebViewDownloadManager(...)");
        return adWebViewDownloadManager;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final TTDownloader getTTDownloader() {
        LIZ();
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        TTDownloader tTDownloaderInst = TTDownloader.inst(context);
        Intrinsics.checkNotNullExpressionValue(tTDownloaderInst, "inst(...)");
        return tTDownloaderInst;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final ITTDownloader getITTDownloader() {
        LIZ();
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        if (C19550111Ua.LIZIZ == null) {
            synchronized (TTDownloader.class) {
                if (C19550111Ua.LIZIZ == null) {
                    Safe.noCatch(new ARunnableS375S0100000_39(context, 1));
                }
            }
        }
        C19550111Ua c19550111Ua = C19550111Ua.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(c19550111Ua, "inst(...)");
        return c19550111Ua;
    }

    public final void LIZ() {
        if (this.LIZ == null) {
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            init(application);
        }
        if (C19575011bV.LJFF == null) {
            synchronized (C19575011bV.class) {
                if (C19575011bV.LJFF == null) {
                    C19575011bV.LJFF = new C19575011bV();
                }
            }
        }
        C19575011bV c19575011bV = C19575011bV.LJFF;
        Context context = this.LIZ;
        C19567911aM c19567911aM = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        DownloadConfigDepend downloadConfigDepend = this.LIZLLL;
        if (downloadConfigDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInitProvider");
            downloadConfigDepend = null;
        }
        C19570211aj c19570211aj = this.LIZJ;
        if (c19570211aj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mController");
            c19570211aj = null;
        }
        C19567911aM c19567911aM2 = this.LIZIZ;
        if (c19567911aM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEventSender");
        } else {
            c19567911aM = c19567911aM2;
        }
        c19575011bV.LIZLLL(context, downloadConfigDepend, c19570211aj, c19567911aM);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final void cancel(int i) {
        LIZIZ(i, 3);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final void pause(int i) {
        LIZIZ(i, 1);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final void restart(int i) {
        LIZIZ(i, 4);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final void resume(int i) {
        LIZIZ(i, 2);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final void setAppDownloadEventHandler(IAppDownloadEventHandler iAppDownloadEventHandler) {
        AppDownloader.getInstance().setAppDownloadEventHandler(iAppDownloadEventHandler);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final AbsDownloadTask getDownloadTask(int i) {
        return AppDownloadServiceDelegate.LJIIL().getDownloadTask(i);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final AbstractC19577611bv getPageLifeMonitor(int i) {
        getDownloadTask(i);
        return new AbstractC19577611bv() { // from class: X.11bo
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final AbstractC19577011bp getViewLifeMonitor(int i) {
        getDownloadTask(i);
        return new AbstractC19577011bp() { // from class: X.11bn
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final void startInstall(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        AppDownloader.startInstall(context, i);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final int getDownloadId(String str) {
        AppDownloader appDownloader = AppDownloader.getInstance();
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        return appDownloader.getDownloadId(context, str);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final DownloadInfo getDownloadInfo(String str) {
        AppDownloader appDownloader = AppDownloader.getInstance();
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        return appDownloader.getAppDownloadInfo(context, str);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final void cancelAll(List<Integer> list) {
        if (list != null && !CollectionUtils.isEmpty(list)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                LIZIZ(it.next().intValue(), 3);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final void pauseAll(List<Integer> list) {
        if (list != null && !CollectionUtils.isEmpty(list)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                LIZIZ(it.next().intValue(), 1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final AbstractC19578111c0 with(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        IAppDownloadService iAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        AbstractC19578111c0 abstractC19578111c0LJFF = iAppDownloadServiceLJIIL.LJFF(context, url);
        Intrinsics.checkNotNullExpressionValue(abstractC19578111c0LJFF, "createAppDownloadTask(...)");
        return abstractC19578111c0LJFF;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final DownloadInfo getDownloadInfo(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        return Downloader.getInstance(context).getDownloadInfo(i);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.11aj] */
    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LJI) {
            return;
        }
        this.LIZ = context;
        this.LIZLLL = new DownloadConfigDepend();
        this.LIZJ = new InterfaceC19575811bd() { // from class: X.11aj
            @Override // X.InterfaceC19575811bd
            public final void LIZJ() {
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.11Y7] */
            @Override // X.InterfaceC19575811bd
            public final C11Y7 LIZLLL() {
                return new BaseDownloadMonitorListener() { // from class: X.11Y7
                    @Override // com.ss.android.downloadlib.BaseDownloadMonitorListener, com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener
                    public final void onAppDownloadMonitorSend(DownloadInfo downloadInfo, BaseException baseException, int i) throws JSONException {
                        long jOptLong;
                        NativeDownloadModel nativeModelByInfo;
                        if (downloadInfo == null) {
                            return;
                        }
                        super.onAppDownloadMonitorSend(downloadInfo, baseException, i);
                        if (i == -1 || i == -3) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                String extra = downloadInfo.getExtra();
                                String strOptString = "";
                                long j = 0;
                                if (!TextUtils.isEmpty(extra)) {
                                    JSONObject jSONObject2 = new JSONObject(extra);
                                    long jOptLong2 = jSONObject2.optLong(MiPushMessage.KEY_EXTRA);
                                    strOptString = jSONObject2.optString("log_extra");
                                    if (TextUtils.isEmpty(strOptString) && (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) != null && !TextUtils.isEmpty(nativeModelByInfo.getLogExtra())) {
                                        strOptString = nativeModelByInfo.getLogExtra();
                                    }
                                    if (jOptLong2 > 0 && !TextUtils.isEmpty(strOptString)) {
                                        jOptLong = jSONObject2.optLong("ext_value");
                                        j = jOptLong2;
                                    } else {
                                        return;
                                    }
                                } else {
                                    jOptLong = 0;
                                }
                                jSONObject.put("app_name", downloadInfo.getTitle());
                                jSONObject.put("status_value", i);
                                jSONObject.put("download_url", downloadInfo.getUrl());
                                jSONObject.put("ad_id", j);
                                jSONObject.put("ext_value", jOptLong);
                                jSONObject.put("log_extra", strOptString);
                                jSONObject.put("download_id", downloadInfo.getId());
                                jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
                                jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
                                jSONObject.put("chunk_count", downloadInfo.getChunkCount());
                                jSONObject.put("network_quality", downloadInfo.getNetworkQuality());
                                jSONObject.put("download_time", downloadInfo.getDownloadTime());
                                if (i == -1) {
                                    if (baseException != null && !TextUtils.isEmpty(baseException.getMessage())) {
                                        jSONObject.put("error_code", baseException.getErrorCode());
                                        jSONObject.put("message", baseException.getMessage());
                                        jSONObject.put("retry_count", downloadInfo.getRetryCount());
                                        String backUpUrl = downloadInfo.getBackUpUrl();
                                        if (TextUtils.isEmpty(backUpUrl) && downloadInfo.isBackUpUrlUsed()) {
                                            backUpUrl = "all backUrl used";
                                        }
                                        jSONObject.put("cur_backup_url", backUpUrl);
                                        jSONObject.put("temp_path", downloadInfo.getTempFilePath());
                                    }
                                    TerminalMonitor.monitorStatusRate("aweme_ad_apk_download_error_rate", 1, jSONObject);
                                    TerminalMonitor.monitorStatusRate("aweme_ad_apk_download_error", 1, jSONObject);
                                    TerminalMonitor.monitorStatusRate("apk_download_error_rate", 0, jSONObject);
                                    return;
                                }
                                TerminalMonitor.monitorStatusRate("aweme_ad_apk_download_error_rate", 0, jSONObject);
                                TerminalMonitor.monitorStatusRate("apk_download_error_rate", 1, jSONObject);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.con1.app38", "oappdowmosen", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                };
            }

            @Override // X.InterfaceC19575811bd
            public final Boolean isAppInBackground() {
                return Boolean.valueOf(AppMonitor.INSTANCE.isAppBackground());
            }

            @Override // X.InterfaceC19575811bd
            public final String LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AppContextManager.INSTANCE.getApplicationContext().getPackageName());
                sb.append(".fileprovider");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC19575811bd
            public final AppInfo getAppInfo() {
                AppInfo.Builder builder = new AppInfo.Builder();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                builder.appId(String.valueOf(appContextManager.getAppId()));
                builder.appName(appContextManager.getAppName());
                builder.channel(appContextManager.getChannel());
                builder.appVersion(appContextManager.getBussinessVersionName());
                builder.versionCode(String.valueOf(appContextManager.getBussinessVersionCode()));
                AppInfo appInfoBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(appInfoBuild, "build(...)");
                return appInfoBuild;
            }

            @Override // X.InterfaceC19575811bd
            public final Boolean LIZIZ(Context context2, String str) {
                final boolean[] zArr = new boolean[1];
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, str);
                smartRouteBuildRoute.addFlags(536870912);
                smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.11al
                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        zArr[0] = true;
                    }

                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onFail(String url, String errorMsg) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        zArr[0] = false;
                    }
                });
                smartRouteBuildRoute.open();
                return Boolean.valueOf(zArr[0]);
            }
        };
        C19567911aM c19567911aM = new C19567911aM();
        this.LIZIZ = c19567911aM;
        C19571611ax c19571611ax = new C19571611ax();
        this.LJ = c19571611ax;
        c19571611ax.LIZ = this.LJFF;
        c19567911aM.LIZ = this.LJFF;
        DownloadConfigDepend downloadConfigDepend = this.LIZLLL;
        if (downloadConfigDepend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInitProvider");
            downloadConfigDepend = null;
        }
        downloadConfigDepend.setAdDownloadDepend(this.LJFF);
        this.LJI = true;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final AbstractC19578111c0 with(String url, Object obj) {
        Intrinsics.checkNotNullParameter(url, "url");
        IAppDownloadService iAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        AbstractC19578111c0 abstractC19578111c0LIZLLL = iAppDownloadServiceLJIIL.LIZLLL(context, obj, url);
        Intrinsics.checkNotNullExpressionValue(abstractC19578111c0LIZLLL, "createAppDownloadTask(...)");
        return abstractC19578111c0LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final int getDownloadId(String str, String str2) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        return Downloader.getInstance(context).getDownloadId(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final DownloadInfo getDownloadInfo(String str, String str2) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            context = null;
        }
        return Downloader.getInstance(context).getDownloadInfo(str, str2);
    }

    public final void LIZIZ(int i, int i2) {
        AbsDownloadTask downloadTask = getDownloadTask(i);
        if (downloadTask == null) {
            return;
        }
        DownloadScene downloadScene = downloadTask.LJJIIJZLJL;
        Intrinsics.checkNotNullExpressionValue(downloadScene, "getScene(...)");
        if (downloadScene == DownloadScene.APK) {
            Context context = null;
            if (i2 == 1) {
                Context context2 = this.LIZ;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                } else {
                    context = context2;
                }
                Downloader.getInstance(context).pause(i);
                return;
            }
            if (i2 == 2) {
                Context context3 = this.LIZ;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                } else {
                    context = context3;
                }
                Downloader.getInstance(context).resume(i);
                return;
            }
            if (i2 == 3) {
                Context context4 = this.LIZ;
                if (context4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                } else {
                    context = context4;
                }
                Downloader.getInstance(context).cancel(i, true);
                return;
            }
            if (i2 != 4) {
                return;
            }
            Context context5 = this.LIZ;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            } else {
                context = context5;
            }
            Downloader.getInstance(context).restart(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler
    public final AdDownloadModel createDownloadModel(Context context, AwemeRawAd awemeRawAd, boolean z, String str) {
        return C19571511aw.LIZ.LIZ(awemeRawAd, z, str);
    }
}
