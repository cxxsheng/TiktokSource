package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS132S0110000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VRM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRM {
    public static final /* synthetic */ int LIZ = 0;

    public static Function0 LIZJ(Function0 block, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new ALambdaS132S0110000_19(z, (boolean) block, (Function0<? extends Object>) 1);
    }

    public static void LIZ(String from, final Function0 callback) {
        int i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(from, "from");
        if (ComplianceServiceProvider.teenModeService().isRuleValid()) {
            if (ComplianceServiceProvider.parentalService().getRole() != IParentalPlatformService.Role.CHILD && ComplianceServiceProvider.parentalService().getRole() != IParentalPlatformService.Role.UNLINK_LOCKED) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "logout");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("time_lock_block_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.utils.AccountCommonUtils", "com.ss.android.ugc.aweme.account.utils.AccountCommonUtils", "checkTeenagerMode", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "0");
                ComplianceServiceProvider.teenModeService().showLock(new InterfaceC1315350kDy<Boolean>() { // from class: X.0VRN
                    @Override // X.InterfaceC1315350kDy
                    public final void onSuccess(Boolean bool) {
                        callback.invoke();
                    }
                }, from);
                return;
            }
            boolean zIsTimeLockOn = ComplianceServiceProvider.teenModeService().isTimeLockOn();
            boolean zIsContentFilterOn = ComplianceServiceProvider.teenModeService().isContentFilterOn();
            if (!zIsTimeLockOn) {
                if (!zIsContentFilterOn) {
                    callback.invoke();
                    return;
                }
            } else {
                if (!zIsContentFilterOn) {
                    i = R.string.__res_0x7f11870f;
                }
                DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), i).show();
                return;
            }
            i = R.string.__res_0x7f11870e;
            DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), i).show();
            return;
        }
        callback.invoke();
    }

    public static void LIZIZ(Context context, String enterFrom, String str, boolean z) {
        C01MY c01my;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (str == null || str.length() == 0) {
            try {
                c01my = (C01MY) SettingsManager.getInstance().getValue("change_lost_mobile_url_config", C01MY.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.mod18.mod19", "g", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (c01my == null || (str = c01my.LIZ()) == null) {
                str = C467940IGn.LIZ;
            }
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("enter_from", enterFrom);
        if (z) {
            builderAppendQueryParameter.appendQueryParameter("mobile_type", "safe_mobile");
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, builderAppendQueryParameter.build().toString());
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        smartRouteBuildRoute.withParam("append_common_params", 1);
        smartRouteBuildRoute.open();
    }
}
