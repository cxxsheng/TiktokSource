package Y;

import X.C0H7I;
import X.C0VKN;
import X.C0VYC;
import X.C0VZ8;
import X.C0VZQ;
import X.C0W4A;
import X.C0W50;
import X.C1046203wH;
import X.C20234513zg;
import X.C20234613zh;
import X.C20634715i2;
import X.C802250VSi;
import X.C808400Vgh;
import X.C808510Vgs;
import X.C811000Vkt;
import X.C811010Vku;
import X.C812390Vn8;
import X.C923160a1P;
import X.C937470aOU;
import X.InterfaceC811060Vkz;
import X.ViewOnClickListenerC808690VhA;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.open.tt.impl.TTWebAuthorizeActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedRightModule;
import com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.setting.model.PushPermissionGuideDialogData;
import com.ss.android.ugc.aweme.setting.model.PushPermissionGuideResponse;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.android.ugc.vcd.Vcd;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AObjectS191S0200000_19 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$2(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        return ((LogoutManager) aObjectS191S0200000_19.l0).lambda$checkHotsoonOnlyBindQQ$6((Function1) aObjectS191S0200000_19.l1, (CallScope) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$6(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        final C812390Vn8 c812390Vn8 = (C812390Vn8) aObjectS191S0200000_19.l0;
        final RecordConfig recordConfig = (RecordConfig) aObjectS191S0200000_19.l1;
        ((IExternalService) obj).asyncServiceWithActivity(c812390Vn8.i, "PushLoginActivity", new SimpleServiceLoadCallback() { // from class: X.0l0t
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                asyncAVService.uiService().recordService().startRecord(c812390Vn8.i, recordConfig);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        final C812390Vn8 c812390Vn8 = (C812390Vn8) aObjectS191S0200000_19.l0;
        final Creation creation = (Creation) aObjectS191S0200000_19.l1;
        ((IExternalService) obj).asyncServiceWithActivity(c812390Vn8.i, "PushLoginActivity", new SimpleServiceLoadCallback() { // from class: X.0l0s
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                asyncAVService.uiService().recordService().startRecord(c812390Vn8.i, creation);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        C0VYC.LIZ("TokenFactory", "ticket init finish");
        ((C0VZ8) aObjectS191S0200000_19.l1).x = (Boolean) obj;
        ((C0VZ8) aObjectS191S0200000_19.l1).LJIJJ();
        C0VZQ c0vzq = (C0VZQ) aObjectS191S0200000_19.l0;
        if (c0vzq != null) {
            c0vzq.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aObjectS191S0200000_19.l0;
        C802250VSi c802250VSi = (C802250VSi) aObjectS191S0200000_19.l1;
        CallScope callScope = (CallScope) obj;
        accountManagerActivity.getClass();
        callScope.on(1, new ARunnableS355S0100000_19(accountManagerActivity, 0));
        return callScope.onDefault(new ARunnableS156S0200000_19(accountManagerActivity, c802250VSi, 0));
    }

    public static final Object invoke$4(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        FeedRightModule feedRightModule = (FeedRightModule) aObjectS191S0200000_19.l0;
        List list = (List) aObjectS191S0200000_19.l1;
        CallScope callScope = (CallScope) obj;
        feedRightModule.getClass();
        callScope.on(3, new ARunnableS156S0200000_19(feedRightModule, list, 4));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$5(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        DiggAnimationView diggAnimationView = (DiggAnimationView) aObjectS191S0200000_19.l0;
        Drawable drawable = (Drawable) aObjectS191S0200000_19.l1;
        CallScope callScope = (CallScope) obj;
        diggAnimationView.getClass();
        callScope.on(3, new AObjectS499S0100000_19(diggAnimationView, 15));
        return callScope.onDefault(new AObjectS499S0100000_19(drawable, 14));
    }

    public static final Object invoke$9(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        C937470aOU c937470aOU = (C937470aOU) aObjectS191S0200000_19.l0;
        C923160a1P c923160a1P = (C923160a1P) aObjectS191S0200000_19.l1;
        c937470aOU.getClass();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS156S0200000_19(c937470aOU, c923160a1P, 7));
            return null;
        }
        c937470aOU.LIZJ(c923160a1P);
        return null;
    }

    public static final Object invoke$8(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        final C20634715i2 c20634715i2 = (C20634715i2) aObjectS191S0200000_19.l0;
        final Integer num = (Integer) aObjectS191S0200000_19.l1;
        final PushPermissionGuideDialogData pushPermissionGuideDialogData = (PushPermissionGuideDialogData) obj;
        c20634715i2.getClass();
        C0W4A c0w4a = new C0W4A(c20634715i2.getActivity());
        c0w4a.LIZIZ = pushPermissionGuideDialogData.getTitle();
        String content = pushPermissionGuideDialogData.getContent();
        if (content != null) {
            c0w4a.LIZJ = content;
        }
        String cancelText = pushPermissionGuideDialogData.getNegButtonText();
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        c0w4a.LJ = cancelText;
        c0w4a.LIZIZ(pushPermissionGuideDialogData.getPosButtonText());
        c0w4a.LJI = new C1046203wH(c20634715i2.getActivity());
        c0w4a.LJFF = new Function1() { // from class: X.15Hc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) throws JSONException {
                Object obj3;
                Object obj4;
                String string;
                String str;
                final C20634715i2 c20634715i22 = c20634715i2;
                PushPermissionGuideDialogData pushPermissionGuideDialogData2 = pushPermissionGuideDialogData;
                Integer num2 = num;
                c20634715i22.getClass();
                if (((Integer) obj2).intValue() == 1) {
                    Map<String, Object> extraData = pushPermissionGuideDialogData2.getResponse().getExtraData();
                    final String str2 = null;
                    if (extraData != null) {
                        obj3 = extraData.get("event_type");
                    } else {
                        obj3 = null;
                    }
                    if (obj3 instanceof String) {
                        str2 = (String) obj3;
                    }
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    Context context = c20634715i22.getContext();
                    if (context != null) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            Intent intent = new Intent();
                            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
                            if (context.getApplicationInfo() != null) {
                                intent.putExtra("android.provider.extra.CHANNEL_ID", context.getApplicationInfo().uid);
                            }
                            RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
                            routeOutCertDataHelper.injectBizReportParamsToIntent(intent, new HashMap<String, String>(str2) { // from class: com.ss.android.ugc.aweme.setting.serverpush.v3.NoticeSettingManagerFragmentV3$6
                                public final /* synthetic */ String val$showReason;

                                {
                                    this.val$showReason = str2;
                                    put("show_reason", str2);
                                }
                            });
                            routeOutCertDataHelper.injectRouteOutCertIdToIntent("54236930", intent);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        } else {
                            try {
                                C0HDD.LIZLLL(context);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.v3.not21", "opsysnotsetpag", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.settings.SETTINGS"));
                            }
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (C0HDD.LIZJ(context)) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        eventMapBuilderNewBuilder.appendParam("status", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("notifications_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.serverpush.v3.NoticeSettingManagerFragmentV3", "com.ss.android.ugc.aweme.setting.serverpush.v3.NoticeSettingManagerFragmentV3", "openSystemNoticeSettingPage", "(Ljava/lang/String;)V", "0");
                    }
                    if (num2.intValue() == 0) {
                        c20634715i22.BV(3, "receive_push_range");
                    }
                    Map<String, String> map = C0W50.LIZ;
                    PushPermissionGuideResponse response = pushPermissionGuideDialogData2.getResponse();
                    int iIntValue = num2.intValue();
                    Intrinsics.checkNotNullParameter(response, "response");
                    long jLJFF = response.LJFF();
                    String strValueOf = String.valueOf(response.getGroupId());
                    int iLJJJLZIJ = response.LJJJLZIJ();
                    Map<String, Object> extraData2 = response.getExtraData();
                    if (extraData2 != null && (obj4 = extraData2.get("ttpush_event_extra")) != null && (string = obj4.toString()) != null) {
                        str3 = string;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("biz_type", "pull_permission_notification_setting");
                    jSONObject.put("rule_id", jLJFF);
                    jSONObject.put("group_id", strValueOf);
                    jSONObject.put("push_show_type", iLJJJLZIJ);
                    jSONObject.put("ttpush_event_extra", str3);
                    jSONObject.put("rule_id64", String.valueOf(jLJFF));
                    jSONObject.put("sender", 2);
                    C447300HZd.LIZ.LJIIJJI(jLJFF, ApplicationHolder.getApplication().getApplicationContext(), strValueOf, "", jSONObject, false);
                    C0W50.LIZIZ(response, iIntValue, "click");
                    c20634715i22.T1 = num2.intValue();
                    c20634715i22.P1 = true;
                } else {
                    Map<String, String> map2 = C0W50.LIZ;
                    PushPermissionGuideResponse response2 = pushPermissionGuideDialogData2.getResponse();
                    int iIntValue2 = num2.intValue();
                    Intrinsics.checkNotNullParameter(response2, "response");
                    C0W50.LIZIZ(response2, iIntValue2, "close");
                }
                return Unit.INSTANCE;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w4a.LIZ());
        Map<String, String> map = C0W50.LIZ;
        C0W50.LIZIZ(pushPermissionGuideDialogData.getResponse(), num.intValue(), "show");
        c20634715i2.x2 = true;
        c20634715i2.V1 = pushPermissionGuideDialogData;
        return null;
    }

    public static final Object invoke$3(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        String strLIZLLL;
        String strLIZJ;
        C808400Vgh c808400Vgh = (C808400Vgh) obj;
        if (c808400Vgh == null) {
            ((VcdTopFlowView) aObjectS191S0200000_19.l0).setVisibility(8);
            return null;
        }
        if (c808400Vgh.LJ() != 1) {
            C20234613zh c20234613zh = (C20234613zh) aObjectS191S0200000_19.l1;
            VcdTopFlowView vcdTopFlowView = (VcdTopFlowView) aObjectS191S0200000_19.l0;
            c20234613zh.getClass();
            if (c808400Vgh.LJI() != null) {
                strLIZLLL = c808400Vgh.LJI().LIZLLL();
                strLIZJ = c808400Vgh.LJI().LIZJ();
            } else if (c808400Vgh.LIZ() != null) {
                strLIZLLL = c808400Vgh.LIZ().LIZLLL();
                strLIZJ = c808400Vgh.LIZ().LIZJ();
            } else {
                strLIZLLL = "";
                strLIZJ = "";
            }
            if (!TextUtils.isEmpty(strLIZLLL) && !TextUtils.isEmpty(strLIZJ)) {
                Fragment fragment = c20234613zh.getFragment();
                if (!(fragment instanceof C20234513zg)) {
                    return null;
                }
                vcdTopFlowView.setVisibility(0);
                c20234613zh.n4.onNext(1);
                AObjectS499S0100000_19 aObjectS499S0100000_19 = new AObjectS499S0100000_19(fragment, 8);
                vcdTopFlowView.a.setText(strLIZLLL);
                vcdTopFlowView.b.setText(strLIZJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(vcdTopFlowView, R.id._3ok_res_0x7f0ac0a7), new ViewOnClickListenerC808690VhA(vcdTopFlowView, aObjectS499S0100000_19));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("vcd_relation_acquire_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView", "com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView", "reportShow", "()V", "0");
                Vcd.LIZ().reportGuide(2011);
                return null;
            }
            vcdTopFlowView.setVisibility(8);
            return null;
        }
        Activity activity = ((C20234613zh) aObjectS191S0200000_19.l1).getActivity();
        AObjectS310S0100000_19 aObjectS310S0100000_19 = new AObjectS310S0100000_19(aObjectS191S0200000_19, 10);
        C808510Vgs c808510Vgs = C808510Vgs.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C808510Vgs.LIZJ.LJIIIIZZ(activity, c808400Vgh, "homepage_follow", aObjectS310S0100000_19);
        return null;
    }

    public static final Object invoke$10(AObjectS191S0200000_19 aObjectS191S0200000_19, Object obj) {
        List<String> listLIZ;
        InterfaceC811060Vkz interfaceC811060Vkz = (InterfaceC811060Vkz) aObjectS191S0200000_19.l0;
        C0VKN c0vkn = (C0VKN) aObjectS191S0200000_19.l1;
        C811000Vkt c811000Vkt = (C811000Vkt) interfaceC811060Vkz;
        if (c811000Vkt.LIZIZ()) {
            Context context = ((C811010Vku) c811000Vkt.LIZ).LIZ;
            if (!TextUtils.isEmpty("com.ss.android.article.news") && !TextUtils.isEmpty("aea615ab910015038f73c47e45d21466") && context != null && (listLIZ = C0H7I.LIZ(context, "com.ss.android.article.news")) != null) {
                ArrayList arrayList = (ArrayList) listLIZ;
                if (arrayList.size() > 0) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if ("aea615ab910015038f73c47e45d21466".equalsIgnoreCase((String) it.next())) {
                            C811010Vku c811010Vku = (C811010Vku) c811000Vkt.LIZ;
                            c811010Vku.getClass();
                            if (!TextUtils.isEmpty("com.ss.android.article.news") && c0vkn != null && c811010Vku.LIZ != null) {
                                Bundle bundle = new Bundle();
                                c0vkn.LIZIZ(bundle);
                                bundle.putString("_bytedance_params_client_key", c811010Vku.LIZJ.LIZ);
                                bundle.putString("_bytedance_params_type_caller_package", c811010Vku.LIZ.getPackageName());
                                bundle.putString("__bytedance_base_caller_version", ProfileManager.VERSION);
                                if (TextUtils.isEmpty(c0vkn.LIZLLL)) {
                                    bundle.putString("_bytedance_params_from_entry", C811010Vku.LIZ(c811010Vku.LIZ.getPackageName(), "bdopen.BdEntryActivity"));
                                }
                                Intent intent = new Intent();
                                intent.setComponent(new ComponentName("com.ss.android.article.news", C811010Vku.LIZ("com.ss.android.article.news", "bdopen.BdAuthorizeActivity")));
                                intent.putExtras(bundle);
                                if (c811010Vku.LIZ instanceof Application) {
                                    intent.addFlags(268435456);
                                }
                                intent.addFlags(32768);
                                intent.addFlags(67108864);
                                intent.addFlags(536870912);
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c811010Vku.LIZ, intent);
                                    return null;
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
            }
        }
        C811010Vku c811010Vku2 = (C811010Vku) c811000Vkt.LIZ;
        if (c0vkn != null) {
            if (c811010Vku2.LIZ != null) {
                Bundle bundle2 = new Bundle();
                c0vkn.LIZIZ(bundle2);
                bundle2.putString("_bytedance_params_client_key", c811010Vku2.LIZJ.LIZ);
                bundle2.putString("_bytedance_params_type_caller_package", c811010Vku2.LIZ.getPackageName());
                bundle2.putString("__bytedance_base_caller_version", ProfileManager.VERSION);
                Intent intent2 = new Intent(c811010Vku2.LIZ, (Class<?>) TTWebAuthorizeActivity.class);
                intent2.putExtras(bundle2);
                if (c811010Vku2.LIZ instanceof Application) {
                    intent2.addFlags(268435456);
                }
                intent2.addFlags(67108864);
                intent2.addFlags(536870912);
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c811010Vku2.LIZ, intent2);
                    return null;
                } catch (Exception unused2) {
                    return null;
                }
            }
            return null;
        }
        c811010Vku2.getClass();
        return null;
    }

    public AObjectS191S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }
}
