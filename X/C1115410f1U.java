package X;

import Y.ADListenerS711S0100000_25;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.bargain.BargainStartupShowDialog;
import com.bytedance.android.ug.legacy.material.MaterialSchemaLauncher;
import com.bytedance.android.ug.legacy.material.model.MaterialSchemaConfigManager;
import com.bytedance.android.ug.legacy.material.normal.MaterialNormalizePopup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignPendantAndDialogManager;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.main.manager.NetChangedTrigger;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115410f1U extends AbstractC1022380cbR {
    public static boolean c;
    public static C1115450f1Y d;
    public final Trigger a;
    public static final C1115560f1j b = new Object() { // from class: X.0f1j
    };
    public static final List<Trigger> e = CollectionsKt__CollectionsKt.listOf((Object[]) new Trigger[]{EnterHomeTrigger.LIZ, AppForegroundTrigger.LIZ, NetChangedTrigger.LIZ});

    public C1115410f1U(Trigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.a = trigger;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CrashlyticsWrapper.log(3, "MaterialStartupDialog", "runAsyncTask requestPopupConfig START");
        SystemClock.elapsedRealtime();
        C1115450f1Y c1115450f1Y = MaterialSchemaConfigManager.LIZ;
        MaterialSchemaConfigManager.LIZIZ(MaterialSchemaConfigManager.RequestMode.PREFER_CACHE, new InterfaceC1115620f1p<C1115450f1Y>() { // from class: X.0f1W
            /* JADX WARN: Removed duplicated region for block: B:31:0x005f A[PHI: r6 r12
              0x005f: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String), (r6v4 java.lang.String) binds: [B:60:0x00ae, B:28:0x0057, B:30:0x005d] A[DONT_GENERATE, DONT_INLINE]
              0x005f: PHI (r12v1 int) = (r12v0 int), (r12v3 int), (r12v3 int) binds: [B:60:0x00ae, B:28:0x0057, B:30:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
            @Override // X.InterfaceC1115620f1p
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(java.lang.Object r16) {
                /*
                    Method dump skipped, instructions count: 410
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1115430f1W.onResult(java.lang.Object):void");
            }
        }, new InterfaceC1115610f1o<C1115450f1Y>() { // from class: X.0f1h
            @Override // X.InterfaceC1115610f1o
            public final C1115450f1Y LIZ(C1115450f1Y input) {
                Intrinsics.checkNotNullParameter(input, "input");
                return input;
            }
        }, 30000L, 16);
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Aweme awemeAl1 = C2002107m4.al1(C808500Vgr.LIZ(context));
        if (awemeAl1 == null) {
            CrashlyticsWrapper.log(4, "MaterialStartupDialog", "currentAweme is null");
            return true;
        }
        if (C1677560teB.LIZ(awemeAl1)) {
            CrashlyticsWrapper.log(4, "MaterialStartupDialog", "currentAweme is anti addiction");
            LJI(111, "anti addiction");
            return false;
        }
        Keva keva = C1109640esB.LIZ;
        User author = awemeAl1.getAuthor();
        if (author != null && author.isGovMediaVip()) {
            CrashlyticsWrapper.log(4, "MaterialStartupDialog", "currentAweme is government media");
            LJI(112, "gov media");
            return false;
        }
        AwemeCommerceStruct commerceVideoAuthInfo = awemeAl1.getCommerceVideoAuthInfo();
        if (commerceVideoAuthInfo != null && commerceVideoAuthInfo.isAvoidGlobalPendant()) {
            CrashlyticsWrapper.log(4, "MaterialStartupDialog", "currentAweme is leader media");
            LJI(113, "leader video");
            return false;
        }
        if (awemeAl1.isAd() && (!CommonAdDataBaseUtils.LJJJJL(awemeAl1) || CommonAdDataBaseUtils.LJJJJLI(awemeAl1))) {
            CrashlyticsWrapper.log(4, "MaterialStartupDialog", "currentAweme is advertising media");
            LJI(114, "ad video");
            return false;
        }
        if (awemeAl1.getAwemeActivity() != null) {
            AwemeActivity awemeActivity = awemeAl1.getAwemeActivity();
            Intrinsics.checkNotNull(awemeActivity);
            if (!TextUtils.isEmpty(awemeActivity.getActivityId())) {
                CrashlyticsWrapper.log(4, "MaterialStartupDialog", "currentAweme is interact video");
                LJI(115, "interact video");
                return false;
            }
        }
        CrashlyticsWrapper.log(4, "MaterialStartupDialog", "canShowByAppEnvironment method call");
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!c && !C1109640esB.LIZ.getBoolean("KEVA_KEY_HAS_POP_VIEW_SHOWN", false)) {
            MaterialSchemaLauncher.LIZ.getClass();
            if (!((Boolean) MaterialSchemaLauncher.LIZIZ.getValue()).booleanValue()) {
                CrashlyticsWrapper.log(4, "MaterialStartupDialog", "canShowBySync RETURN false. not first launch");
                LJI(102, "not first launch");
                return false;
            }
            if (MaterialSchemaLauncher.LIZ()) {
                CrashlyticsWrapper.log(4, "MaterialStartupDialog", "canShowBySync RETURN false. material schema has launched");
                LJI(103, "has launched");
                return false;
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                CrashlyticsWrapper.log(4, "MaterialStartupDialog", "canShowBySync RETURN false. teenMode is ON");
                LJI(104, "teen mode");
                return false;
            }
            ICampaignPendantAndDialogService iCampaignPendantAndDialogServiceLIZIZ = CampaignPendantAndDialogManager.LIZIZ();
            if (iCampaignPendantAndDialogServiceLIZIZ != null && iCampaignPendantAndDialogServiceLIZIZ.LIZ()) {
                CrashlyticsWrapper.log(3, "MaterialStartupDialog", "canShowBySync method call");
                return true;
            }
            CrashlyticsWrapper.log(4, "MaterialStartupDialog", "canShowBySync RETURN false. guestMode is ON");
            LJI(105, "guest mode");
            return false;
        }
        CrashlyticsWrapper.log(4, "MaterialStartupDialog", "canShowBySync RETURN false. dialog has showed");
        LJI(101, "has shown");
        return false;
    }

    public final void LJFF(String clickType, Map<String, String> map) {
        HashMap<? extends String, ? extends String> map2 = new HashMap<>(map.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            Intrinsics.checkNotNull(value);
            if (value.length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        map2.putAll(linkedHashMap);
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        eventMapBuilderNewBuilder.appendParam(map2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("material_popup_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "statPopupClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public final void LJI(int i, String errorMsg) {
        Object objCreateFailure;
        C1115450f1Y c1115450f1Y = d;
        if (c1115450f1Y == null) {
            C1115450f1Y c1115450f1Y2 = MaterialSchemaConfigManager.LIZ;
            c1115450f1Y = MaterialSchemaConfigManager.LIZ;
            if (c1115450f1Y == null) {
                return;
            }
        }
        if (!c) {
            try {
                objCreateFailure = new Gson().toJson(c1115450f1Y);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.mat.mat9", "mobOnFailed", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                str = "";
            }
            String simpleName = this.a.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("trigger", simpleName);
            eventMapBuilderNewBuilder.appendParam("response_data", str);
            eventMapBuilderNewBuilder.appendParam("error_code", i);
            eventMapBuilderNewBuilder.appendParam("error_msg", errorMsg);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("material_popup_failed", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "statPopupFailed", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
        }
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        C810860Vkf c810860VkfLIZLLL;
        Map<String, String> mapEmptyMap;
        C967710bBG c967710bBGLIZJ;
        String strLIZIZ;
        C1115500f1d c1115500f1dLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C1112220ewL c1112220ewL = C1112220ewL.e;
        if (c1112220ewL.d < ABManager.getInstance().getIntValue(false, "material_schema_dialog_show_feed_counts_configuration", 31744, 0)) {
            LJI(116, "feed counts not enough");
            wrapper.LIZJ();
            return;
        }
        MaterialSchemaLauncher.LIZ.getClass();
        if (MaterialSchemaLauncher.LIZ()) {
            CrashlyticsWrapper.log(5, "MaterialStartupDialog", "showPopView REJECTED. material schema has launched");
            LJI(117, "has launched 3");
            wrapper.LIZJ();
            return;
        }
        try {
            C1115450f1Y c1115450f1Y = d;
            Integer numLIZ = null;
            if (c1115450f1Y != null && (c1115500f1dLIZ = c1115450f1Y.LIZ()) != null) {
                numLIZ = c1115500f1dLIZ.LIZ();
            }
            if (numLIZ != null && numLIZ.intValue() == 4) {
                FragmentActivity fragmentActivityLIZ = C808500Vgr.LIZ(context);
                C1115450f1Y c1115450f1Y2 = d;
                if (c1115450f1Y2 != null && (c967710bBGLIZJ = c1115450f1Y2.LIZJ()) != null && (strLIZIZ = c967710bBGLIZJ.LIZIZ()) != null && strLIZIZ.length() != 0) {
                    if (C2269181Dl3.LIZ(fragmentActivityLIZ).LIZIZ(strLIZIZ, new InterfaceC2269191Dl4() { // from class: X.0f1i
                        @Override // X.InterfaceC2269191Dl4
                        public final void LIZ() {
                            wrapper.LIZIZ();
                        }
                    })) {
                        wrapper.LJ();
                    } else {
                        LJI(119, "lynx popup failed");
                        wrapper.LIZJ();
                        return;
                    }
                } else {
                    LJI(118, "lynx scheme empty");
                    wrapper.LIZJ();
                    return;
                }
            } else {
                C1115450f1Y c1115450f1Y3 = d;
                if (c1115450f1Y3 != null && (c810860VkfLIZLLL = c1115450f1Y3.LIZLLL()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show, success. ");
                    sb.append(c810860VkfLIZLLL);
                    CrashlyticsWrapper.log(3, "MaterialStartupDialog", StringBuilderCache.release(sb));
                    if (!C808500Vgr.LIZ(context).isFinishing()) {
                        String str = "";
                        if (numLIZ != null) {
                            if (numLIZ.intValue() == 3) {
                                String strLJIIIIZZ = c810860VkfLIZLLL.LJIIIIZZ();
                                if (strLJIIIIZZ == null) {
                                    strLJIIIIZZ = "";
                                }
                                String strLJII = c810860VkfLIZLLL.LJII();
                                if (strLJII == null) {
                                    strLJII = "";
                                }
                                String strLIZJ = c810860VkfLIZLLL.LIZJ();
                                if (strLIZJ == null) {
                                    strLIZJ = "";
                                }
                                String strLIZ = c810860VkfLIZLLL.LIZ();
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                String strLIZIZ2 = c810860VkfLIZLLL.LIZIZ();
                                if (strLIZIZ2 != null) {
                                    str = strLIZIZ2;
                                }
                                C1109050erE c1109050erE = new C1109050erE(str, strLIZJ, strLJII, strLIZ, strLJIIIIZZ, c810860VkfLIZLLL.LJI(), c810860VkfLIZLLL.LJFF(), "", Boolean.FALSE);
                                FragmentActivity fragmentActivityLIZ2 = C808500Vgr.LIZ(context);
                                C1115450f1Y c1115450f1Y4 = d;
                                if (c1115450f1Y4 == null || (mapEmptyMap = c1115450f1Y4.LIZIZ()) == null) {
                                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                }
                                LJIIIZ(fragmentActivityLIZ2, c1109050erE, mapEmptyMap, wrapper);
                            } else if (numLIZ.intValue() == 5) {
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if (currentActivity == null) {
                                    currentActivity = ActivityStack.getTopActivity();
                                }
                                if (currentActivity != null) {
                                    String str2 = wrapper.LIZIZ;
                                    if (str2 != null) {
                                        str = str2;
                                    }
                                    new MaterialNormalizePopup(str, "laxin", currentActivity, c810860VkfLIZLLL, new ALambdaS856S0100000_25(wrapper, 24), new ALambdaS856S0100000_25(wrapper, 25), new ALambdaS856S0100000_25(wrapper, 26));
                                }
                            }
                        }
                    } else {
                        LJI(BuildConfig.VERSION_CODE, "native context empty");
                        wrapper.LIZJ();
                        return;
                    }
                } else {
                    LJI(120, "native popup info null");
                    wrapper.LIZJ();
                    return;
                }
            }
            c = true;
            C1109640esB.LIZ.storeBoolean("KEVA_KEY_HAS_POP_VIEW_SHOWN", true);
            c1112220ewL.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.mat.mat9", "spop1v", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception ");
            sb2.append(th.getMessage());
            LJI(122, StringBuilderCache.release(sb2));
            wrapper.LIZJ();
        }
    }

    public final void LJIIIIZZ(int i, int i2, boolean z) {
        Map<String, String> mapEmptyMap;
        MaterialSchemaLauncher.LIZ.getClass();
        if (MaterialSchemaLauncher.LIZ()) {
            CrashlyticsWrapper.log(5, "MaterialStartupDialog", "onAsyncTaskFinish intercepted because schema has launched");
            LJI(110, "has launched 2");
            C549160LYx.LIZ(this, false);
            return;
        }
        C1115450f1Y c1115450f1Y = d;
        if (c1115450f1Y == null || (mapEmptyMap = c1115450f1Y.LIZIZ()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        PopViewState popViewState = getStateWrapper().LIZ;
        Intrinsics.checkNotNullParameter(popViewState, "<this>");
        if (popViewState == PopViewState.ON_FAILED) {
            CrashlyticsWrapper.log(5, "MaterialStartupDialog", "onAsyncTaskFinish task has timeout. waiting for next trigger");
            LJII(-11, i, mapEmptyMap);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAsyncTaskFinish success:{");
            sb.append(z);
            sb.append('}');
            CrashlyticsWrapper.log(4, "MaterialStartupDialog", StringBuilderCache.release(sb));
            LJII(i2, i, mapEmptyMap);
        }
        C549160LYx.LIZ(this, z);
    }

    public static void LJII(int i, int i2, Map map) {
        Object next;
        String str;
        MaterialSchemaLauncher.LIZ.getClass();
        boolean z = MaterialSchemaLauncher.LIZLLL;
        int i3 = 1;
        if (!z) {
            if (!z) {
                i3 = 0;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        Iterator<T> it = e.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (PopViewManager.LJIIIZ((Trigger) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof AppForegroundTrigger) {
            str = "app_foreground_trigger";
        } else if (next instanceof EnterHomeTrigger) {
            str = "enter_home_trigger";
        } else if (next instanceof NetChangedTrigger) {
            str = "net_changed_trigger";
        } else {
            str = "";
        }
        HashMap<? extends String, ? extends String> map2 = new HashMap<>(map.size());
        map2.putAll(map);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("rst_code", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("app_bg_ever", i3);
        eventMapBuilderNewBuilder.appendParam("trigger_scene", str);
        eventMapBuilderNewBuilder.appendParam("launch_mode", i2);
        eventMapBuilderNewBuilder.appendParam(map2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("material_popup_init", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "statPopupInit", "(ILjava/lang/String;ILjava/lang/String;ILjava/util/HashMap;)V", "0");
    }

    public final void LJIIIZ(final FragmentActivity fragmentActivity, C1109050erE dialogData, final Map map, final C856600XcF c856600XcF) {
        InterfaceC1109080erH interfaceC1109080erH;
        try {
            C1109040erD c1109040erD = new C1109040erD(fragmentActivity);
            Intrinsics.checkNotNullParameter(dialogData, "dialogData");
            c1109040erD.LIZIZ = dialogData;
            c1109040erD.LIZLLL = dialogData.LJI();
            String url = dialogData.LJFF();
            Intrinsics.checkNotNullParameter(url, "url");
            c1109040erD.LIZJ = url;
            c1109040erD.LJ = c1109040erD.LIZ(R.color.__res_0x7f060183);
            c1109040erD.LJIIJJI = c1109040erD.LIZ(R.color.BGReverse);
            String titleText = dialogData.LJIIIIZZ();
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            c1109040erD.LJI = titleText;
            c1109040erD.LJFF = c1109040erD.LIZ(R.color.TextReverse);
            String subTitleText = dialogData.LIZJ();
            Intrinsics.checkNotNullParameter(subTitleText, "subTitleText");
            c1109040erD.LJIIIIZZ = subTitleText;
            c1109040erD.LJII = c1109040erD.LIZ(R.color.TextReverse2);
            c1109040erD.LJIIZILJ = new InterfaceC1109120erL() { // from class: X.0f1e
                @Override // X.InterfaceC1109120erL
                public final void LIZ(String scheme, Long l, boolean z) {
                    Intrinsics.checkNotNullParameter(scheme, "scheme");
                    C1115460f1Z.LIZ(scheme, l, z);
                }
            };
            String text = dialogData.LIZIZ();
            InterfaceC1361705Em interfaceC1361705Em = new InterfaceC1361705Em() { // from class: X.0f1a
                @Override // X.InterfaceC1361705Em
                public final void LIZ(View v, String str) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    CrashlyticsWrapper.log(3, "MaterialStartupDialog", "onDialogClick");
                    if (str != null) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, str);
                        smartRouteBuildRoute.withCallback(new C1109110erK(str, new InterfaceC1109120erL() { // from class: X.0f1f
                            @Override // X.InterfaceC1109120erL
                            public final void LIZ(String scheme, Long l, boolean z) {
                                Intrinsics.checkNotNullParameter(scheme, "scheme");
                                C1115460f1Z.LIZ(scheme, l, z);
                            }
                        }));
                        smartRouteBuildRoute.open();
                    }
                    this.LIZ.LJFF("join", map);
                }
            };
            Intrinsics.checkNotNullParameter(text, "text");
            c1109040erD.LJIIIZ = text;
            c1109040erD.LJIIJ = c1109040erD.LIZ(R.color.BGReverse);
            c1109040erD.LJIIL = c1109040erD.LIZ(R.color.__res_0x7f06103a);
            c1109040erD.LJIILIIL = interfaceC1361705Em;
            c1109040erD.LJIILJJIL = new DialogInterface.OnCancelListener() { // from class: X.0f1c
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    CrashlyticsWrapper.log(3, "MaterialStartupDialog", "onDialogCancel");
                    this.a.LJFF("close", map);
                }
            };
            c1109040erD.LJIILLIIL = new InterfaceC1109080erH() { // from class: X.0f1V
                @Override // X.InterfaceC1109080erH
                public final void LIZ(BargainStartupShowDialog.InnerDialog dialog) {
                    long j;
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    CrashlyticsWrapper.log(3, "MaterialStartupDialog", "onDialogShow");
                    C1115410f1U c1115410f1U = this.LIZ;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    C1115410f1U.b.getClass();
                    C1115450f1Y c1115450f1Y = C1115410f1U.d;
                    if (c1115450f1Y != null) {
                        j = c1115450f1Y.LJII;
                    } else {
                        j = 0;
                    }
                    long j2 = jUptimeMillis - j;
                    Map<String, String> map2 = map;
                    c1115410f1U.getClass();
                    String simpleName = c1115410f1U.a.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    HashMap<? extends String, ? extends String> map3 = new HashMap<>(map2.size());
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        String value = entry.getValue();
                        Intrinsics.checkNotNull(value);
                        if (value.length() > 0) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    map3.putAll(linkedHashMap);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("trigger", simpleName);
                    eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                    eventMapBuilderNewBuilder.appendParam("cost_time", j2);
                    eventMapBuilderNewBuilder.appendParam(map3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("material_popup_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "statPopupShow", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/HashMap;)V", "0");
                    c856600XcF.LJ();
                }
            };
            c1109040erD.LJIILL = new ADListenerS711S0100000_25(c856600XcF, 1);
            BargainStartupShowDialog bargainStartupShowDialog = new BargainStartupShowDialog(c1109040erD);
            if ((fragmentActivity instanceof Activity) && fragmentActivity != null && fragmentActivity.isFinishing()) {
                CrashlyticsWrapper.log(5, "MaterialStartupDialog", "activity is finishing");
                c856600XcF.LIZJ();
                return;
            }
            BargainStartupShowDialog.InnerDialog innerDialog = bargainStartupShowDialog.LIZIZ;
            if (innerDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(innerDialog);
            }
            BargainStartupShowDialog.InnerDialog innerDialog2 = bargainStartupShowDialog.LIZIZ;
            if (innerDialog2 != null && (interfaceC1109080erH = bargainStartupShowDialog.LJIL) != null) {
                interfaceC1109080erH.LIZ(innerDialog2);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.mat.mat9", "ssta13pop1di", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BargainStartupPopupDialog showStartupPopDialog, ");
            sb.append(e2.getStackTrace());
            CrashlyticsWrapper.log(6, "MaterialStartupDialog", StringBuilderCache.release(sb));
            c856600XcF.LIZJ();
        }
    }
}
