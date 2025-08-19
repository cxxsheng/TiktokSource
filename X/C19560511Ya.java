package X;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.applink.MarketOnlineStatusChecker;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.android.gamecp.download.utils.Chain;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.depend.AbsDownloadExtListener;
import com.ss.android.socialbase.downloader.downloader.DownloadProcessDispatcher;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19560511Ya implements InterfaceC19549911Ty, InterfaceC470260IPl {
    public static final String LJIIZILJ = C19560511Ya.class.getSimpleName();
    public final HandlerC470250IPk LIZ;
    public final C11YZ LIZIZ;
    public final C19554411Vr LIZJ;
    public WeakReference<Context> LIZLLL;
    public final Map<Integer, Object> LJ;
    public C11PW LJFF;
    public DownloadInfo LJI;
    public AsyncTaskC19560611Yb LJII;
    public final C19562511Yu LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public String LJIIJJI;
    public long LJIIL;
    public C11UM LJIILIIL;
    public C11Z4 LJIILJJIL;
    public C11Z1 LJIILL;
    public boolean LJIILLIIL;

    @Override // X.InterfaceC19549911Ty
    public final String getDownloadTaskKey() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC19549911Ty
    public final long getLastWorkTime() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC19549911Ty
    public final boolean isBind() {
        return this.LJIIIZ;
    }

    public final C11Z4 LJFF() {
        C11Z4 c11z4 = this.LJIILJJIL;
        if (c11z4 == null) {
            C11XF c11xf = new C11PC().LIZ;
            c11xf.LJIIZILJ = true;
            return c11xf;
        }
        return c11z4;
    }

    public final C11PW LJI() {
        if (this.LJFF == null) {
            this.LJFF = new C11PW();
        }
        return this.LJFF;
    }

    @Override // X.InterfaceC19549911Ty
    public final long getDownloadAdId() {
        C11UM c11um = this.LJIILIIL;
        if (c11um == null) {
            return -1L;
        }
        return c11um.getId();
    }

    @Override // X.InterfaceC19549911Ty
    public final boolean isDownloadStarted() {
        DownloadInfo downloadInfo = this.LJI;
        if (downloadInfo != null && downloadInfo.getStatus() != 0) {
            return true;
        }
        return false;
    }

    public final Context LIZLLL() {
        WeakReference<Context> weakReference = this.LIZLLL;
        if (weakReference != null && weakReference.get() != null) {
            return this.LIZLLL.get();
        }
        return C11XO.LIZ();
    }

    public final C11Z1 LJ() {
        if (this.LJIILL == null) {
            C11XE c11xe = new C11PB().LIZ;
            c11xe.LJIIZILJ = true;
            this.LJIILL = c11xe;
        }
        return this.LJIILL;
    }

    @Override // X.InterfaceC19549911Ty
    public final void resetHandlerInfo() {
        C11UL c11ul = C11MF.LIZ;
        long j = this.LJIIL;
        c11ul.LIZIZ.remove(Long.valueOf(j));
        c11ul.LIZJ.remove(Long.valueOf(j));
        c11ul.LIZLLL.remove(Long.valueOf(j));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.11Yu] */
    public C19560511Ya() {
        HandlerC470250IPk handlerC470250IPk = new HandlerC470250IPk(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC470250IPk, "CommonDownloadHandler_<init>_mDownloadInfoChangeHandler");
        final HandlerC470250IPk handlerC470250IPk2 = handlerC470250IPk;
        this.LIZ = handlerC470250IPk2;
        this.LJ = new ConcurrentHashMap();
        this.LJIIIIZZ = new AbsDownloadExtListener(handlerC470250IPk2) { // from class: X.11Yu
            public final HandlerC470250IPk a;

            {
                this.a = handlerC470250IPk2;
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                sendUiChangeMessage(downloadInfo, -4);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                sendUiChangeMessage(downloadInfo, -2);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
                sendUiChangeMessage(downloadInfo, 1);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                sendUiChangeMessage(downloadInfo, 4);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                sendUiChangeMessage(downloadInfo, 2);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                sendUiChangeMessage(downloadInfo, -3);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadExtListener, com.ss.android.socialbase.downloader.depend.IDownloadExtListener
            public final void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) {
                sendUiChangeMessage(downloadInfo, 11);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                sendUiChangeMessage(downloadInfo, -1);
            }

            public final void sendUiChangeMessage(DownloadInfo downloadInfo, int i) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 3;
                messageObtain.obj = downloadInfo;
                messageObtain.arg1 = i;
                this.a.sendMessage(messageObtain);
            }
        };
        this.LJIIL = -1L;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LIZIZ = new C11YZ();
        this.LIZJ = new C19554411Vr(handlerC470250IPk2);
    }

    public final boolean LJIIJ() {
        DownloadInfo downloadInfo = this.LJI;
        if (downloadInfo == null) {
            return true;
        }
        if ((downloadInfo.getStatus() == -3 && this.LJI.getCurBytes() <= 0) || this.LJI.getStatus() == 0 || this.LJI.getStatus() == -4) {
            return true;
        }
        try {
            if (DownloadUtils.isDownloadSuccessAndFileNotExist(this.LJI.getStatus(), this.LJI.getSavePath(), this.LJI.getName())) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com108", "neebegdow", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final void LJIIL() throws JSONException {
        C11W1.LJ(LJIIZILJ, "openLandingPage", "进入跳转落地页的逻辑");
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        InterfaceC19562711Yw interfaceC19562711Yw = (InterfaceC19562711Yw) C19565611Zz.LIZIZ(InterfaceC19562711Yw.class);
        if (interfaceC19562711Yw != null) {
            interfaceC19562711Yw.LIZIZ(LIZLLL(), this.LJIILIIL, LJ(), LJFF());
        }
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(this.LJIIL);
        if (c11xaLJFF != null && TextUtils.isEmpty(c11xaLJFF.LIZJ())) {
            C11YS.LJIILLIIL();
        }
        AdEventHandler adEventHandler = C19531211Mt.LIZ;
        long j = this.LJIIL;
        adEventHandler.getClass();
        AdEventHandler.LJIILIIL(j);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.11Yb] */
    public final void LJIIJJI() {
        this.LJIIIZ = true;
        C11UL c11ul = C11MF.LIZ;
        long j = this.LJIIL;
        C11Z4 c11z4LJFF = LJFF();
        if (c11z4LJFF != null) {
            c11ul.LIZJ.put(Long.valueOf(j), c11z4LJFF);
        } else {
            c11ul.getClass();
        }
        long j2 = this.LJIIL;
        C11Z1 c11z1LJ = LJ();
        if (c11z1LJ != null) {
            c11ul.LIZLLL.put(Long.valueOf(j2), c11z1LJ);
        }
        this.LIZIZ.LJIIJ(this.LJIIL);
        AsyncTaskC19560611Yb asyncTaskC19560611Yb = this.LJII;
        if (asyncTaskC19560611Yb != null && asyncTaskC19560611Yb.getStatus() != AsyncTask.Status.FINISHED) {
            cancel(true);
        }
        this.LJII = new PthreadAsyncTask<String, Void, C11Z0>() { // from class: X.11Yb
            @Override // android.os.AsyncTask
            public final Object doInBackground(Object[] objArr) {
                String str;
                DownloadInfo appDownloadInfo;
                String[] strArr = (String[]) objArr;
                String str2 = null;
                if (strArr == null || (strArr.length >= 1 && TextUtils.isEmpty(strArr[0]))) {
                    return null;
                }
                if (strArr.length >= 3 && !TextUtils.isEmpty(strArr[2])) {
                    str = strArr[2];
                } else {
                    str = "";
                }
                String str3 = strArr[0];
                if (!TextUtils.isEmpty(this.h.LJIILIIL.getFilePath())) {
                    if (this.h.LJIILIIL != null && !TextUtils.isEmpty(str)) {
                        appDownloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(Downloader.getInstance(C11XO.LIZ()).getDownloadId(str, this.h.LJIILIIL.getFilePath()));
                    } else {
                        appDownloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(str3, this.h.LJIILIIL.getFilePath());
                    }
                } else {
                    appDownloadInfo = null;
                }
                C11XA c11xaLJFF = C11MF.LIZ.LJFF(this.h.LJIILIIL.getId());
                if (c11xaLJFF != null) {
                    str2 = c11xaLJFF.LIZ.LJIJJLI;
                }
                if (appDownloadInfo == null) {
                    String strLJFF = C19530411Ml.LIZ.LJFF(str3);
                    if (!TextUtils.isEmpty(strLJFF)) {
                        if (!TextUtils.isEmpty(str2)) {
                            appDownloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(str3, str2);
                        } else {
                            appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(C11XO.LIZ(), str3);
                        }
                        if (appDownloadInfo == null) {
                            if (!TextUtils.isEmpty(str2)) {
                                appDownloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(strLJFF, str2);
                            } else {
                                appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(C11XO.LIZ(), strLJFF);
                            }
                        }
                    } else if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            appDownloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(str, str2);
                        } else {
                            appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(C11XO.LIZ(), str);
                        }
                    } else {
                        appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(C11XO.LIZ(), str3);
                    }
                }
                if (c11xaLJFF != null && !c11xaLJFF.LJJJI && appDownloadInfo != null && appDownloadInfo.getStatus() == -2) {
                    String str4 = C19560511Ya.LJIIZILJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("---开始检测非主观暂停行为，包名为：");
                    sb.append(this.h.LJIILIIL.getPackageName());
                    sb.append(" ，当前时间为：");
                    sb.append(System.currentTimeMillis());
                    C11W1.LJ(str4, "doInBackground", StringBuilderCache.release(sb));
                    C11V2.LIZ.LIZ(this.h.LJIILIIL, appDownloadInfo, false);
                }
                return new C11Z0(appDownloadInfo, C11ZL.LJIILLIIL(this.h.LJIILIIL.getVersionCode(), this.h.LJIILIIL.getPackageName(), this.h.LJIILIIL.getVersionName()));
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x0087 A[Catch: Exception -> 0x018a, TryCatch #0 {Exception -> 0x018a, blocks: (B:8:0x0014, B:10:0x001a, B:13:0x0020, B:21:0x0030, B:22:0x0031, B:26:0x0050, B:32:0x005a, B:55:0x011b, B:57:0x0129, B:59:0x013e, B:61:0x0145, B:62:0x0149, B:63:0x0163, B:64:0x016d, B:36:0x0064, B:38:0x0072, B:39:0x0081, B:41:0x0087, B:43:0x00b5, B:44:0x00eb, B:45:0x00fb, B:47:0x0101, B:49:0x0109, B:53:0x0112, B:54:0x0116, B:14:0x0021, B:16:0x0025, B:17:0x002c), top: B:69:0x0014, inners: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00b5 A[Catch: Exception -> 0x018a, TryCatch #0 {Exception -> 0x018a, blocks: (B:8:0x0014, B:10:0x001a, B:13:0x0020, B:21:0x0030, B:22:0x0031, B:26:0x0050, B:32:0x005a, B:55:0x011b, B:57:0x0129, B:59:0x013e, B:61:0x0145, B:62:0x0149, B:63:0x0163, B:64:0x016d, B:36:0x0064, B:38:0x0072, B:39:0x0081, B:41:0x0087, B:43:0x00b5, B:44:0x00eb, B:45:0x00fb, B:47:0x0101, B:49:0x0109, B:53:0x0112, B:54:0x0116, B:14:0x0021, B:16:0x0025, B:17:0x002c), top: B:69:0x0014, inners: #1 }] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00eb A[Catch: Exception -> 0x018a, TryCatch #0 {Exception -> 0x018a, blocks: (B:8:0x0014, B:10:0x001a, B:13:0x0020, B:21:0x0030, B:22:0x0031, B:26:0x0050, B:32:0x005a, B:55:0x011b, B:57:0x0129, B:59:0x013e, B:61:0x0145, B:62:0x0149, B:63:0x0163, B:64:0x016d, B:36:0x0064, B:38:0x0072, B:39:0x0081, B:41:0x0087, B:43:0x00b5, B:44:0x00eb, B:45:0x00fb, B:47:0x0101, B:49:0x0109, B:53:0x0112, B:54:0x0116, B:14:0x0021, B:16:0x0025, B:17:0x002c), top: B:69:0x0014, inners: #1 }] */
            @Override // android.os.AsyncTask
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPostExecute(java.lang.Object r8) {
                /*
                    Method dump skipped, instructions count: 410
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AsyncTaskC19560611Yb.onPostExecute(java.lang.Object):void");
            }
        };
        if (!TextUtils.isEmpty(this.LJIIJJI)) {
            try {
                AsyncTaskHook.executeOnExecutor(this.LJII, AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR), this.LJIILIIL.getDownloadUrl(), this.LJIILIIL.getPackageName(), this.LJIIJJI);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.do.ut.AsyncTaskUtils$HoneyCombImpl", "executeAsyncTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                AsyncTaskHook.executeOnExecutor(this.LJII, AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR), this.LJIILIIL.getDownloadUrl(), this.LJIILIIL.getPackageName());
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.g.do.ut.AsyncTaskUtils$HoneyCombImpl", "executeAsyncTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("enable_empty_listener", 1) == 1 && ((ConcurrentHashMap) this.LJ).get(Integer.MIN_VALUE) == null) {
            LIZIZ(Integer.MIN_VALUE, new InterfaceC19539611Pz() { // from class: X.11U0
                @Override // X.InterfaceC19536711Ow
                public final void LIZ(C11UM c11um) {
                }

                @Override // X.InterfaceC19536711Ow
                public final void LIZIZ(C11PW c11pw) {
                }

                @Override // X.InterfaceC19536711Ow
                public final void LIZJ(C11PW c11pw) {
                }

                @Override // X.InterfaceC19539611Pz
                public final void LIZLLL(C11PW c11pw, int i) {
                }

                @Override // X.InterfaceC19536711Ow
                public final void LJ(C11PW c11pw, int i) {
                }

                @Override // X.InterfaceC19536711Ow
                public final void LJFF(boolean z) {
                }

                @Override // X.InterfaceC19536711Ow
                public final void LJI(C11PW c11pw, int i) {
                }

                @Override // X.InterfaceC19539611Pz
                public final void LJII(C11PW c11pw, int i) {
                }

                @Override // X.InterfaceC19536711Ow
                public final void LJIIIIZZ(C11PW c11pw) {
                }

                @Override // X.InterfaceC19539611Pz
                public final void LJIIIZ(C11PW c11pw) {
                }
            });
        }
    }

    public final C19560511Ya LJIILLIIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LJIIJJI = str;
        }
        return this;
    }

    @Override // X.InterfaceC19549911Ty
    public final C19560511Ya setContext(Context context) {
        if (context != null) {
            this.LIZLLL = new WeakReference<>(context);
        }
        C11XO.LIZLLL(context);
        return this;
    }

    public final void LIZJ(final boolean z) {
        C19554411Vr c19554411Vr = this.LIZJ;
        C11UM c11um = this.LJIILIIL;
        C11Z4 c11z4LJFF = LJFF();
        C11Z1 c11z1LJ = LJ();
        c19554411Vr.LIZIZ = c11um;
        c19554411Vr.LIZJ = c11z4LJFF;
        c19554411Vr.LIZLLL = c11z1LJ;
        this.LIZJ.LIZ(0, 0L, 0L, new InterfaceC19554711Vu() { // from class: X.11Yc
            @Override // X.InterfaceC19554711Vu
            public final void invoke() throws Throwable {
                if (this.LIZIZ.LIZJ.LJFF.get()) {
                    return;
                }
                if (C11X4.LJIIL(this.LIZIZ.LJIILIIL).optInt("start_download_to_sub_thread", 1) == 1) {
                    final C19560511Ya c19560511Ya = this.LIZIZ;
                    final boolean z2 = z;
                    c19560511Ya.getClass();
                    Iterator it = ((ArrayList) C11YZ.LIZJ(InterfaceC19536711Ow.class, c19560511Ya.LJ)).iterator();
                    while (it.hasNext()) {
                        InterfaceC19536711Ow interfaceC19536711Ow = (InterfaceC19536711Ow) it.next();
                        C11UM c11um2 = c19560511Ya.LJIILIIL;
                        c19560511Ya.LJ();
                        interfaceC19536711Ow.LIZ(c11um2);
                    }
                    Chain<?, P> chain = new Chain<>(2, new InterfaceC19583511cs<Object, Integer>() { // from class: X.11Yt
                        @Override // X.InterfaceC19583511cs
                        public final Integer run(Object obj) {
                            return Integer.valueOf(c19560511Ya.LIZIZ.LJIIJJI(C11XO.LIZ(), c19560511Ya.LJIIIIZZ));
                        }
                    });
                    Chain<R, ?> chain2 = new Chain<>(0, new InterfaceC19583511cs<Integer, Object>() { // from class: X.11Yd
                        @Override // X.InterfaceC19583511cs
                        public final Object run(Integer num) throws JSONException {
                            C11XA c11xaLJIIJ;
                            int iIntValue = num.intValue();
                            String str = C19560511Ya.LJIIZILJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("beginDownloadWithNewDownloader id:");
                            sb.append(iIntValue);
                            C11W1.LJ(str, "beginDownloadWithSubThread", StringBuilderCache.release(sb));
                            if (iIntValue != 0) {
                                if (z2) {
                                    C11UM c11um3 = c19560511Ya.LJIILIIL;
                                    if ((c11um3 instanceof C11UI) && !TextUtils.isEmpty(((C11UI) c11um3).LJJJJL)) {
                                        c11xaLJIIJ = C11MF.LIZ.LJIIIZ(((C11UI) c19560511Ya.LJIILIIL).LJJJJL);
                                    } else {
                                        c11xaLJIIJ = C11MF.LIZ.LJIIJ(c19560511Ya.LJIILIIL.getDownloadUrl());
                                    }
                                    if (c11xaLJIIJ != null) {
                                        if (C11YS.LIZLLL(c11xaLJIIJ)) {
                                            C11YR.LJ().getClass();
                                            C11YR.LJIIJJI(c11xaLJIIJ);
                                        }
                                        C11UI c11ui = c11xaLJIIJ.LIZ;
                                        if (c11ui.LJJIZ == 0) {
                                            c11ui.LJJIZ = System.currentTimeMillis();
                                        }
                                    }
                                    if (c19560511Ya.LJI != null) {
                                        AdEventHandler adEventHandler = C19531211Mt.LIZ;
                                        JSONObject jSONObject = new JSONObject();
                                        adEventHandler.getClass();
                                        AdEventHandler.LJIILLIIL(c11xaLJIIJ, "bdal_click_start_with_download_info", jSONObject);
                                    }
                                    c19560511Ya.LIZIZ.LJI();
                                }
                            } else {
                                DownloadInfo downloadInfoBuild = new DownloadInfo.Builder(c19560511Ya.LJIILIIL.getDownloadUrl()).build();
                                downloadInfoBuild.setStatus(-1);
                                C19560511Ya c19560511Ya2 = c19560511Ya;
                                c19560511Ya2.getClass();
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 3;
                                messageObtain.obj = downloadInfoBuild;
                                c19560511Ya2.LIZ.sendMessage(messageObtain);
                                AdEventHandler adEventHandler2 = C19531211Mt.LIZ;
                                long j = c19560511Ya.LJIIL;
                                BaseException baseException = new BaseException(2, "start download failed, id=0");
                                adEventHandler2.getClass();
                                AdEventHandler.LJFF(j, baseException);
                                C1303280juV.LIZ.getClass();
                                C19555011Vx.LJFF("beginDownloadWithNewDownloader");
                            }
                            boolean zIsDownloadStarted = c19560511Ya.isDownloadStarted();
                            C11XA c11xa = c19560511Ya.LIZIZ.LIZIZ;
                            if (!zIsDownloadStarted && c11xa.LIZJ.LIZIZ == 1) {
                                C11W1.LJ(str, "beginDownloadWithSubThread", "beginDownloadWithNewDownloader onItemClick id:" + iIntValue);
                                c19560511Ya.LJIIL();
                                return null;
                            }
                            return null;
                        }
                    });
                    chain.f = chain2;
                    chain2.e = chain;
                    chain2.LIZ();
                    return;
                }
                C19560511Ya c19560511Ya2 = this.LIZIZ;
                boolean z3 = z;
                c19560511Ya2.getClass();
                Iterator it2 = ((ArrayList) C11YZ.LIZJ(InterfaceC19536711Ow.class, c19560511Ya2.LJ)).iterator();
                while (it2.hasNext()) {
                    InterfaceC19536711Ow interfaceC19536711Ow2 = (InterfaceC19536711Ow) it2.next();
                    C11UM c11um3 = c19560511Ya2.LJIILIIL;
                    c19560511Ya2.LJ();
                    interfaceC19536711Ow2.LIZ(c11um3);
                }
                int iLJIIJJI = c19560511Ya2.LIZIZ.LJIIJJI(C11XO.LIZ(), c19560511Ya2.LJIIIIZZ);
                String str = C19560511Ya.LJIIZILJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("beginDownloadWithNewDownloader id:");
                sb.append(iLJIIJJI);
                C11W1.LJ(str, "beginDownloadWithNewDownloader", StringBuilderCache.release(sb));
                if (iLJIIJJI != 0) {
                    C11XA c11xaLJII = C11MF.LIZ.LJII(iLJIIJJI);
                    if (c11xaLJII != null && C11YS.LIZLLL(c11xaLJII)) {
                        C11YR.LJ().getClass();
                        C11YR.LJIIJJI(c11xaLJII);
                    }
                    if (z3) {
                        if (c11xaLJII != null) {
                            C11UI c11ui = c11xaLJII.LIZ;
                            if (c11ui.LJJIZ == 0) {
                                c11ui.LJJIZ = System.currentTimeMillis();
                            }
                        }
                        if (c19560511Ya2.LJI != null) {
                            AdEventHandler adEventHandler = C19531211Mt.LIZ;
                            JSONObject jSONObject = new JSONObject();
                            adEventHandler.getClass();
                            AdEventHandler.LJIILLIIL(c11xaLJII, "bdal_click_start_with_download_info", jSONObject);
                        }
                        c19560511Ya2.LIZIZ.LJI();
                    }
                } else {
                    DownloadInfo downloadInfoBuild = new DownloadInfo.Builder(c19560511Ya2.LJIILIIL.getDownloadUrl()).build();
                    downloadInfoBuild.setStatus(-1);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 3;
                    messageObtain.obj = downloadInfoBuild;
                    c19560511Ya2.LIZ.sendMessage(messageObtain);
                    AdEventHandler adEventHandler2 = C19531211Mt.LIZ;
                    long j = c19560511Ya2.LJIIL;
                    BaseException baseException = new BaseException(2, "start download failed, id=0");
                    adEventHandler2.getClass();
                    AdEventHandler.LJFF(j, baseException);
                    C1303280juV.LIZ.getClass();
                    C19555011Vx.LJFF("beginDownloadWithNewDownloader");
                }
                boolean zIsDownloadStarted = c19560511Ya2.isDownloadStarted();
                C11XA c11xa = c19560511Ya2.LIZIZ.LIZIZ;
                if (!zIsDownloadStarted && c11xa.LIZJ.LIZIZ == 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("beginDownloadWithNewDownloader onItemClick id:");
                    sb2.append(iLJIIJJI);
                    C11W1.LJ(str, "beginDownloadWithNewDownloader", StringBuilderCache.release(sb2));
                    c19560511Ya2.LJIIL();
                }
            }
        });
    }

    @Override // X.InterfaceC19549911Ty
    public final C19560511Ya setModelId(long j) {
        if (j != 0) {
            C11UM c11umLIZJ = C11MF.LIZ.LIZJ(j);
            if (c11umLIZJ != null) {
                this.LJIILIIL = c11umLIZJ;
                this.LJIIL = j;
                this.LIZIZ.LJIIJ(j);
            }
            return this;
        }
        C1303280juV.LIZ.getClass();
        C19555011Vx.LJ(false, false, "setModelId");
        return this;
    }

    public final C19560511Ya LJIILJJIL(C11Z1 c11z1) {
        if (c11z1 instanceof C11XE) {
            ((C11XE) c11z1).LJIIZILJ = false;
        }
        this.LJIILL = c11z1;
        if (C11X4.LJIIL(this.LJIILIIL).optInt("force_auto_open") == 1) {
            LJ().LIZ();
        }
        JSONObject extra = this.LJIILIIL.getExtra();
        if (extra != null && extra.optInt("subprocess") > 0) {
            LJ().LIZIZ();
        }
        String str = LJIIZILJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前的mDownloadController为:");
        sb.append(C11ZL.LJIIJ(this.LJIILL, null, null));
        C11W1.LJ(str, "setDownloadController", StringBuilderCache.release(sb));
        C11UL c11ul = C11MF.LIZ;
        long j = this.LJIIL;
        C11Z1 c11z1LJ = LJ();
        if (c11z1LJ != null) {
            c11ul.LIZLLL.put(Long.valueOf(j), c11z1LJ);
            return this;
        }
        c11ul.getClass();
        return this;
    }

    public final C19560511Ya LJIILL(C11Z4 c11z4) {
        boolean z = false;
        if (c11z4 instanceof C11XF) {
            ((C11XF) c11z4).LJIIZILJ = false;
        }
        this.LJIILJJIL = c11z4;
        if (LJFF().getDownloadScene() == 0) {
            z = true;
        }
        this.LJIILLIIL = z;
        String str = LJIIZILJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mDownloadEventConfig为:");
        sb.append(C11ZL.LJIIJ(null, this.LJIILJJIL, null));
        C11W1.LJ(str, "setDownloadEventConfig", StringBuilderCache.release(sb));
        C11UL c11ul = C11MF.LIZ;
        long j = this.LJIIL;
        C11Z4 c11z4LJFF = LJFF();
        if (c11z4LJFF != null) {
            c11ul.LIZJ.put(Long.valueOf(j), c11z4LJFF);
            return this;
        }
        c11ul.getClass();
        return this;
    }

    public final void LJIJ(boolean z) throws JSONException {
        String str = LJIIZILJ;
        C11W1.LJ(str, "performItemClickWithNewDownloader", "performItemClickWithNewDownloader");
        C11YZ c11yz = this.LIZIZ;
        DownloadInfo downloadInfo = this.LJI;
        if (!C11ZL.LJJIFFI(c11yz.LIZIZ.LIZ) && downloadInfo != null && downloadInfo.getStatus() == -3 && DownloadUtils.isFileExist(downloadInfo.getSavePath(), downloadInfo.getName())) {
            if (z && C11X4.LJIIL(this.LJIILIIL).optInt("fix_install_send_extra_click_event", 0) == 0) {
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                long j = this.LJIIL;
                adEventHandler.getClass();
                AdEventHandler.LIZLLL(j, 1);
            }
            C11W1.LJ(str, "performItemClickWithNewDownloader", "performItemClickWithNewDownloader ButtonClick");
            LJIILIIL(false, true);
            return;
        }
        if (z) {
            AdEventHandler adEventHandler2 = C19531211Mt.LIZ;
            long j2 = this.LJIIL;
            adEventHandler2.getClass();
            AdEventHandler.LIZLLL(j2, 1);
        }
        C11W1.LJ(str, "performItemClickWithNewDownloader", "performItemClickWithNewDownloader onItemClick");
        LJIIL();
    }

    @Override // X.InterfaceC19549911Ty
    public final boolean onUnbind(int i) throws JSONException {
        if (i == 0) {
            ((ConcurrentHashMap) this.LJ).clear();
        } else {
            ((ConcurrentHashMap) this.LJ).remove(Integer.valueOf(i));
        }
        if (((ConcurrentHashMap) this.LJ).isEmpty()) {
            this.LJIIIZ = false;
            this.LJIIJ = System.currentTimeMillis();
            if (this.LJI != null) {
                Downloader.getInstance(C11XO.LIZ()).removeTaskMainListener(this.LJI.getId());
            }
            AsyncTaskC19560611Yb asyncTaskC19560611Yb = this.LJII;
            if (asyncTaskC19560611Yb != null && asyncTaskC19560611Yb.getStatus() != AsyncTask.Status.FINISHED) {
                cancel(true);
            }
            C11YZ c11yz = this.LIZIZ;
            DownloadInfo downloadInfo = this.LJI;
            c11yz.LIZLLL = false;
            c11yz.LJII(downloadInfo);
            QmiHandler.removeCallbacksAndMessages2(this.LIZ, null);
            this.LJFF = null;
            this.LJI = null;
            return true;
        }
        if (((ConcurrentHashMap) this.LJ).size() == 1 && ((ConcurrentHashMap) this.LJ).containsKey(Integer.MIN_VALUE)) {
            this.LIZIZ.LJII(this.LJI);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0294  */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.11Ye] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final int r21) {
        /*
            Method dump skipped, instructions count: 813
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19560511Ya.LJII(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0204  */
    @Override // X.InterfaceC470260IPl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19560511Ya.handleMsg(android.os.Message):void");
    }

    public final void LIZIZ(int i, InterfaceC19536711Ow interfaceC19536711Ow) {
        if (interfaceC19536711Ow != null) {
            ((ConcurrentHashMap) this.LJ).put(Integer.valueOf(i), new SoftReference(interfaceC19536711Ow));
        }
    }

    @Override // X.InterfaceC19549911Ty
    public final void cancelDownload(boolean z, JSONObject jSONObject) throws JSONException {
        DownloadInfo downloadInfo = this.LJI;
        if (downloadInfo != null) {
            C11YS.LJIIJ(C11MF.LIZ.LJI(downloadInfo), this.LJI, z, jSONObject, this.LJIILIIL);
        }
    }

    public final void LJIIIIZZ(int i, int i2) throws JSONException {
        if (i2 != -3 && !DownloadProcessDispatcher.getInstance().canResume(i)) {
            LJIIIZ(false, false);
            return;
        }
        DownloadInfo downloadInfo = this.LJI;
        if (downloadInfo != null && DownloadFileUtils.isMediaUri(downloadInfo.getSavePath()) && !DownloadFileUtils.checkUriInsert(this.LJI.getSavePath())) {
            LJIIIZ(false, false);
        } else {
            AppDownloader.getInstance().handleStatusClick(C11XO.LIZ(), i, i2);
        }
    }

    public final void LJIIZILJ(boolean z, boolean z2) throws JSONException {
        C11W1.LJ(LJIIZILJ, "tryPerformButtonClick", "处理按钮区域点击事件");
        if (C11X4.LJIIL(this.LJIILIIL).optInt("notification_opt_2") == 1 && this.LJI != null) {
            DownloadNotificationManager.getInstance().cancelNotification(this.LJI.getId());
        }
        LJIILIIL(z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    @Override // X.InterfaceC19549911Ty
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19560511Ya LIZ(X.C11UM r9, int r10) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19560511Ya.LIZ(X.11UM, int):X.11Ya");
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.11Yz] */
    public final void LJIIIZ(boolean z, final boolean z2) throws JSONException {
        int iOptInt;
        String str;
        String str2 = LJIIZILJ;
        C11W1.LJ(str2, "innerStartDownload", "处理开始下载的逻辑");
        if (z) {
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            long j = this.LJIIL;
            adEventHandler.getClass();
            AdEventHandler.LIZLLL(j, 2);
        }
        if (!C11ZL.LIZ() && !LJ().enableNewActivity()) {
            String defaultExtPrivatePath = DownloadDirUtils.getDefaultExtPrivatePath();
            C11X4.LJIIIZ();
            C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
            if (this.LJIILIIL.isAd() && c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("enable_business_download_file", 0) == 1) {
                String strLIZ = C19554211Vp.LIZ();
                if (!TextUtils.isEmpty(strLIZ)) {
                    defaultExtPrivatePath = strLIZ;
                }
            }
            this.LJIILIIL.setFilePath(defaultExtPrivatePath);
        }
        if (C11X4.LJIIL(this.LJIILIIL).optInt("external_storage_permission_path_type", 0) == 0) {
            C11W1.LJ(str2, "innerStartDownload", "performButtonClickWithNewDownloader not start");
            C11YZ c11yz = this.LIZIZ;
            ?? r7 = new InterfaceC19563511Ze() { // from class: X.11Yz
                @Override // X.InterfaceC19563511Ze
                public final void onGranted() {
                    C11W1.LJ(C19560511Ya.LJIIZILJ, "innerStartDownload", "performButtonClickWithNewDownloader start download");
                    this.LIZIZ.LIZJ(z2);
                }

                @Override // X.InterfaceC19563511Ze
                public final void onDenied(String str3) {
                    C11W1.LJ(C19560511Ya.LJIIZILJ, "innerStartDownload", "performButtonClickWithNewDownloader onDenied");
                }
            };
            c11yz.getClass();
            JSONObject jSONObjectLJIIIZ = C11X4.LJIIIZ();
            if (jSONObjectLJIIIZ != null) {
                iOptInt = jSONObjectLJIIIZ.optInt("enable_request_permission_opt", 1);
            } else {
                iOptInt = 1;
            }
            if (TextUtils.isEmpty(c11yz.LIZIZ.LIZ.LJIJJLI) && iOptInt == 1) {
                r7.onGranted();
                return;
            }
            if (!TextUtils.isEmpty(c11yz.LIZIZ.LIZ.LJIJJLI)) {
                String str3 = c11yz.LIZIZ.LIZ.LJIJJLI;
                if (str3.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                    r7.onGranted();
                    return;
                }
                try {
                    if (str3.startsWith(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C11XO.LIZ()).getParent())) {
                        r7.onGranted();
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.dow38", "checkConditionBeforeDownload", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            final C19562111Yq c19562111Yq = new C19562111Yq(c11yz, r7);
            if (DownloadFileUtils.isScopedStorage() && !C11ZP.LIZ("android.permission.WRITE_EXTERNAL_STORAGE")) {
                if (C11ZP.LIZJ()) {
                    str = "android.permission.READ_MEDIA_IMAGES";
                    if (C11ZP.LIZ("android.permission.READ_MEDIA_IMAGES") || C11ZP.LIZ("android.permission.READ_MEDIA_AUDIO") || C11ZP.LIZ("android.permission.READ_MEDIA_VIDEO")) {
                        c19562111Yq.onGranted();
                        return;
                    }
                } else {
                    str = "android.permission.READ_EXTERNAL_STORAGE";
                }
                C11ZP.LIZIZ(new String[]{str}, new InterfaceC19563811Zh() { // from class: X.11Z2
                    @Override // X.InterfaceC19563811Zh
                    public final void onGranted() {
                        InterfaceC19563511Ze interfaceC19563511Ze = c19562111Yq;
                        if (interfaceC19563511Ze != null) {
                            interfaceC19563511Ze.onGranted();
                        }
                    }

                    @Override // X.InterfaceC19563811Zh
                    public final void onDenied(String str4) {
                        InterfaceC19563511Ze interfaceC19563511Ze = c19562111Yq;
                        if (interfaceC19563511Ze != null) {
                            interfaceC19563511Ze.onDenied(str4);
                        }
                    }
                });
                return;
            }
            c19562111Yq.onGranted();
            return;
        }
        LIZJ(z2);
    }

    public final void LJIILIIL(final boolean z, boolean z2) throws JSONException {
        boolean zLJJIIZI;
        DownloadInfo downloadInfoLIZIZ;
        C11UI c11ui;
        InterfaceC1282204tF interfaceC1282204tF;
        String str = LJIIZILJ;
        C11W1.LJ(str, "performButtonClickWithNewDownloader", "开始处理点击按钮的操作");
        boolean zLJIIJ = LJIIJ();
        C11W1.LJ(str, "performButtonClickWithNewDownloader", "判断是否需要在特殊场景展示合规弹窗");
        int iLIZIZ = C19561711Ym.LIZIZ(zLJIIJ, this.LJIILLIIL, this.LJIILIIL, this.LJIILL, this.LJIILJJIL, this.LJI, z2);
        if (iLIZIZ > 0) {
            C11W1.LJ(str, "performButtonClickWithNewDownloader", "需要展示合规弹窗,拦截原有的点击操作");
            JSONObject appPkgInfo = this.LJIILJJIL.getAppPkgInfo();
            if (appPkgInfo != null) {
                C19561611Yl c19561611YlLIZJ = C19561611Yl.LIZJ(appPkgInfo);
                if (!C19561611Yl.LIZ(c19561611YlLIZJ)) {
                    if (z) {
                        AdEventHandler adEventHandler = C19531211Mt.LIZ;
                        long j = this.LJIIL;
                        adEventHandler.getClass();
                        AdEventHandler.LIZLLL(j, 2);
                    }
                    C11W1.LJ(str, "performButtonClickWithNewDownloader", "六要素展示不全，走兜底落地页逻辑");
                    LJIIL();
                    return;
                }
                c19561611YlLIZJ.LJFF = this.LJIILIIL.getAppIcon();
                C11U2.LIZ.LIZLLL(C19561611Yl.LIZIZ(c19561611YlLIZJ), this.LJIILIIL, this.LJI, iLIZIZ);
                return;
            }
            return;
        }
        boolean z3 = true;
        if (LJIIJ()) {
            C11W1.LJ(str, "performButtonClickWithNewDownloader", "需要执行开始下载的操作");
            C11XA c11xaLJFF = C11MF.LIZ.LJFF(this.LJIIL);
            C11YZ c11yz = this.LIZIZ;
            boolean z4 = this.LJIILLIIL;
            c11yz.getClass();
            C19567811aL c19567811aL = C19565611Zz.LIZ;
            C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
            if (z4) {
                if (c11yz.LIZIZ.LIZJ.LIZIZ == 4) {
                    C11W1.LJ("DownloadHelper", "shouldOpenWeb", "广告本身的配置需要跳落地页");
                } else {
                    C11XA c11xa = c11yz.LIZIZ;
                    C11UI c11ui2 = c11xa.LIZ;
                    if (c11ui2.LIZJ && !c11xa.LIZIZ.LJIILL && C11X4.LJIIL(c11ui2).optInt("disable_feed_download") == 1 && c11yz.LIZIZ.LIZJ.LIZIZ == 0) {
                        C11W1.LJ("DownloadHelper", "shouldOpenWeb", "外卡，未披露五要素，命中强管控开关需要跳落地页");
                    } else if (c11yz.LIZIZ.LIZJ.LIZIZ == 2 && c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("disable_smartisan_market", 1) == 1 && RomUtils.isSmartisan()) {
                        C11W1.LJ("DownloadHelper", "shouldOpenWeb", "锤子手机的适配");
                    } else {
                        C11XA c11xa2 = c11yz.LIZIZ;
                        if (c11xa2.LIZ.LIZJ && C11YZ.LJ(c11xa2.LIZJ, c11xa2.LIZIZ()) && !MarketOnlineStatusChecker.LIZ(c11yz.LIZIZ.LIZIZ().LJ)) {
                            C11W1.LJ("DownloadHelper", "shouldOpenWeb", "非落地页场景，商店直投类广告但应用未在应用商店上架，切换到渠道包下载");
                        }
                    }
                }
                if (z) {
                    AdEventHandler adEventHandler2 = C19531211Mt.LIZ;
                    long j2 = this.LJIIL;
                    adEventHandler2.getClass();
                    AdEventHandler.LIZLLL(j2, 2);
                }
                C11W1.LJ(str, "performButtonClickWithNewDownloader", "需要跳转兜底落地页");
                LJIIL();
                return;
            }
            if (this.LJIILLIIL) {
                C11W1.LJ(str, "performButtonClickWithNewDownloader", "外卡场景，第一次下载");
                LJIIIZ(z, true);
                return;
            }
            C11W1.LJ(str, "performButtonClickWithNewDownloader", "落地页场景，第一次下载");
            if (C11U2.LIZ.LIZJ(LIZLLL(), c11xaLJFF.LIZ, c11xaLJFF.LIZJ, c11xaLJFF.LIZIZ())) {
                C11U2.LIZ.LIZIZ(LIZLLL(), c11xaLJFF);
                return;
            } else {
                LJIIIZ(z, true);
                return;
            }
        }
        C11W1.LJ(str, "performButtonClickWithNewDownloader", "非第一次开始下载");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performButtonClickWithNewDownloader continue download, status:");
        sb.append(this.LJI.getStatus());
        C11W1.LJ(str, "performButtonClickWithNewDownloader", StringBuilderCache.release(sb));
        DownloadInfo downloadInfo = this.LJI;
        if (downloadInfo != null) {
            C11UM c11um = this.LJIILIIL;
            if (c11um != null) {
                downloadInfo.setOnlyWifi(c11um.isNeedWifi());
                BizLineType bizLineType = this.LJIILIIL.getBizLineType();
                if (bizLineType != null) {
                    this.LJI.setInstallBizType(bizLineType.toString());
                }
            }
            C11Z1 c11z1 = this.LJIILL;
            if (c11z1 != null) {
                String bizParamsJson = c11z1.getBizParamsJson();
                if (!TextUtils.isEmpty(bizParamsJson)) {
                    this.LJI.setInstallBizParamsJson(bizParamsJson);
                }
                String certId = this.LJIILL.getCertId();
                if (!TextUtils.isEmpty(certId)) {
                    this.LJI.setInstallCertId(certId);
                }
            }
        }
        final int status = this.LJI.getStatus();
        final int id = this.LJI.getId();
        C11UL c11ul = C11MF.LIZ;
        final C11XA c11xaLJI = c11ul.LJI(this.LJI);
        if (status != -2 && status != -1) {
            if (status != 1 && status != 2 && status != 3 && status != 4 && status != 5 && status != 7 && status != 8) {
                C11W1.LJ(str, "performButtonClickWithNewDownloader", "当前为其他的下载状态");
                this.LIZIZ.LJIIIZ(this.LJI, z);
                LJIIIIZZ(id, status);
                return;
            }
            C11W1.LJ(str, "performButtonClickWithNewDownloader", "当前状态为下载暂停");
            if (!this.LJIILIIL.enablePause()) {
                AdEventHandler adEventHandler3 = C19531211Mt.LIZ;
                JSONObject jSONObject = new JSONObject();
                adEventHandler3.getClass();
                AdEventHandler.LJIILLIIL(c11xaLJI, "bdal_download_not_enable_pause", jSONObject);
                return;
            }
            this.LIZJ.LJFF.set(true);
            if (c11xaLJI == null) {
                return;
            }
            C11X2 c11x2 = C11X1.LIZ;
            C11XA c11xaLJFF2 = c11ul.LJFF(this.LJIIL);
            if (c11xaLJFF2 != null) {
                c11x2.LIZIZ(c11xaLJFF2, DownloadSetting.obtain(c11xaLJFF2.LJFF).optInt("noti_continue_delay_secs", 5));
            }
            C11UM c11um2 = this.LJIILIIL;
            if (c11um2 instanceof C11UI) {
                c11xaLJI.LIZ.LJJIJL = ((C11UI) c11um2).LJJIJL;
            }
            if (DownloadSetting.obtain(c11xaLJI.LJFF).optInt("fix_task_affinity_change_error", 0) == 1) {
                zLJJIIZI = C11ZL.LJJIIZI();
            } else {
                zLJJIIZI = false;
            }
            if (C11X4.LIZIZ(c11xaLJI)) {
                C11W1.LJ(str, "performButtonClickWithNewDownloader", "命中了新的下载暂停挽留弹窗逻辑");
                C19561011Yf.LIZ().LIZ = C11X4.LJIIJJI(c11xaLJI);
                C11Z4 c11z4 = this.LJIILJJIL;
                if ((c11z4 != null && !TextUtils.isEmpty(c11z4.getRefer()) && TextUtils.equals(this.LJIILJJIL.getRefer(), "download_center")) || !z2) {
                    c11xaLJI.LJJL = true;
                }
                C11PA c11pa2 = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
                if (C11X4.LJIILIIL(c11xaLJI).optInt("cancel_pause_optimise_button_do_delete", 0) == 1 || (c11pa2 != null && c11pa2.getTTDownloaderAdSettings().optInt("cancel_pause_optimise_button_do_delete", 0) == 1)) {
                    C11W1.LJ(str, "performButtonClickWithNewDownloader", "点击取消按钮直接删除下载任务,不需要跳转应用管理中心页面");
                    interfaceC1282204tF = new InterfaceC1282204tF() { // from class: X.11Yx
                        @Override // X.InterfaceC1282204tF
                        public final void delete() throws JSONException {
                            C19560511Ya c19560511Ya = this.LIZ;
                            c19560511Ya.getClass();
                            JSONObject jSONObject2 = new JSONObject();
                            C11ZL.LJJIIJ(jSONObject2, "cancel_source", "local");
                            c19560511Ya.cancelDownload(true, jSONObject2);
                        }
                    };
                } else {
                    interfaceC1282204tF = null;
                }
                C19561011Yf.LIZ().LIZIZ(c11xaLJI, status, new InterfaceC19563411Zd() { // from class: X.11Yg
                    @Override // X.InterfaceC19563411Zd
                    public final void LIZ(C11XA c11xa3) throws JSONException {
                        C19560511Ya c19560511Ya = this.LIZ;
                        int i = id;
                        boolean z5 = z;
                        C11XA c11xa4 = c11xaLJI;
                        int i2 = status;
                        c19560511Ya.getClass();
                        c11xa3.LJJJI = true;
                        if (c19560511Ya.LJI == null) {
                            c19560511Ya.LJI = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i);
                        }
                        c19560511Ya.LIZIZ.LJIIIZ(c19560511Ya.LJI, z5);
                        if (c19560511Ya.LJI != null && DownloadUtils.isWifi(C11XO.LIZ()) && c19560511Ya.LJI.isPauseReserveOnWifi()) {
                            c19560511Ya.LJI.stopPauseReserveOnWifi();
                            C19531211Mt.LIZ.getClass();
                            AdEventHandler.LJIILL(c11xa4, "cancel_pause_reserve_wifi_cancel_on_wifi");
                            return;
                        }
                        String str2 = C19560511Ya.LJIIZILJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("---开始检测主观暂停行为，包名为: ");
                        sb2.append(c19560511Ya.LJIILIIL.getPackageName());
                        sb2.append(" ，当前时间为：");
                        sb2.append(System.currentTimeMillis());
                        C11W1.LJ(str2, "performButtonClickWithNewDownloader", StringBuilderCache.release(sb2));
                        C11V2.LIZ.LIZ(c19560511Ya.LJIILIIL, c19560511Ya.LJI, true);
                        c11xa3.LJJIJIL = System.currentTimeMillis();
                        if (C11YS.LIZLLL(c11xa4) && c11xa4.LJJLI && c11xa4.LJJIZ != 1) {
                            c11xa4.LJJIZ = C11YS.LJIIL(c19560511Ya.LJIILIIL.getExtra());
                            if (C11YS.LIZLLL(c11xa4) && c11xa4.LJJIZ != 0) {
                                C11YR.LJ().getClass();
                                C11YR.LJIIJ(c11xa4);
                            }
                        }
                        c19560511Ya.LJIIIIZZ(i, i2);
                    }
                }, interfaceC1282204tF, zLJJIIZI, LIZLLL());
                return;
            }
            C11W1.LJ(str, "performButtonClickWithNewDownloader", "命中了旧的下载暂停挽留弹窗逻辑");
            if (C19562611Yv.LIZIZ == null) {
                synchronized (C19562611Yv.class) {
                    if (C19562611Yv.LIZIZ == null) {
                        C19562611Yv.LIZIZ = new C19562611Yv();
                    }
                }
            }
            C19562611Yv c19562611Yv = C19562611Yv.LIZIZ;
            InterfaceC19563411Zd interfaceC19563411Zd = new InterfaceC19563411Zd() { // from class: X.11Yh
                @Override // X.InterfaceC19563411Zd
                public final void LIZ(C11XA c11xa3) {
                    c11xa3.LJJJI = true;
                    C19560511Ya c19560511Ya = this.LJ;
                    if (c19560511Ya.LJI == null) {
                        c19560511Ya.LJI = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(id);
                    }
                    C19560511Ya c19560511Ya2 = this.LJ;
                    c19560511Ya2.LIZIZ.LJIIIZ(c19560511Ya2.LJI, z);
                    if (this.LJ.LJI != null && DownloadUtils.isWifi(C11XO.LIZ()) && this.LJ.LJI.isPauseReserveOnWifi()) {
                        this.LJ.LJI.stopPauseReserveOnWifi();
                        AdEventHandler adEventHandler4 = C19531211Mt.LIZ;
                        C11XA c11xa4 = c11xaLJI;
                        adEventHandler4.getClass();
                        AdEventHandler.LJIIJJI(null, "pause_reserve_wifi_cancel_on_wifi", null, c11xa4);
                        return;
                    }
                    String str2 = C19560511Ya.LJIIZILJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("---开始检测主观暂停行为, 包名为： ");
                    sb2.append(this.LJ.LJIILIIL.getPackageName());
                    sb2.append(" ，当前时间为：");
                    sb2.append(System.currentTimeMillis());
                    C11W1.LJ(str2, "performButtonClickWithNewDownloader", StringBuilderCache.release(sb2));
                    C11V0 c11v0 = C11V2.LIZ;
                    C19560511Ya c19560511Ya3 = this.LJ;
                    c11v0.LIZ(c19560511Ya3.LJIILIIL, c19560511Ya3.LJI, true);
                    c11xa3.LJJIJIL = System.currentTimeMillis();
                    if (C11YS.LIZLLL(c11xaLJI)) {
                        C11XA c11xa5 = c11xaLJI;
                        if (c11xa5.LJJLI && c11xa5.LJJIZ != 1) {
                            c11xa5.LJJIZ = C11YS.LJIIL(this.LJ.LJIILIIL.getExtra());
                            if (C11YS.LIZLLL(c11xaLJI) && c11xaLJI.LJJIZ != 0) {
                                C11YR c11yrLJ = C11YR.LJ();
                                C11XA c11xa6 = c11xaLJI;
                                c11yrLJ.getClass();
                                C11YR.LJIIJ(c11xa6);
                            }
                        }
                    }
                    this.LJ.LJIIIIZZ(id, status);
                }
            };
            Context contextLIZLLL = LIZLLL();
            List<C11ZA> list = c19562611Yv.LIZ;
            if (list != null && ((ArrayList) list).size() != 0 && c11xaLJI.LJJIZ != 0) {
                if (c11xaLJI.LIZJ.LJIILIIL && !TextUtils.isEmpty(c11xaLJI.LIZ.LJJJJL)) {
                    C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(C11XO.LIZ());
                    String str2 = c11xaLJI.LIZ.LJJJJL;
                    c19550511UeLIZLLL.getClass();
                    downloadInfoLIZIZ = C19550511Ue.LIZJ(str2);
                } else {
                    C19550511Ue c19550511UeLIZLLL2 = C19550511Ue.LIZLLL(C11XO.LIZ());
                    String str3 = c11xaLJI.LIZ.LJIIJ;
                    c19550511UeLIZLLL2.getClass();
                    downloadInfoLIZIZ = C19550511Ue.LIZIZ(str3);
                }
                if ((downloadInfoLIZIZ != null || (downloadInfoLIZIZ = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xaLJI.LJFF)) != null) && "application/vnd.android.package-archive".equals(downloadInfoLIZIZ.getMimeType())) {
                    if (c11xaLJI.LJJIZ == 0) {
                        return;
                    }
                    if (DownloadSetting.obtain(c11xaLJI.LJFF).optInt("pause_optimise_switch", 0) != 1) {
                        z3 = false;
                    }
                    Iterator it = ((ArrayList) c19562611Yv.LIZ).iterator();
                    while (it.hasNext()) {
                        C11ZA c11za = (C11ZA) it.next();
                        if (z3 || (c11za instanceof C11Z6)) {
                            if (!(c11za instanceof C19564611Zp) || (c11ui = c11xaLJI.LIZ) == null || !c11ui.LJJIJL) {
                                if (c11za.LIZ(c11xaLJI, status, interfaceC19563411Zd, zLJJIIZI, contextLIZLLL, downloadInfoLIZIZ)) {
                                    return;
                                }
                            }
                        }
                    }
                    interfaceC19563411Zd.LIZ(c11xaLJI);
                    return;
                }
                interfaceC19563411Zd.LIZ(c11xaLJI);
                return;
            }
            interfaceC19563411Zd.LIZ(c11xaLJI);
            return;
        }
        C11W1.LJ(str, "performButtonClickWithNewDownloader", "当前状态为下载暂停/失败");
        this.LIZIZ.LJIIIZ(this.LJI, z);
        if (c11xaLJI != null) {
            c11xaLJI.LJJIJ = System.currentTimeMillis();
            c11xaLJI.LJJIJIIJI = this.LJI.getCurBytes();
        }
        this.LJI.setDownloadFromReserveWifi(false);
        C19554411Vr c19554411Vr = this.LIZJ;
        C11UM c11um3 = this.LJIILIIL;
        C11Z4 c11z4LJFF = LJFF();
        C11Z1 c11z1LJ = LJ();
        c19554411Vr.LIZIZ = c11um3;
        c19554411Vr.LIZJ = c11z4LJFF;
        c19554411Vr.LIZLLL = c11z1LJ;
        this.LIZJ.LIZ(id, this.LJI.getCurBytes(), this.LJI.getTotalBytes(), new InterfaceC19554711Vu() { // from class: X.11Yy
            @Override // X.InterfaceC19554711Vu
            public final void invoke() throws JSONException {
                if (this.LIZJ.LIZJ.LJFF.get()) {
                    return;
                }
                this.LIZJ.LJIIIIZZ(id, status);
            }
        });
    }
}
