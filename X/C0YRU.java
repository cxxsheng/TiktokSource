package X;

import Y.ACallableS431S0100000_44;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.Brand3dModel;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRU, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YRU {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public C2354571GzU LIZJ;
    public volatile DataSource LIZLLL;
    public final TransmitHandler LJ;
    public C0YOR LJFF;
    public Function0<Long> LJI;
    public C0YRX LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;

    public final AwemeRawAd LIZ() {
        Aweme awemeLIZLLL;
        C0YOR c0yor = this.LJFF;
        if (c0yor != null && (awemeLIZLLL = c0yor.LIZLLL()) != null) {
            return AwemeRawAdExtensions.LIZIZ(awemeLIZLLL);
        }
        return null;
    }

    public final long LIZIZ() {
        Brand3dModel brand3dModel;
        AwemeRawAd awemeRawAdLIZ = LIZ();
        if (awemeRawAdLIZ != null && (brand3dModel = awemeRawAdLIZ.getBrand3dModel()) != null) {
            return brand3dModel.getPreloadTime();
        }
        return 0L;
    }

    public final List<String> LIZJ() {
        Brand3dModel brand3dModel;
        UrlModel alphavideo;
        AwemeRawAd awemeRawAdLIZ = LIZ();
        if (awemeRawAdLIZ != null && (brand3dModel = awemeRawAdLIZ.getBrand3dModel()) != null && (alphavideo = brand3dModel.getAlphavideo()) != null) {
            return alphavideo.getUrlList();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.0YRV] */
    public final void LJ() {
        this.LIZIZ.setAlpha(0.0f);
        C2354571GzU c2354571GzU = this.LIZJ;
        if (c2354571GzU != null) {
            c2354571GzU.LIZJ(this.LIZIZ);
        }
        C2354571GzU c2354571GzU2 = this.LIZJ;
        if (c2354571GzU2 != null) {
            c2354571GzU2.release();
        }
        this.LIZJ = null;
        LIZLLL(0L);
        Context context = this.LIZ;
        List<String> listLIZJ = LIZJ();
        if (context != null && listLIZJ != null && !listLIZJ.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1241510iIs.LIZ(context));
            sb.append("download");
            String strRelease = StringBuilderCache.release(sb);
            DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
            if (downloadServiceManager.getDownloadService().LJ(downloadServiceManager.getDownloadService().getDownloadId(listLIZJ.get(0), strRelease))) {
                LJI("preload_video");
                Task.callInBackground(new ACallableS431S0100000_44(this, 18));
                return;
            }
        }
        this.LJIIIIZZ = 1;
        LJI("preload_start");
        Context context2 = this.LIZ;
        final List<String> listLIZJ2 = LIZJ();
        final ?? r4 = new InterfaceC19588411df() { // from class: X.0YRV
            @Override // X.InterfaceC19588411df
            public final void onSuccess() {
                C0YRU c0yru = this.LIZ;
                c0yru.LJI("preload_video");
                Task.callInBackground(new ACallableS431S0100000_44(c0yru, 18));
                this.LIZ.LJFF(0, "preload_result", null);
            }

            @Override // X.InterfaceC19588411df
            public final void LIZ(BaseException baseException) {
                String errorMessage;
                C0YRU c0yru = this.LIZ;
                c0yru.LJIIIIZZ = 2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download fail ");
                if (baseException != null) {
                    errorMessage = baseException.getErrorMessage();
                } else {
                    errorMessage = null;
                }
                sb2.append(errorMessage);
                c0yru.LJIIIZ = StringBuilderCache.release(sb2);
                C0YRU c0yru2 = this.LIZ;
                c0yru2.LJFF(1, "preload_result", c0yru2.LJIIIZ);
            }
        };
        if (context2 == null || listLIZJ2 == null || listLIZJ2.isEmpty()) {
            return;
        }
        final String strLIZ = C1241510iIs.LIZ(context2);
        if (listLIZJ2 == null || listLIZJ2.isEmpty()) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.0KwM
            public final /* synthetic */ long b = 10485760;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str = strLIZ;
                long j = this.b;
                if (str != null) {
                    try {
                        if (str.length() != 0 && C537820KwL.LIZIZ(new File(str)) > j) {
                            C537820KwL.LIZ(str);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.alp.ada4", "cle1caifnee", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return Unit.INSTANCE;
            }
        }).continueWith(new Continuation() { // from class: X.11db
            @Override // bolts.Continuation
            public final Object then(Task task) {
                List<String> listEmptyList;
                if (listLIZJ2.size() > 1) {
                    List<String> list = listLIZJ2;
                    listEmptyList = list.subList(1, list.size());
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                String strLIZIZ = C1241510iIs.LIZIZ(listLIZJ2);
                if (!TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(strLIZIZ)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZ);
                    sb2.append("download");
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strLIZ);
                    sb3.append("resource");
                    sb3.append(File.separator);
                    sb3.append(strLIZIZ);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    DownloadServiceManager downloadServiceManager2 = DownloadServiceManager.INSTANCE;
                    AbsDownloadTask absDownloadTaskWith = downloadServiceManager2.getDownloadService().with(listLIZJ2.get(0));
                    absDownloadTaskWith.LIZJ(listEmptyList);
                    absDownloadTaskWith.name(strLIZIZ);
                    absDownloadTaskWith.LJJIIZ = true;
                    absDownloadTaskWith.LJJIJ = strRelease3;
                    absDownloadTaskWith.LJJIIZI = true;
                    absDownloadTaskWith.LJJIJIIJI = null;
                    absDownloadTaskWith.LJIJ = null;
                    absDownloadTaskWith.savePath(strRelease2);
                    absDownloadTaskWith.autoDeleteAfterFailed(true);
                    absDownloadTaskWith.monitorScene("search_3d_resource");
                    absDownloadTaskWith.setCacheLifeTimeMax(604800L);
                    absDownloadTaskWith.autoRemoveListener(downloadServiceManager2.isAutoRemoveListener());
                    final InterfaceC19588411df interfaceC19588411df = r4;
                    absDownloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.11dd
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            InterfaceC19588411df interfaceC19588411df2 = interfaceC19588411df;
                            if (interfaceC19588411df2 != null) {
                                interfaceC19588411df2.onSuccess();
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            InterfaceC19588411df interfaceC19588411df2 = interfaceC19588411df;
                            if (interfaceC19588411df2 != null) {
                                interfaceC19588411df2.LIZ(baseException);
                            }
                        }
                    });
                    absDownloadTaskWith.download(DownloadScene.ZIP);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void LJI(String str) {
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", LIZ(), str, null);
        c19818112ZcLJ.LIZLLL("3d_front_video", "refer");
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LIZLLL(long j) {
        if (!C877410YNk.LJIIZILJ(this.LJFF)) {
            return;
        }
        long jLIZIZ = LIZIZ();
        Runnable runnable = new Runnable() { // from class: X.0YRT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                String str;
                AwemeRawAd awemeRawAdLIZIZ;
                Aweme awemeLIZLLL;
                AwemeRawAd awemeRawAdLIZIZ2;
                Aweme awemeLIZLLL2;
                C0YRU c0yru = this.a;
                int i = c0yru.LJIIIIZZ;
                if (i == 7) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    c0yru.LIZIZ.setAlpha(1.0f);
                    C2354571GzU c2354571GzU = this.a.LIZJ;
                    if (c2354571GzU != null) {
                        c2354571GzU.LIZLLL();
                    }
                    IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                    C0YOR c0yor = this.a.LJFF;
                    if (c0yor != null && (awemeLIZLLL2 = c0yor.LIZLLL()) != null) {
                        awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL2);
                    } else {
                        awemeRawAdLIZIZ2 = null;
                    }
                    C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ2, "othershow", null);
                    c19818112ZcLJ.LIZLLL("3d_front_video", "refer");
                    c19818112ZcLJ.LJIIIZ();
                    C0YRU c0yru2 = this.a;
                    if (c0yru2.LJIIJ) {
                        c0yru2.LJFF(0, "show_result", null);
                        return;
                    }
                    return;
                }
                if (i == 7) {
                    return;
                }
                if (i != 1) {
                    if (i != 3) {
                        if (i != 5) {
                            if (i != 6) {
                                str = c0yru.LJIIIZ;
                            } else {
                                str = "video seeking";
                            }
                        } else {
                            str = "video preparing";
                        }
                    } else {
                        str = "loading video file";
                    }
                } else {
                    str = "download not finish";
                }
                c0yru.LJFF(i, "show_result", c0yru.LJIIIZ);
                IAdLogService iAdLogServiceLIZIZ2 = C21400218iD.LIZIZ();
                C0YOR c0yor2 = c0yru.LJFF;
                if (c0yor2 != null && (awemeLIZLLL = c0yor2.LIZLLL()) != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ2 = iAdLogServiceLIZIZ2.LJ("result_ad", awemeRawAdLIZIZ, "othershow_fail", null);
                c19818112ZcLJ2.LIZLLL("3d_front_video", "refer");
                c19818112ZcLJ2.LIZJ(str, MiPushCommandMessage.KEY_REASON);
                c19818112ZcLJ2.LJIIIZ();
            }
        };
        if (jLIZIZ >= j) {
            QmiHandler.removeCallbacksAndMessages2(this.LJ, null);
            this.LJ.postDelayed(runnable, jLIZIZ - j);
        }
    }

    public C0YRU(Context context, ViewGroup playContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playContainer, "playContainer");
        this.LIZ = context;
        this.LIZIZ = playContainer;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Search3dPlayer_<init>_handler");
        this.LJ = transmitHandler;
        this.LJIIJ = true;
    }

    public final void LJFF(int i, String str, String str2) {
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", LIZ(), str, null);
        c19818112ZcLJ.LIZLLL("3d_front_video", "refer");
        c19818112ZcLJ.LIZJ(Integer.valueOf(i), "result");
        c19818112ZcLJ.LIZJ(str2, MiPushCommandMessage.KEY_REASON);
        c19818112ZcLJ.LJIIIZ();
    }
}
