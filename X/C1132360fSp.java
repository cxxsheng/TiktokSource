package X;

import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.IProxySchemaService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.ability.GoldService;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$ClickLandingType;
import com.ss.android.ugc.pendant.normalize.NormalizedConstants$PendantClickArea;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.normalize.component.INormalizedNetApi;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS153S1200000_25;
import kotlin.jvm.internal.ALambdaS42S2100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132360fSp {
    public static boolean LIZIZ() {
        C1132990fTq c1132990fTqLLLZI;
        C1133000fTr c1133000fTrLJ;
        InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
        String strLIZIZ = null;
        if (interfaceC1132230fSc != null && (c1132990fTqLLLZI = interfaceC1132230fSc.LLLZI()) != null && (c1133000fTrLJ = c1132990fTqLLLZI.LJ()) != null) {
            strLIZIZ = c1133000fTrLJ.LIZIZ();
        }
        if (!Intrinsics.areEqual(strLIZIZ, "playlet_auto_award") && !Intrinsics.areEqual(strLIZIZ, "playlet_not_award") && !Intrinsics.areEqual(strLIZIZ, "playlet_hand_award")) {
            return false;
        }
        return true;
    }

    public static Map LJ(String str) {
        String asString;
        boolean z;
        if (str == null || Intrinsics.areEqual(str, "")) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(str, JsonObject.class);
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str2 : setKeySet) {
                JsonElement jsonElement = jsonObject.get(str2);
                if (jsonElement != null) {
                    asString = jsonElement.getAsString();
                } else {
                    asString = null;
                }
                boolean z2 = false;
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    if (asString == null || asString.length() == 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        linkedHashMap.put(str2, asString);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.nor3.com3.cli4", "str8ma", "java/lang/Throwable", ProfileManager.VERSION);
            C779860Ubl.LIZIZ("ClickJumpHandler", "str2Map, e=" + th);
        }
        return linkedHashMap;
    }

    public static void LJFF(C1133120fU3 c1133120fU3) throws JSONException, UnsupportedEncodingException {
        LinkedHashMap linkedHashMap;
        String strReplaceSchema;
        IProxySchemaService iProxySchemaServiceLIZ;
        String asString;
        C779860Ubl.LIZ("ClickJumpHandler", "useRealUrlJumpToTaskPage");
        String strLIZJ = c1133120fU3.LIZJ();
        if (strLIZJ != null && !Intrinsics.areEqual(strLIZJ, "")) {
            linkedHashMap = new LinkedHashMap();
            try {
                JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(strLIZJ, JsonObject.class);
                Set<String> setKeySet = jsonObject.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                for (String str : setKeySet) {
                    JsonElement jsonElement = jsonObject.get(str);
                    if (jsonElement != null) {
                        asString = jsonElement.getAsString();
                    } else {
                        asString = null;
                    }
                    if (str != null && str.length() != 0 && asString != null && asString.length() != 0) {
                        linkedHashMap.put(str, asString);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pen.nor3.com3.cli4", "str8mut1ma", "java/lang/Throwable", ProfileManager.VERSION);
                C779860Ubl.LIZIZ("ClickJumpHandler", "str2Map, e=" + th);
            }
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        C1133120fU3 c1133120fU3LIZ = C1133120fU3.LIZ(c1133120fU3);
        if (c1133120fU3.LIZLLL() != null && (iProxySchemaServiceLIZ = ProxySchemaDummyServiceImpl.LIZ()) != null) {
            String strLIZLLL = c1133120fU3.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL);
            String strReplaceSchema2 = iProxySchemaServiceLIZ.replaceSchema(strLIZLLL);
            if (strReplaceSchema2 != null) {
                c1133120fU3LIZ.LJI(strReplaceSchema2);
            }
        }
        String floatPendantUrl = GoldBoosterDowngradeImpl.LIZ().getFloatPendantUrl();
        if (StringExtKt.isNotNullOrEmpty(floatPendantUrl) && StringsKt__StringsKt.contains$default((CharSequence) floatPendantUrl, (CharSequence) "half_screen", false, 2, (Object) null)) {
            IProxySchemaService iProxySchemaServiceLIZ2 = ProxySchemaDummyServiceImpl.LIZ();
            if (iProxySchemaServiceLIZ2 != null && (strReplaceSchema = iProxySchemaServiceLIZ2.replaceSchema(floatPendantUrl)) != null) {
                floatPendantUrl = strReplaceSchema;
            }
            c1133120fU3LIZ.LJI(floatPendantUrl);
            if (PlayletIncentiveComponent.f14060m) {
                linkedHashMap.put("feed_video_type", "playlet");
            }
        }
        C1134430fWA.LIZ.getClass();
        String strLIZLLL2 = C1134430fWA.LIZLLL();
        if (strLIZLLL2 != null) {
            String strLIZ = C1134430fWA.LIZ();
            JSONObject jSONObject = new JSONObject(strLIZLLL2);
            jSONObject.put("biz_param", strLIZ);
            String strEncode = URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "UTF-8");
            Intrinsics.checkNotNull(strEncode);
            linkedHashMap.put("forward_server", strEncode);
        }
        LIZLLL("playlet", linkedHashMap, c1133120fU3LIZ);
    }

    public static void LIZJ(View view, C1133120fU3 c1133120fU3) {
        Context currentActivity;
        String strLIZLLL;
        String string;
        C779860Ubl.LIZ("ClickJumpHandler", "jumpOpenPopup");
        if (view == null || (currentActivity = view.getContext()) == null) {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (c1133120fU3 != null && (strLIZLLL = c1133120fU3.LIZLLL()) != null) {
            Uri uri = Uri.parse(strLIZLLL);
            C1134430fWA.LIZ.getClass();
            Map mapLIZIZ = C1134430fWA.LIZIZ();
            if (mapLIZIZ != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("mob_extra", new JSONObject(mapLIZIZ));
                    string = uri.buildUpon().appendQueryParameter("initial_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.pen.nor3.com3.cli4", "juoppop", "java/lang/Throwable", ProfileManager.VERSION);
                    C779860Ubl.LIZIZ("ClickJumpHandler", th.getMessage());
                }
            } else {
                string = null;
            }
            C1134430fWA.LIZ.getClass();
            String strLIZLLL2 = C1134430fWA.LIZLLL();
            if (strLIZLLL2 != null) {
                try {
                    string = uri.buildUpon().appendQueryParameter("playlet_id", JSONObjectProtectorUtils.getString(new JSONObject(strLIZLLL2), "playlet_id")).build().toString();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.pen.nor3.com3.cli4", "juoppop", "java/lang/Throwable", ProfileManager.VERSION);
                    C779860Ubl.LIZIZ("ClickJumpHandler", th2.getMessage());
                }
            }
            if (string == null) {
                string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            if (currentActivity != null && string.length() != 0) {
                try {
                    Uri.parse(string);
                    SmartRouter.buildRoute(currentActivity, string).open();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.pen.nor3.com3.cli4", "opscuserou1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
            }
        }
    }

    public static void LIZLLL(String str, Map map, C1133120fU3 c1133120fU3) {
        boolean z;
        String enterFrom;
        InterfaceC1131890fS4 interfaceC1131890fS4;
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) GoldPendantService.INSTANCE.query(InterfaceC1128920fNH.class);
            if (interfaceC1126420fJF == null || (enterFrom = interfaceC1126420fJF.getEnterFrom()) == null) {
                enterFrom = "";
            }
        } else {
            enterFrom = str;
        }
        if (AccountProxyService.userService().isLogin() || ((iGoldBoosterServiceLIZ != null && iGoldBoosterServiceLIZ.isUnLoginActive()) || ((interfaceC1131890fS4 = (InterfaceC1131890fS4) GoldPendantService.INSTANCE.query(InterfaceC1131890fS4.class)) != null && interfaceC1131890fS4.LLIIL()))) {
            if (FloatViewActiveStatusManager.a.LJJIJL()) {
                if (iGoldBoosterServiceLIZ != null) {
                    iGoldBoosterServiceLIZ.jumpToTaskPage(str, map, c1133120fU3);
                    return;
                }
                return;
            }
            UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
            UGAllLinksManager.ID id = UGAllLinksManager.ID.DYLITE_PENDANT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("抖极挂件处于老的非激活状态,enterFrom=");
            sb.append(enterFrom);
            String strRelease = StringBuilderCache.release(sb);
            uGAllLinksManager.getClass();
            UGAllLinksManager.LJI(id, strRelease);
            FloatViewActiveStatusManager.LIZLLL(true, false);
            C1138670fd0 c1138670fd0 = C1138670fd0.LIZ;
            String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams("/luckycat/aweme/v1/widget/activation/process_bar", true);
            Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
            c1138670fd0.activeProgressBar(strAddCommonParams);
            return;
        }
        UGAllLinksManager uGAllLinksManager2 = UGAllLinksManager.INSTANCE;
        UGAllLinksManager.ID id2 = UGAllLinksManager.ID.DYLITE_PENDANT;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("用户未登录,enterFrom=");
        sb2.append(enterFrom);
        String strRelease2 = StringBuilderCache.release(sb2);
        uGAllLinksManager2.getClass();
        UGAllLinksManager.LJI(id2, strRelease2);
        AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), "", "red_packet_page", new Bundle(), new AccountProxyService.OnLoginCallback() { // from class: X.0fSr
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
            }
        });
    }

    public final void LIZ(View view, C1133120fU3 c1133120fU3, NormalizedConstants$PendantClickArea clickArea, String clickEnterFrom) {
        String strLJ;
        InterfaceC1132130fSS interfaceC1132130fSS;
        Context currentActivity;
        String str;
        InterfaceC1132390fSs interfaceC1132390fSs;
        JSONObject jSONObject;
        Context currentActivity2;
        IAdsUriJumperService iAdsUriJumperServiceLIZ;
        C1132990fTq c1132990fTqLLLZI;
        C1132950fTm c1132950fTmLJI;
        C1133120fU3 c1133120fU3LIZLLL;
        C1133010fTs c1133010fTsLJI;
        C1133120fU3 c1133120fU3LIZ;
        Intrinsics.checkNotNullParameter(clickEnterFrom, "clickEnterFrom");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleClick, clickEvent=");
        sb.append(c1133120fU3);
        ALog.i("ClickJumpHandler", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("playletIncentiveBlock, PlayletIncentiveNetHelper.isInPlayletIncentive.get()=");
        C1134430fWA.LIZ.getClass();
        AtomicBoolean atomicBoolean = C1134430fWA.LJIILLIIL;
        sb2.append(atomicBoolean.get());
        sb2.append(", PlayletIncentiveAb.OPEN=true, isShowPlayletPendant()=");
        sb2.append(LIZIZ());
        C779860Ubl.LIZ("ClickJumpHandler", StringBuilderCache.release(sb2));
        if (atomicBoolean.get() && LIZIZ()) {
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc != null && (c1132990fTqLLLZI = interfaceC1132230fSc.LLLZI()) != null) {
                int i = C1127100fKL.LIZ[clickArea.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("handleClick, clickArea=");
                        sb3.append(clickArea);
                        C779860Ubl.LIZIZ("ClickJumpHandler", StringBuilderCache.release(sb3));
                        return;
                    }
                    C1132970fTo c1132970fToLJFF = c1132990fTqLLLZI.LJFF();
                    if (c1132970fToLJFF == null || (c1133010fTsLJI = c1132970fToLJFF.LJI()) == null || (c1133120fU3LIZ = c1133010fTsLJI.LIZ()) == null) {
                        return;
                    }
                    String strLJ2 = c1133120fU3LIZ.LJ();
                    if (Intrinsics.areEqual(strLJ2, NormalizedConstants$ClickLandingType.TASK_PAGE.getType())) {
                        LJFF(c1133120fU3LIZ);
                        return;
                    }
                    if (Intrinsics.areEqual(strLJ2, NormalizedConstants$ClickLandingType.POPUP.getType())) {
                        LIZJ(view, c1133120fU3);
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("handleClick, extendClickEvent.landingType=");
                    sb4.append(c1133120fU3LIZ.LJ());
                    C779860Ubl.LIZIZ("ClickJumpHandler", StringBuilderCache.release(sb4));
                    return;
                }
                C1132980fTp c1132980fTpLIZJ = c1132990fTqLLLZI.LIZJ();
                if (c1132980fTpLIZJ == null || (c1132950fTmLJI = c1132980fTpLIZJ.LJI()) == null || (c1133120fU3LIZLLL = c1132950fTmLJI.LIZLLL()) == null) {
                    return;
                }
                String strLJ3 = c1133120fU3LIZLLL.LJ();
                if (Intrinsics.areEqual(strLJ3, NormalizedConstants$ClickLandingType.TASK_PAGE.getType())) {
                    LJFF(c1133120fU3LIZLLL);
                    return;
                }
                if (Intrinsics.areEqual(strLJ3, NormalizedConstants$ClickLandingType.POPUP.getType())) {
                    LIZJ(view, c1133120fU3);
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("handleClick, capsuleClickEvent.landingType=");
                sb5.append(c1133120fU3LIZLLL.LJ());
                C779860Ubl.LIZIZ("ClickJumpHandler", StringBuilderCache.release(sb5));
                return;
            }
            return;
        }
        if (c1133120fU3 != null) {
            strLJ = c1133120fU3.LJ();
        } else {
            strLJ = null;
        }
        if (Intrinsics.areEqual(strLJ, NormalizedConstants$ClickLandingType.DETAIL.getType())) {
            String redirectSchema = C1157360g79.LIZ().getRedirectSchema(c1133120fU3.LIZLLL());
            if (view == null || (currentActivity2 = view.getContext()) == null) {
                currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
            }
            if (redirectSchema != null && redirectSchema.length() != 0 && currentActivity2 != null && (iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ()) != null) {
                iAdsUriJumperServiceLIZ.startAdsAppActivity(currentActivity2, redirectSchema, null);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(strLJ, NormalizedConstants$ClickLandingType.ANCHOR_TASK_PAGE.getType())) {
            InterfaceC1132390fSs interfaceC1132390fSs2 = (InterfaceC1132390fSs) GoldService.INSTANCE.query(InterfaceC1132390fSs.class);
            if (interfaceC1132390fSs2 != null) {
                String strLIZJ = c1133120fU3.LIZJ();
                if (strLIZJ != null && !Intrinsics.areEqual(strLIZJ, "")) {
                    try {
                        jSONObject = new JSONObject(strLIZJ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.pen.nor3.com3.cli4", "str8json", "java/lang/Throwable", ProfileManager.VERSION);
                        C779860Ubl.LIZIZ("ClickJumpHandler", "str2JSON: parse json, e=" + th);
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                interfaceC1132390fSs2.sendEvent("scroll_to", jSONObject);
            }
            LIZLLL(clickEnterFrom, LJ(c1133120fU3.LIZJ()), null);
            return;
        }
        if (Intrinsics.areEqual(strLJ, NormalizedConstants$ClickLandingType.NET_REQUEST.getType())) {
            String url = c1133120fU3.LIZLLL();
            if (url == null || url.length() == 0) {
                return;
            }
            INormalizedNetApi iNormalizedNetApi = C943430aY6.LIZ;
            String strLIZJ2 = c1133120fU3.LIZJ();
            AFLambdaS383S0000000_25 aFLambdaS383S0000000_25 = AFLambdaS383S0000000_25.get$arr$(640);
            Intrinsics.checkNotNullParameter(url, "url");
            AtomicBoolean atomicBoolean2 = C943430aY6.LIZIZ;
            if (atomicBoolean2.get()) {
                ALog.i("NormalizedNet", "request is called, is requesting.");
                return;
            } else {
                atomicBoolean2.set(true);
                C943430aY6.LIZ.doPost(url, C943430aY6.LIZ(strLIZJ2)).throttleFirst(1L, TimeUnit.SECONDS).flatMap(new AFunctionS458S0100000_25(new ALambdaS42S2100000_25(url, strLIZJ2, (String) aFLambdaS383S0000000_25, (Function1<? super C1139710feg<C1132990fTq>, Unit>) 6), 21)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(aFLambdaS383S0000000_25, (Function1<? super RemoteViews, Unit>) 301), BalanceExecutionNormalLow.ID), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(aFLambdaS383S0000000_25, (Function1<? super RemoteViews, Unit>) 302), BalanceExecutionNormalLow.ID));
                return;
            }
        }
        if (Intrinsics.areEqual(strLJ, NormalizedConstants$ClickLandingType.NONE.getType())) {
            return;
        }
        if (Intrinsics.areEqual(strLJ, NormalizedConstants$ClickLandingType.TASK_PAGE.getType())) {
            Map mapLJ = LJ(c1133120fU3.LIZJ());
            LIZLLL(clickEnterFrom, mapLJ, c1133120fU3);
            if (mapLJ == null || (str = (String) ((LinkedHashMap) mapLJ).get("need_warm_enter_task_page")) == null || Integer.parseInt(str) != 1 || (interfaceC1132390fSs = (InterfaceC1132390fSs) GoldService.INSTANCE.query(InterfaceC1132390fSs.class)) == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            LinkedHashMap linkedHashMap = (LinkedHashMap) mapLJ;
            jSONObject2.put("enter_from", linkedHashMap.get("enter_from"));
            String strLIZLLL = c1133120fU3.LIZLLL();
            String str2 = (String) linkedHashMap.get("enter_from");
            if (strLIZLLL != null && str2 != null) {
                Uri.Builder builderBuildUpon = Uri.parse(strLIZLLL).buildUpon();
                builderBuildUpon.appendQueryParameter("enter_from", str2);
                strLIZLLL = builderBuildUpon.build().toString();
            }
            jSONObject2.put("schema", strLIZLLL);
            interfaceC1132390fSs.sendEvent("task_page_warm_enter_v2", jSONObject2);
            return;
        }
        if (Intrinsics.areEqual(strLJ, NormalizedConstants$ClickLandingType.TASK_PAGE_AFTER_LOGIN.getType())) {
            final ALambdaS153S1200000_25 aLambdaS153S1200000_25 = new ALambdaS153S1200000_25(this, clickEnterFrom, c1133120fU3, 13);
            if (AccountProxyService.userService().isLogin()) {
                aLambdaS153S1200000_25.invoke();
                return;
            } else {
                AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), "", "red_packet_page", new Bundle(), new AccountProxyService.OnLoginCallback() { // from class: X.0JXp
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle) {
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        aLambdaS153S1200000_25.invoke();
                    }
                });
                return;
            }
        }
        if (Intrinsics.areEqual(strLJ, NormalizedConstants$ClickLandingType.POPUP.getType())) {
            String strLIZLLL2 = c1133120fU3.LIZLLL();
            if (view == null || (currentActivity = view.getContext()) == null) {
                currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            }
            SmartRouter.buildRoute(currentActivity, strLIZLLL2).open();
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (FloatViewActiveStatusManager.a.LJJIJL() && (interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class)) != null && interfaceC1132130fSS.LLIIIZ() && EnhanceVideoInfoManager.LIZJ() && AccountProxyService.userService().isLogin()) {
            linkedHashMap2.put("feed_video_type", "playlet");
        }
        LIZLLL(clickEnterFrom, linkedHashMap2, null);
    }
}
