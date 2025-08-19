package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformShareManager;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.api.TeenServiceProxy;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316200kFL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZIZ() != IParentalPlatformService.Role.NONE) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return TimeLockRuler.isTimeLockOn();
        }
        C1316870kGQ c1316870kGQ = new C1316870kGQ(C1316930kGW.LJII(curUser));
        if (C855730Xaq.LIZJ.LIZ(1, c1316870kGQ.LIZJ) > 0 || c1316870kGQ.LIZIZ() > 0 || TimeLockRuler.isTimeLockOn()) {
            return true;
        }
        TimingCloseManager.LIZ.getClass();
        if (TimingCloseManager.LIZIZ().LIZJ) {
            return true;
        }
        return false;
    }

    public static void LIZJ(Context context) {
        if (context == null && (context = ActivityUtil.INSTANCE.LIZJ()) == null) {
            return;
        }
        CrashlyticsWrapper.log("TeenagerProtectionToolsFragment", "enter teen mode");
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            SetTimeLockActivity.a4(1, context, "teen_mode_setting");
        } else {
            SetTimeLockActivity.a4(1, context, null);
        }
    }

    public static void LIZ(Activity activity) {
        String strLIZ;
        C959480axz c959480axz;
        if (activity == null && (activity = ActivityUtil.INSTANCE.LIZJ()) == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "teen_mode_setting");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_teen_refund", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.TeenagerProtectionToolsMiddleWare", "com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.TeenagerProtectionToolsMiddleWare", "enterGetBackMoneySetting", "(Landroid/app/Activity;)V", "0");
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        try {
            c959480axz = (C959480axz) SettingsManager.getInstance().getValueSafely("teen_mode_refund_url", C959480axz.class, C962670b38.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.set1.tee85", "gsc", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (c959480axz != null) {
            strLIZ = c959480axz.LIZ();
            if (strLIZ == null) {
                strLIZ = "sslocal://webcast_webview?type=fullscreen&hide_nav_bar=1&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fwallet%2Ffalcon%2Fwallet_h5_douyin%2Fpage%2Fteen_refund%2Fmain%2Findex.html%3Frequest_page%3Dwallet%26status_bar_color%3Dwhite";
            }
        } else {
            strLIZ = "sslocal://webcast_webview?type=fullscreen&hide_nav_bar=1&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fwallet%2Ffalcon%2Fwallet_h5_douyin%2Fpage%2Fteen_refund%2Fmain%2Findex.html%3Frequest_page%3Dwallet%26status_bar_color%3Dwhite";
        }
        c2249061Cth.LJI(activity, Uri.parse(strLIZ.concat("%26enter_from%3Dteen_mode_setting")).buildUpon().toString());
    }

    public static void LIZIZ(Context context, String str) {
        String appId;
        String schema;
        String str2 = str;
        Context contextLIZJ = context;
        if (contextLIZJ == null && (contextLIZJ = ActivityUtil.INSTANCE.LIZJ()) == null) {
            return;
        }
        CrashlyticsWrapper.log("TeenagerProtectionToolsFragment", "enter parent mode");
        if (str2 == null) {
            str2 = "teen_mode_setting";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_kid_platform", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", str2)), "com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.TeenagerProtectionToolsMiddleWare", "com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.TeenagerProtectionToolsMiddleWare", "enterParentalProtectionSetting", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
        if (!TeenServiceProxy.INSTANCE.getMultiAppAdapter().LIZIZ()) {
            CrashlyticsWrapper.log("TeenagerProtectionToolsFragment", O.C("unexpected call, stack: ", Log.getStackTraceString(new Exception(""))));
            return;
        }
        ParentalPlatformManager parentalPlatformManager = ParentalPlatformManager.LIZ;
        String strLIZIZ = ParentalPlatformManager.LIZIZ("sidebar");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(strLIZIZ);
        if (schemaInfo != null) {
            appId = schemaInfo.getAppId();
        } else {
            appId = null;
        }
        eventMapBuilderNewBuilder.appendParam("mp_id", appId);
        eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "sidebar_teenager");
        eventMapBuilderNewBuilder.appendParam("enter_position", "minor_parent_mp");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.TeenagerProtectionToolsMiddleWare", "com.ss.android.ugc.aweme.compliance.protection.digitalwellbeing.TeenagerProtectionToolsMiddleWare", "enterParentalProtectionSetting", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
        if (!StringsKt__StringsKt.isBlank(strLIZIZ)) {
            SchemaInfo.Builder builder = new SchemaInfo.Builder(strLIZIZ);
            builder.bdpLogField("entrance_form", "solid_entrance");
            builder.bdpLogField("enter_from_merge", "sidebar_teenager");
            builder.bdpLogField("enter_position", "minor_parent_mp");
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null && (schema = schemaInfoBuild.toSchema()) != null) {
                strLIZIZ = schema;
            }
            MiniAppServiceProxy.inst().getService().openMiniApp(contextLIZJ, ParentalPlatformShareManager.LIZ(strLIZIZ, "teen_mode_settings"), new ExtraParams());
            return;
        }
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        SmartRouter.buildRoute(contextLIZJ, ComplianceManager.LJ()).open();
    }
}
