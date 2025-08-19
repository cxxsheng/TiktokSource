package X;

import Y.AConsumerS129S0100000_42;
import Y.AConsumerS287S0200000_42;
import Y.AObjectS733S0100000_4;
import Y.ARunnableS157S0000000_29;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.android.ug.UgPrivacySecurityOptSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.DownloadMessageMonitorUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.video.SharePrivacyVideoApi;
import com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService;
import com.ss.android.ugc.aweme.feedback.service.RuntimeBehaviorServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.port.in.IFestivalService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeCancelableProgressDialog;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20728915xE implements InterfaceC20731415xd {
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public long LJIIJJI;
    public int LJIIL;
    public final String LJIILIIL;
    public AwemeCancelableProgressDialog LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public WeakReference<Activity> LJIIZILJ;
    public String LJIJ;
    public Aweme LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public long LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public final C19588611dh LJJIII;
    public String LJJIIJ;
    public long LJJIIJZLJL;
    public C20728815xD LJJIIZI;
    public final HandlerC20729515xK LJJIJL;
    public final C2244551CmQ LJJIJLIJ;
    public int LJJIL;
    public UrlModel LJJIZ;
    public String LJJJ;
    public final Pair<Integer, String> LJJJI;
    public long LJJJIL;
    public long LJJJJ;
    public int LJJJJI;
    public final String LJJJJIZL;
    public String LJJJJJ;
    public int LJJJJJL;
    public int LJJJJL;
    public String LJJJJLI;
    public long LJJJJLL;
    public boolean LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public long LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public JSONObject LJJL;
    public final SharePackage LJJLI;
    public InterfaceC20702915t2 LJJLIIIIJ;
    public final Map<String, String> LJJLIIIJ;
    public int LJJLIIIJILLIZJL;
    public final RunnableC20729615xL LJJLIIIJJI;
    public int LJII = 100;
    public Boolean LJJIIZ = Boolean.FALSE;
    public final IRuntimeBehaviorService LJJIJ = RuntimeBehaviorServiceImpl.LIZ();
    public IWaterMarkService LJJIJIIJI = null;
    public IFestivalService LJJIJIIJIL = null;
    public IAVProcessService LJJIJIL = null;

    public final void LJIIJJI() {
        LJIIL(Boolean.TRUE);
    }

    public final void LJIILL() {
        InterfaceC20702915t2 interfaceC20702915t2 = this.LJJLIIIIJ;
        if (interfaceC20702915t2 != null) {
            interfaceC20702915t2.onDownloadFailure();
            this.LJJLIIIIJ = null;
        }
    }

    public static Context LJIIIZ() {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null) {
            return appMonitor.getCurrentActivity();
        }
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public final void LJI() {
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.LJIILJJIL;
        if (awemeCancelableProgressDialog != null) {
            try {
                awemeCancelableProgressDialog.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.vi.gal1", "disdi", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LJIILJJIL = null;
        }
    }

    public static boolean LJFF() {
        Boolean boolValueOf;
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.getOrNull() != null) {
            boolValueOf = Boolean.valueOf(companion.getOrNull().abilityService().avUtilsService().validSDWritableWithLogger("galleryShare"));
        } else {
            boolValueOf = Boolean.valueOf(FileHelper.LJIILLIIL());
        }
        if (!boolValueOf.booleanValue()) {
            DmtToast.makeNegativeToast(LJIIIZ(), R.string.__res_0x7f1177ce).show();
            return false;
        }
        if (FileHelper.LJIILJJIL() < 20971520) {
            MainThreadExecutor.INSTANCE.LIZ(1000L, new ARunnableS157S0000000_29(5));
            DmtToast.makeNegativeToast(LJIIIZ(), R.string.__res_0x7f1177cf).show();
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        String aid;
        LIZJ(false);
        LJIIJJI();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "share_event");
        eventMapBuilder.appendParam("is_long_item", 0);
        Aweme aweme = this.LJIJI;
        if (aweme == null) {
            aid = "";
        } else {
            aid = aweme.getAid();
        }
        eventMapBuilder.appendParam("group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.video.GalleryShareHelper", "com.ss.android.ugc.aweme.share.video.GalleryShareHelper", "cancelDownloadLongVideo", "()V", "0");
        LJIIZILJ(0, "cancel_download", -1L, 0L, false);
    }

    public final void LJ() throws JSONException {
        String aid;
        LIZJ(true);
        LJIIJJI();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "share_event");
        Aweme aweme = this.LJIJI;
        if (aweme == null) {
            aid = "";
        } else {
            aid = aweme.getAid();
        }
        eventMapBuilder.appendParam("group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.video.GalleryShareHelper", "com.ss.android.ugc.aweme.share.video.GalleryShareHelper", "cancelDownloadShortVideo", "()V", "0");
        LJIIZILJ(0, "cancel_download", -1L, 0L, false);
        if (this.LJJII) {
            C1289380jY5.LJFF(3, "video_dl", "", LIZIZ(this.LJIL, true));
        }
    }

    public final void LJIIIIZZ() {
        if (this.LJJIIZI == null) {
            this.LJJIIZI = new C20728815xD(this);
        }
        C19588611dh c19588611dh = this.LJJIII;
        C20728815xD absDownloadListener = this.LJJIIZI;
        c19588611dh.getClass();
        Intrinsics.checkNotNullParameter(absDownloadListener, "absDownloadListener");
        c19588611dh.LIZIZ = absDownloadListener;
        this.LJJJ = C20737715ye.LIZ(this.LJIJI, this.LJJJ);
        C19588611dh c19588611dh2 = this.LJJIII;
        Context contextLJIIIZ = LJIIIZ();
        String aid = this.LJIJI.getAid();
        String str = this.LJJIIJ;
        String str2 = this.LJJJ;
        String str3 = InterfaceC20731415xd.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILL);
        sb.append(".mp4");
        c19588611dh2.LIZ(contextLJIIIZ, aid, str, str2, str3, StringBuilderCache.release(sb));
        this.LJJIJ.event("download_start");
        AwemeCancelableProgressDialog awemeCancelableProgressDialog = this.LJIILJJIL;
        if (awemeCancelableProgressDialog != null && awemeCancelableProgressDialog.isShowing()) {
            this.LJIILJJIL.setOnCancelViewListener(new C05CI() { // from class: X.15xP
                @Override // X.C05CI
                public final void LIZ() {
                    this.LIZ.LIZLLL();
                }
            });
            this.LJIILJJIL.setCancelViewVisible(true, 1.0f, LJIIIZ());
        }
    }

    public final String LJIIJ() {
        String str;
        UrlModel urlModel = this.LJJIZ;
        if (urlModel != null && !CollectionUtils.isEmpty(urlModel.getUrlList()) && this.LJJIZ.getUrlList().size() >= 3 && (str = this.LJJIZ.getUrlList().get(2)) != null && !str.isEmpty()) {
            try {
                return Uri.parse(str).getQueryParameter("logo_name");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.vi.gal1", "getLogoName", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return "";
    }

    public static boolean LJIILLIIL(Aweme aweme) {
        if (aweme != null && aweme.getDistributeType() == 2 && aweme.getVideoControl() != null && aweme.getVideoControl().preventDownloadType == 0) {
            return true;
        }
        return false;
    }

    public final void LJIIL(final Boolean bool) {
        this.LJJIFFI = false;
        this.LJJII = false;
        if (QmiHandler.hasMessages2(this.LJJIJL, 1)) {
            QmiHandler.removeMessages2(this.LJJIJL, 1);
        }
        if (QmiHandler.hasMessages2(this.LJJIJL, 2)) {
            QmiHandler.removeMessages2(this.LJJIJL, 2);
        }
        Worker.postMain(new Runnable() { // from class: X.15xJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20728915xE c20728915xE = this.b;
                FileHelper.LJIJJ(c20728915xE.LJIIIIZZ);
                if (!TextUtils.isEmpty(c20728915xE.LJIIJ)) {
                    FileHelper.LJIJJ(c20728915xE.LJIIJ);
                }
                this.b.LJI();
                this.b.getClass();
                if (C20728915xE.LJIIIZ() != null && this.b.LJJLIIIJILLIZJL >= 0) {
                    Context contextLJIIIZ = C20728915xE.LJIIIZ();
                    if (!bool.booleanValue()) {
                        ToastOpt.LIZJ(R.string.__res_0x7f118091, new AObjectS733S0100000_4(contextLJIIIZ, 8), contextLJIIIZ);
                    } else {
                        C20728915xE c20728915xE2 = this.b;
                        if (c20728915xE2.LJIJJLI == -113) {
                            int i = c20728915xE2.LJJLIIIJILLIZJL;
                            if (i == 0) {
                                i = R.string.__res_0x7f118090;
                            }
                            ToastOpt.LIZJ(i, new AObjectS733S0100000_4(contextLJIIIZ, 9), contextLJIIIZ);
                        } else if (c20728915xE2.LJJIIZ.booleanValue()) {
                            int i2 = this.b.LJJLIIIJILLIZJL;
                            if (i2 == 0) {
                                i2 = R.string.__res_0x7f118074;
                            }
                            ToastOpt.LIZJ(i2, new AObjectS733S0100000_4(contextLJIIIZ, 10), contextLJIIIZ);
                        } else {
                            C20728915xE c20728915xE3 = this.b;
                            if (c20728915xE3.LJJI) {
                                c20728915xE3.LJJI = false;
                                int i3 = c20728915xE3.LJJLIIIJILLIZJL;
                                if (i3 == 0) {
                                    i3 = R.string.__res_0x7f11777f;
                                }
                                ToastOpt.LIZJ(i3, new AObjectS733S0100000_4(contextLJIIIZ, 11), contextLJIIIZ);
                            } else {
                                int i4 = c20728915xE3.LJJLIIIJILLIZJL;
                                if (i4 == 0) {
                                    i4 = R.string.__res_0x7f112620;
                                }
                                ToastOpt.LIZJ(i4, new AObjectS733S0100000_4(contextLJIIIZ, 12), contextLJIIIZ);
                            }
                        }
                    }
                }
                InterfaceC20702915t2 interfaceC20702915t2 = this.b.LJJLIIIIJ;
                if (interfaceC20702915t2 != null) {
                    interfaceC20702915t2.onDownloadFailure();
                    this.b.LJJLIIIIJ = null;
                }
                this.b.LJJLIIIJILLIZJL = 0;
            }
        });
    }

    public final void LJIILIIL(final Boolean bool) {
        this.LJJIFFI = false;
        this.LJJII = false;
        if (QmiHandler.hasMessages2(this.LJJIJL, 1)) {
            QmiHandler.removeMessages2(this.LJJIJL, 1);
        }
        if (this.LJJ) {
            return;
        }
        FileHelper.LJIJJ(this.LJIIIIZZ);
        if (!TextUtils.isEmpty(this.LJIIJ)) {
            FileHelper.LJIJJ(this.LJIIJ);
        }
        Worker.postMain(new Runnable() { // from class: X.15sm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LJI();
                this.b.getClass();
                if (C20728915xE.LJIIIZ() != null) {
                    if (UgPrivacySecurityOptSettings.LIZ()) {
                        C20728915xE c20728915xE = this.b;
                        c20728915xE.LJIILJJIL(c20728915xE.LJIIIZ);
                    } else {
                        C20728915xE c20728915xE2 = this.b;
                        String str = c20728915xE2.LJIIIZ;
                        UGPermissionsCert.LIZ.getClass();
                        c20728915xE2.LJIILJJIL(UGFileUtilsKt.mediaUriToPath(UGFileUtilsKt.createUri(str, true, UGPermissionsCert.LJIJI)));
                    }
                }
                C20728915xE c20728915xE3 = this.b;
                InterfaceC20702915t2 interfaceC20702915t2 = c20728915xE3.LJJLIIIIJ;
                if (interfaceC20702915t2 != null) {
                    interfaceC20702915t2.onDownloadSuccess(c20728915xE3.LJIIIZ, bool);
                    this.b.LJJLIIIIJ = null;
                }
            }
        });
    }

    public final void LJIILJJIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        CommandServiceImpl.LIZJ().LJJI(LJIIIZ(), str);
        if (this.LJJLIIIIJ == null) {
            DmtToast.makePositiveToast(LJIIIZ(), R.string.__res_0x7f11b763, 1).show();
        }
    }

    public final void LJIJJ(Aweme aweme) {
        this.LJJ = true;
        if (this.LJJIFFI || this.LJJII) {
            this.LJJIIZ = Boolean.TRUE;
            if (!LJIILLIIL(aweme) && this.LJJLI.getExtras().getInt("video_share_page_type", 0) != 1) {
                LJ();
            } else {
                LIZLLL();
            }
            UGFileUtilsKt.checkFileExists(this.LJIIIZ, true);
        }
        this.LJJLIIIIJ = null;
    }

    public final void LIZJ(boolean z) {
        this.LJJ = true;
        this.LJJI = true;
        if (this.LJJIFFI) {
            if (z) {
                C19588611dh c19588611dh = this.LJJIII;
                Context context = LJIIIZ();
                c19588611dh.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Downloader.getInstance(context).cancel(c19588611dh.LIZ);
            } else {
                C19588611dh c19588611dh2 = this.LJJIII;
                Context context2 = LJIIIZ();
                c19588611dh2.getClass();
                Intrinsics.checkNotNullParameter(context2, "context");
                Downloader.getInstance(context2).pause(c19588611dh2.LIZ);
            }
            this.LJJIJ.event("download_cancel");
            return;
        }
        if (this.LJJII) {
            IWaterMarkService iWaterMarkService = this.LJJIJIIJI;
            if (iWaterMarkService != null) {
                iWaterMarkService.cancelWaterMark();
            }
            this.LJJIJ.event("water_mark_cancel");
            return;
        }
        this.LJJIJ.event("water_mark_cancel");
    }

    public final void LIZ(String str, String str2) {
        Map<String, String> map = this.LJJLIIIJ;
        if (map != null) {
            ((HashMap) map).put(str, str2);
        }
    }

    public final JSONObject LIZIZ(long j, boolean z) throws JSONException {
        boolean z2;
        C19588611dh c19588611dh;
        Aweme aweme = this.LJIJI;
        if (aweme != null && LJIILLIIL(aweme) && (c19588611dh = this.LJJIII) != null && c19588611dh.LIZJ) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("dl_size", j);
            jSONObject.put("is_multi", z2);
            jSONObject.put("is_composite", z);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.vi.gal1", "buscei", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "download_test", e.getMessage());
            return jSONObject;
        }
    }

    public final void LJIJI(Aweme aweme, String str) {
        IExternalService.Companion companion = IExternalService.Companion;
        if (companion.getOrNull() == null) {
            companion.loadPlugin();
        }
        this.LJIJI = aweme;
        if (aweme != null && aweme.getVideo() != null && aweme.getAuthor() != null && LJFF()) {
            if (!NetworkUtils.isNetworkAvailable(LJIIIZ())) {
                DmtToast.makeNegativeToast(LJIIIZ(), R.string.network_unavailable, 1).show();
                DownloadMessageMonitorUtils.LIZ(DownloadMessageMonitorUtils.ForbidType.NETWORK, this.LJIJI);
                LJIILL();
                return;
            } else {
                if (aweme.getDownloadStatus() != 0) {
                    LJIILL();
                    DmtToast.makeNegativeToast(LJIIIZ(), LJIIIZ().getString(R.string.__res_0x7f1132d8)).show();
                    return;
                }
                aweme.isAwemeFromXiGua();
                C20729015xF c20729015xF = new C20729015xF(this, aweme, str);
                if (aweme.getAid() == null) {
                    c20729015xF.LIZ(true);
                    return;
                } else {
                    SharePrivacyVideoApi.LIZ(aweme.getAid()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS287S0200000_42(c20729015xF, this, 8), new AConsumerS129S0100000_42(c20729015xF, 109));
                    return;
                }
            }
        }
        LJIILL();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.15xL] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20728915xE(android.app.Activity r5, int r6, com.ss.android.ugc.aweme.sharer.ui.SharePackage r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20728915xE.<init>(android.app.Activity, int, com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.lang.String):void");
    }

    public final void LJIJ(Integer num, String str, String str2, String str3) {
        boolean zCopyFile;
        boolean zLIZ;
        String str4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        sb.append(File.separator);
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        new File(strRelease).setLastModified(System.currentTimeMillis());
        if (this.LJJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("remove after remuxVideo when user canceled: ");
            sb2.append(this.LJIJI.getDesc());
            sb2.append(" tmpPath: ");
            sb2.append(strRelease);
            CrashlyticsWrapper.log(4, "download_test", StringBuilderCache.release(sb2));
            return;
        }
        if (num.intValue() == 0) {
            String str5 = this.LJIIIZ;
            UGPermissionsCert.LIZ.getClass();
            zCopyFile = UGFileUtilsKt.copyFile(strRelease, str5, true, UGPermissionsCert.LJIJI);
            Boolean bool = Boolean.FALSE;
            String str6 = this.LJJJ;
            int iIntValue = num.intValue();
            String aid = this.LJIJI.getAid();
            long j = this.LJJIIJZLJL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory());
            sb3.append(this.LJIIIZ);
            LJII(bool, str6, iIntValue, aid, j, str3, StringBuilderCache.release(sb3));
        } else {
            String str7 = this.LJIIIZ;
            UGPermissionsCert.LIZ.getClass();
            zCopyFile = UGFileUtilsKt.copyFile(str, str7, true, UGPermissionsCert.LJIJI);
            Boolean bool2 = Boolean.FALSE;
            String str8 = this.LJJJ;
            int iIntValue2 = num.intValue();
            String aid2 = this.LJIJI.getAid();
            long j2 = this.LJJIIJZLJL;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory());
            sb4.append(this.LJIIIZ);
            LJII(bool2, str8, iIntValue2, aid2, j2, str, StringBuilderCache.release(sb4));
        }
        if (this.LJJJJLL != 0) {
            String str9 = this.LJIIIZ;
            long length = new File(str).length();
            Long lValueOf = Long.valueOf(this.LJJJIL);
            String str10 = this.LJJJ;
            Boolean bool3 = Boolean.FALSE;
            UrlModel urlModel = this.LJJIZ;
            Aweme aweme = this.LJIJI;
            if (aweme == null) {
                zLIZ = false;
            } else {
                zLIZ = PrivacyPermissionService.LIZIZ.LIZ(aweme);
            }
            Task.callInBackground(new CallableC20730215xR(length, urlModel, bool3, -1, lValueOf, str9, str10, "success", zLIZ, false));
            String aid3 = this.LJIJI.getAid();
            String str11 = this.LJJJJJ;
            String str12 = this.LJJJJIZL;
            if (LJIILLIIL(this.LJIJI)) {
                str4 = "long";
            } else {
                str4 = "short";
            }
            UrlModel urlModel2 = this.LJJIZ;
            String queryParameter = null;
            if (urlModel2 != null && urlModel2.getUrlList() != null) {
                Iterator it = C0G0D.LIZ(urlModel2.getUrlList()).iterator();
                while (it.hasNext()) {
                    Uri uri = Uri.parse((String) it.next());
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    if (!uri.isOpaque()) {
                        queryParameter = uri.getQueryParameter("logo_name");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            break;
                        }
                    }
                }
            }
            C950930akC.LIZ(0, aid3, str11, str12, str4, queryParameter);
        }
        this.LJJIJL.post(new Runnable() { // from class: X.15xN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
            }
        });
        if (zCopyFile) {
            LJIILIIL(Boolean.FALSE);
        } else if (ToolUtils.isMiui()) {
            LJIIL(Boolean.FALSE);
        } else {
            LJIIJJI();
        }
        C1289380jY5.LJI("video_dl", "", LIZIZ(this.LJIL, false));
        String str13 = this.LJIIIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = this.LJJJJLL;
        long j4 = jCurrentTimeMillis - j3;
        if (j3 != 0) {
            Task.callInBackground(new CallableC20729315xI(this, str13, j4));
        }
    }

    public final void LJIIZILJ(final int i, final String str, final long j, final long j2, final boolean z) {
        Task.callInBackground(new Callable<Void>() { // from class: X.15xA
            @Override // java.util.concurrent.Callable
            public final Void call() {
                int i2;
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("is_long_item", 0);
                eventMapBuilder.appendParam("end_download", System.currentTimeMillis());
                eventMapBuilder.appendParam("package_size", j);
                eventMapBuilder.appendParam("duration", j2);
                eventMapBuilder.appendParam("impr_type", C16EO.LJIIJ(this.f.LJIJI));
                eventMapBuilder.appendParam("is_self_video", C1087470eIQ.LIZJ(this.f.LJIJI) ? 1 : 0);
                eventMapBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
                eventMapBuilder.appendParam("group_id", this.f.LJIJI.getGroupIdForMob());
                if (j == -1) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                eventMapBuilder.appendParam("download_success", i2);
                eventMapBuilder.appendParam("schema_type", this.f.LJJJJJL);
                eventMapBuilder.appendParam("download_source", this.f.LJJJJL);
                eventMapBuilder.appendParam("save_method", 0);
                eventMapBuilder.appendParam("logo_name", this.f.LJIIJ());
                eventMapBuilder.appendParam("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
                if (j == -1) {
                    eventMapBuilder.appendParam("error_code", i);
                    eventMapBuilder.appendParam("retry_failed", z ? 1 : 0);
                    eventMapBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("download_end", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.video.GalleryShareHelper", "com.ss.android.ugc.aweme.share.video.GalleryShareHelper$13", "call", "()Ljava/lang/Void;", "0");
                return null;
            }
        });
    }

    public static void LJII(Boolean bool, String str, int i, String str2, long j, String str3, String str4) {
        try {
            long jFileLength = UGFileUtilsKt.fileLength(str3, true);
            long jFileLength2 = UGFileUtilsKt.fileLength(str4, true);
            if (jFileLength * 0.2d <= jFileLength2) {
                return;
            }
            EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
            eventJsonBuilder.addValuePair("isWaterMark", bool);
            eventJsonBuilder.addValuePair("url", str);
            eventJsonBuilder.addValuePair("code", Integer.valueOf(i));
            eventJsonBuilder.addValuePair("awemeid", str2);
            eventJsonBuilder.addValuePair("expectLength", Long.valueOf(j));
            eventJsonBuilder.addValuePair("srcLength", Long.valueOf(jFileLength));
            eventJsonBuilder.addValuePair("dstLength", Long.valueOf(jFileLength2));
            eventJsonBuilder.addValuePair("srcPath", str3);
            eventJsonBuilder.addValuePair("dstPath", str4);
            TerminalMonitor.monitorStatusRate("download_length_error", 0, eventJsonBuilder.build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.vi.gal1", "dowlenmo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
