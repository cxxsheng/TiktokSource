package X;

import O.O;
import X.C1690690tzM;
import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.alog.middleware.ALogService;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.api.TouTiaoNewAttributionReporter;
import com.ss.android.ugc.aweme.feed.bottombar.helper.ReadingBarDataHelperKt;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.fragment.ClientParamsConfig;
import com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19Lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21567019Lt {
    public static C21567319Lw LIZ;
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedBottomToutiaoBarHelper_<clinit>_mHandler");
        LIZIZ = transmitHandler;
    }

    public static boolean LIZIZ(BottomBarInfo bottomBarInfo) {
        Intrinsics.checkNotNullParameter(bottomBarInfo, "<this>");
        String str = bottomBarInfo.schema;
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "aweme://toutiao_panel", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(BottomBarInfo bottomBarInfo) {
        Intrinsics.checkNotNullParameter(bottomBarInfo, "<this>");
        String str = bottomBarInfo.schema;
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static boolean LJ(BottomBarInfo bottomBarInfo) {
        Intrinsics.checkNotNullParameter(bottomBarInfo, "<this>");
        String str = bottomBarInfo.schema;
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://microapp", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(BottomBarInfo bottomBarInfo) {
        Intrinsics.checkNotNullParameter(bottomBarInfo, "<this>");
        String str = bottomBarInfo.schema;
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "aweme://webview", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) {
                if (uri.getQueryParameter("liandong_extra") != null) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.tou1.fee33", "isliahtur", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(BottomBarInfo bottomBarInfo) {
        Uri uri;
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(bottomBarInfo, "<this>");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "unknown";
        try {
            Uri uri2 = Uri.parse(bottomBarInfo.schema);
            Object obj = null;
            if (!LIZLLL(bottomBarInfo) && !LJFF(bottomBarInfo) && !LIZIZ(bottomBarInfo)) {
                Uri uri3 = Uri.parse(O.C("http://", uri2.getQueryParameter("start_page")));
                if (uri3 != null) {
                    try {
                        objCreateFailure2 = uri3.getQueryParameter("diversion_type_v2");
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.tou1.fee33", "gdivtyv2", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                        obj = objCreateFailure2;
                    }
                    String str = (String) obj;
                    T t2 = str;
                    if (str == null) {
                        t2 = (String) objectRef.element;
                    }
                    objectRef.element = t2;
                }
            } else {
                String queryParameter = uri2.getQueryParameter("url");
                if (queryParameter != null && (uri = Uri.parse(queryParameter)) != null) {
                    try {
                        objCreateFailure = uri.getQueryParameter("diversion_type_v2");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.bo.tou1.fee33", "gdivtyv2", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    String str2 = (String) obj;
                    T t3 = str2;
                    if (str2 == null) {
                        t3 = (String) objectRef.element;
                    }
                    objectRef.element = t3;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.tou1.fee33", "gdivtyv2", "java/lang/Exception", ProfileManager.VERSION);
            ALogService.LIZ("FeedBottomToutiaoBarHelper", "parseDiversionType error");
        }
        return (String) objectRef.element;
    }

    public static String LJIIIZ(String str) throws JSONException, UnsupportedEncodingException {
        Uri uri;
        String queryParameter;
        Uri uri2;
        Integer numValueOf;
        String packageName;
        int i;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        try {
            uri = Uri.parse(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.tou1.fee33", "uex", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (uri == null || (uri2 = Uri.parse((queryParameter = uri.getQueryParameter("url")))) == null) {
            return str;
        }
        String queryParameter2 = uri2.getQueryParameter("liandong_extra");
        if (TextUtils.isEmpty(queryParameter2)) {
            return str;
        }
        JSONObject jSONObject = new JSONObject(queryParameter2);
        String packageName2 = null;
        if (currentActivity != null) {
            boolean zIsInstalledApp = ToolUtils.isInstalledApp(currentActivity, "com.ss.android.article.news");
            boolean zIsInstalledApp2 = ToolUtils.isInstalledApp(currentActivity, "com.ss.android.article.lite");
            if (zIsInstalledApp && !zIsInstalledApp2) {
                i = 13;
            } else if (!zIsInstalledApp && zIsInstalledApp2) {
                i = 35;
            } else if (zIsInstalledApp && zIsInstalledApp2) {
                i = 1;
            } else {
                i = 0;
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        jSONObject.put("installed", numValueOf);
        jSONObject.put("enter_micro_pattern_result", "general_daoliu");
        if (currentActivity != null) {
            packageName = currentActivity.getPackageName();
        } else {
            packageName = null;
        }
        if (Intrinsics.areEqual("com.ss.android.ugc.aweme", packageName)) {
            jSONObject.put("from_app_name", "aweme");
        } else {
            if (currentActivity != null) {
                packageName2 = currentActivity.getPackageName();
            }
            if (Intrinsics.areEqual("com.ss.android.ugc.aweme.lite", packageName2)) {
                jSONObject.put("from_app_name", "douyin_lite");
            } else {
                jSONObject.put("from_app_name", "");
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            Intrinsics.checkNotNull(queryParameter, "null cannot be cast to non-null type kotlin.String");
            String strEncode = URLEncoder.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            String strEncode2 = URLEncoder.encode(LJIIIIZZ(queryParameter, "liandong_extra", strEncode), "UTF-8");
            Intrinsics.checkNotNullExpressionValue(strEncode2, "encode(...)");
            str = LJIIIIZZ(str, "url", strEncode2);
            return str;
        }
        return str;
    }

    public static String LJIIIIZZ(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(str2);
            sb.append("=[^&]*)");
            Regex regex = new Regex(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append('=');
            sb2.append(str3);
            return regex.replace(str, StringBuilderCache.release(sb2));
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.19Lw, java.lang.Runnable] */
    public static void LJI(Context context, VideoItemParams videoItemParams, String str) {
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("zlink");
        if (queryParameter != null) {
            TouTiaoNewAttributionReporter.LIZ(queryParameter).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04ZH
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                }
            }, new AConsumerS131S0100000_44((Function1) AFLambdaS356S0000000_4.get$arr$(281), 40));
        }
        if (LIZJ(uri.getQueryParameter("url"))) {
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            Uri uri2 = Uri.parse(LJIIIZ(str));
            if (uri2 != null) {
                uri = uri2;
            }
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter("timestamp", String.valueOf(System.currentTimeMillis())).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-feed_related_article_bottombar_jump_toutiao");
        Intent intent = new Intent("android.intent.action.VIEW", uriBuild);
        intent.setFlags(268435456);
        AppJumpEntry.startActivity(context, intent, tokenCertWith);
        final String string = uriBuild.toString();
        final Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        C21567319Lw c21567319Lw = LIZ;
        if (c21567319Lw != null) {
            QmiHandler.removeCallbacks2(LIZIZ, c21567319Lw);
            c21567319Lw.run();
            LIZ = null;
        }
        ?? r3 = new C19M0(string) { // from class: X.19Lw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    LIZ(aweme, true);
                } else {
                    LIZ(aweme, false);
                }
                C21567019Lt.LIZ = null;
            }
        };
        LIZIZ.postDelayed(r3, 5000L);
        LIZ = r3;
    }

    public static void LJII(Context context, VideoItemParams videoItemParams, final BottomBarInfo barInfo) {
        String str;
        String str2;
        String schema;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        if (LIZLLL(barInfo)) {
            SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), barInfo.schema).open();
            return;
        }
        if (LIZIZ(barInfo)) {
            C19MS.LIZJ = System.currentTimeMillis();
            ClientParamsConfig clientParamsConfigLIZ = ReadingBarDataHelperKt.LIZ(barInfo);
            if (clientParamsConfigLIZ != null && clientParamsConfigLIZ.LIZ()) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, String.valueOf(barInfo.schema));
                smartRouteBuildRoute.withParam("aweme", (Serializable) aweme);
                smartRouteBuildRoute.withParam("callback", new IArticleHalfScreenPanelCallback() { // from class: com.ss.android.ugc.aweme.feed.bottombar.toutiao.FeedBottomToutiaoBarHelper$openSchema$1
                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public String getSource() {
                        return "feed";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public boolean isAddMask() {
                        ClientParamsConfig clientParamsConfigLIZ2 = ReadingBarDataHelperKt.LIZ(barInfo);
                        if (clientParamsConfigLIZ2 != null) {
                            return Intrinsics.areEqual(clientParamsConfigLIZ2.LIZJ(), Boolean.FALSE);
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public void onPanelClose() {
                        ClientParamsConfig clientParamsConfigLIZ2 = ReadingBarDataHelperKt.LIZ(barInfo);
                        if (clientParamsConfigLIZ2 != null && Intrinsics.areEqual(clientParamsConfigLIZ2.isVideoPause(), Boolean.TRUE) && !((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public void onPanelShow() {
                        ClientParamsConfig clientParamsConfigLIZ2 = ReadingBarDataHelperKt.LIZ(barInfo);
                        if (clientParamsConfigLIZ2 != null && Intrinsics.areEqual(clientParamsConfigLIZ2.isVideoPause(), Boolean.TRUE) && ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.helper.IArticleHalfScreenPanelCallback
                    public void onShowHeightPercentChange(float f) {
                        ClientParamsConfig clientParamsConfigLIZ2 = ReadingBarDataHelperKt.LIZ(barInfo);
                        if (clientParamsConfigLIZ2 != null && Intrinsics.areEqual(clientParamsConfigLIZ2.isVideoPause(), Boolean.TRUE)) {
                            return;
                        }
                        if (f == 1.0f) {
                            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                            }
                        } else {
                            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                                return;
                            }
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        }
                    }
                });
                smartRouteBuildRoute.open();
                return;
            }
            SmartRouter.buildRoute(context, String.valueOf(barInfo.schema)).open();
            return;
        }
        if (!LJ(barInfo) && !LJFF(barInfo)) {
            SmartRouter.buildRoute(context, String.valueOf(barInfo.schema)).open();
            return;
        }
        String str3 = barInfo.schema;
        if (str3 != null && StringsKt__StringsJVMKt.startsWith$default(str3, "aweme://webview", false, 2, null)) {
            SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), LJIIIZ(str3)).open();
            return;
        }
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.position("related_reading");
        String aid = videoItemParams.getAweme().getAid();
        String str4 = "";
        if (aid == null) {
            aid = "";
        }
        builder.groupId(aid);
        if (C1975207hj.LIZ(videoItemParams.getAweme())) {
            str = MicroConstants.Scene.AD_FEED;
        } else {
            str = MicroConstants.Scene.HOME_PAGE_BAR;
        }
        builder.scene(str);
        ExtraParams extraParamsBuild = builder.build();
        String str5 = barInfo.schema;
        if (str5 == null) {
            return;
        }
        Aweme aweme2 = videoItemParams.getAweme();
        SchemaInfo.Builder builder2 = new SchemaInfo.Builder(str5);
        String requestId = aweme2.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        builder2.bdpLogField("impr_id", requestId);
        String authorUid = aweme2.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
        builder2.bdpLogField("author_id", authorUid);
        Intrinsics.checkNotNull(aweme2);
        int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(aweme2);
        if (iLJIIIZ != 1) {
            if (iLJIIIZ != 2) {
                str2 = "natural";
            } else {
                str2 = "effective_ad";
            }
        } else {
            str2 = "dou_plus";
        }
        builder2.bdpLogField("is_ad_channel", str2);
        builder2.bdpLogField("entrance_form", UGCMonitor.TYPE_VIDEO);
        String eventType = videoItemParams.getEventType();
        if (eventType != null) {
            str4 = eventType;
        }
        builder2.bdpLogField("enter_from_merge", str4);
        builder2.bdpLogField("enter_position", "bottom_related_link");
        builder2.bdpLogField("timestamp", String.valueOf(System.currentTimeMillis()));
        SchemaInfo schemaInfoBuild = builder2.build();
        if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
            str5 = schema;
        }
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        service.openMiniApp(currentActivity, str5, extraParamsBuild);
    }
}
