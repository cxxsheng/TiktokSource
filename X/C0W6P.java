package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.HelpDeskInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import org.json.JSONObject;

/* renamed from: X.0W6P, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W6P implements InterfaceC462550HyE {
    @Override // X.InterfaceC462550HyE
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC462550HyE
    public final void LIZJ() {
    }

    @Override // X.InterfaceC462550HyE
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC462550HyE
    public final void getHost() {
    }

    @Override // X.InterfaceC462550HyE
    public final Activity getTopActivity() {
        return ActivityStack.getTopActivity();
    }

    @Override // X.InterfaceC462550HyE
    public final String getAppId() {
        return String.valueOf(AppContextManager.INSTANCE.getAppId());
    }

    @Override // X.InterfaceC462550HyE
    public final String getPackageName() {
        String packageName = AppContextManager.INSTANCE.getApplicationContext().getPackageName();
        if (packageName == null) {
            return "";
        }
        return packageName;
    }

    @Override // X.InterfaceC462550HyE
    public final void LIZ(Context context) {
        String helpDeskJumpUrl;
        HelpDeskInfo helpDeskInfo;
        HelpDeskInfo helpDeskInfo2;
        User curUser = AccountProxyService.userService().getCurUser();
        String helpDeskJumpUrl2 = null;
        if (curUser != null && (helpDeskInfo2 = curUser.getHelpDeskInfo()) != null) {
            helpDeskJumpUrl = helpDeskInfo2.getHelpDeskJumpUrl();
        } else {
            helpDeskJumpUrl = null;
        }
        if (TextUtils.isEmpty(helpDeskJumpUrl)) {
            helpDeskJumpUrl2 = C243400q5.LIZ;
        } else if (curUser != null && (helpDeskInfo = curUser.getHelpDeskInfo()) != null) {
            helpDeskJumpUrl2 = helpDeskInfo.getHelpDeskJumpUrl();
        }
        SmartRouter.buildRoute(context, helpDeskJumpUrl2).open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "praise_dialog");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_help_desk", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.praisedialog.config.PraiseDialogAppConfigImpl", "com.ss.android.ugc.aweme.praisedialog.config.PraiseDialogAppConfigImpl", "goToFeedback", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC462550HyE
    public void onEvent(String str, JSONObject jSONObject) {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.praisedialog.config.PraiseDialogAppConfigImpl", "com.ss.android.ugc.aweme.praisedialog.config.PraiseDialogAppConfigImpl", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}
