package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.platform.IOpenMainService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Owner("lijiangtao.cherish")
@TestUrl("snssdk1128://microapp?app_id=tt3ed7486aa1fd80c3&start_page=pages%2Factivity%2Fredpacket%2Findex%3FisFromMePage%3Dyes")
@Title("打开小程序")
/* renamed from: X.12hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19868512hk extends AbstractC1270940j4L {
    @Override // X.AbstractC1270940j4L
    public final String name() {
        return "MicroappCommand";
    }

    @Override // X.AbstractC1270940j4L
    public final boolean match(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        if (!Intrinsics.areEqual("microapp", host) && !Intrinsics.areEqual("microgame", host) && !Intrinsics.areEqual("tmatest", host)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1270940j4L
    public final void handleUri(Activity activity, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        handleUri((Context) activity, uri, z);
    }

    @Override // X.AbstractC1270940j4L
    public final void handleUri(Context context, Uri uri, boolean z) {
        String strOptString;
        String strOptString2;
        String scene;
        String string;
        JSONObject bdpLog;
        JSONObject bdpLog2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String strOptString9;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String host = uri.getHost();
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(uri.toString());
        String strOptString10 = null;
        if (!Intrinsics.areEqual("microapp", host) && !Intrinsics.areEqual("microgame", host)) {
            if (Intrinsics.areEqual("tmatest", host)) {
                service.handleTmaTest(context, uri);
            }
        } else {
            BootFlowMonitorLifecycle.inst().setIsManualReportColdBoot(true);
            if (!((IOpenMainService) BdpManager.getInst().getService(IOpenMainService.class)).bypassMain()) {
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNull(activityStack);
                if (activityStack.length == 0 || (activityStack.length == 1 && DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(activityStack[0]))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context));
                }
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(uri.toString());
            if (schemaInfo != null && (bdpLog2 = schemaInfo.getBdpLog()) != null) {
                strOptString = bdpLog2.optString("share_channel");
            } else {
                strOptString = null;
            }
            if (Intrinsics.areEqual(strOptString, "scan")) {
                builder.bdpLogField("qrcode_type", ProfileManager.VERSION);
            }
            if (schemaInfo != null && (bdpLog = schemaInfo.getBdpLog()) != null) {
                strOptString2 = bdpLog.optString("share_channel");
            } else {
                strOptString2 = null;
            }
            if (Intrinsics.areEqual(strOptString2, "cscan")) {
                builder.bdpLogField("qrcode_type", "2");
            }
            if (schemaInfo != null) {
                scene = schemaInfo.getScene();
            } else {
                scene = null;
            }
            if (Intrinsics.areEqual(scene, "024007")) {
                builder.bdpLogField("entrance_form", "share");
                builder.bdpLogField("enter_from_merge", "share_alert");
                builder.bdpLogField("enter_position", "token_link");
                builder.build();
            }
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild == null || (string = schemaInfoBuild.toSchema()) == null) {
                string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            service.openMiniApp(context, string, new ExtraParams());
        }
        if (schemaInfo != null) {
            JSONObject bdpLog3 = schemaInfo.getBdpLog();
            if (bdpLog3 != null) {
                strOptString3 = bdpLog3.optString("entrance_form");
            } else {
                strOptString3 = null;
            }
            if (TextUtils.equals(strOptString3, "share")) {
                JSONObject bdpLog4 = schemaInfo.getBdpLog();
                if (bdpLog4 != null) {
                    strOptString4 = bdpLog4.optString("enter_from_merge");
                } else {
                    strOptString4 = null;
                }
                if (TextUtils.equals(strOptString4, "share_alert")) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", schemaInfo.getLaunchFrom());
                    eventMapBuilderNewBuilder.appendParam("position", schemaInfo.getLocation());
                    eventMapBuilderNewBuilder.appendParam("mp_id", schemaInfo.getAppId());
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, schemaInfo.getScene());
                    eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
                    JSONObject bdpLog5 = schemaInfo.getBdpLog();
                    if (bdpLog5 != null) {
                        strOptString5 = bdpLog5.optString("entrance_form");
                    } else {
                        strOptString5 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("entrance_form", strOptString5);
                    JSONObject bdpLog6 = schemaInfo.getBdpLog();
                    if (bdpLog6 != null) {
                        strOptString6 = bdpLog6.optString("enter_from_merge");
                    } else {
                        strOptString6 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", strOptString6);
                    JSONObject bdpLog7 = schemaInfo.getBdpLog();
                    if (bdpLog7 != null) {
                        strOptString7 = bdpLog7.optString("enter_position");
                    } else {
                        strOptString7 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_position", strOptString7);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.deprecated.DouyinAdsCommands", "com.ss.android.ugc.aweme.app.deprecated.DouyinAdsCommands$MicroappCommand", "handleUri", "(Landroid/content/Context;Landroid/net/Uri;Z)V", "0");
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", schemaInfo.getLaunchFrom());
                    eventMapBuilderNewBuilder2.appendParam("position", schemaInfo.getLocation());
                    eventMapBuilderNewBuilder2.appendParam("mp_id", schemaInfo.getAppId());
                    eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, schemaInfo.getScene());
                    eventMapBuilderNewBuilder2.appendParam("_param_for_special", "micro_app");
                    JSONObject bdpLog8 = schemaInfo.getBdpLog();
                    if (bdpLog8 != null) {
                        strOptString8 = bdpLog8.optString("entrance_form");
                    } else {
                        strOptString8 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("entrance_form", strOptString8);
                    JSONObject bdpLog9 = schemaInfo.getBdpLog();
                    if (bdpLog9 != null) {
                        strOptString9 = bdpLog9.optString("enter_from_merge");
                    } else {
                        strOptString9 = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("enter_from_merge", strOptString9);
                    JSONObject bdpLog10 = schemaInfo.getBdpLog();
                    if (bdpLog10 != null) {
                        strOptString10 = bdpLog10.optString("enter_position");
                    }
                    eventMapBuilderNewBuilder2.appendParam("enter_position", strOptString10);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.app.deprecated.DouyinAdsCommands", "com.ss.android.ugc.aweme.app.deprecated.DouyinAdsCommands$MicroappCommand", "handleUri", "(Landroid/content/Context;Landroid/net/Uri;Z)V", "0");
                }
            }
        }
        setTarget("microapp_page");
    }
}
