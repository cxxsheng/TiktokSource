package X;

import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionAction;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionTiming;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.bizlogic.login.otherprofile.OtherProfileLoginGuideDialogTitle;
import com.ss.android.ugc.aweme.bizlogic.login.otherprofile.OtherProfileLoginGuideEnableExperiment;
import com.ss.android.ugc.aweme.bizlogic.login.otherprofile.OtherProfileLoginGuideIgnoreFrequencySettings;
import com.ss.android.ugc.aweme.bizlogic.login.otherprofile.OtherProfileLoginGuideTask$realRunAsyncTask$1;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0VWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803230VWc extends AbstractC1022380cbR {
    public static final C0VWO a = new C0VWO("common_login", "others_homepage", "others_homepage", null, false, 56);

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new OtherProfileLoginGuideTask$realRunAsyncTask$1(this, null), 2, null);
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        if (((Boolean) OtherProfileLoginGuideEnableExperiment.LIZ.getValue()).booleanValue() && !AccountProxyService.userService().isLogin() && C1381380lwT.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            RelationLog.i("profile_login", "canShowBySync false, basicCondition");
            return false;
        }
        User user = (User) PopViewManager.LIZLLL("OtherProfileLoginGuideRegistry");
        if (user != null && !C10W6.LJIL(user) && user.getUseRipEntry() == null) {
            if (((Boolean) OtherProfileLoginGuideIgnoreFrequencySettings.LIZ.getValue()).booleanValue()) {
                RelationLog.i("profile_login", "OtherProfileLoginGuideIgnoreFrequencySettings.isEnable() is true");
            }
            return true;
        }
        RelationLog.i("profile_login", "canShowBySync false, user check");
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        RelationLog.i("profile_login", "showLogin guide");
        Bundle bundle = new Bundle();
        boolean z = true;
        bundle.putBoolean("show_half_page", true);
        bundle.putBoolean("is_login_guide", true);
        bundle.putString("login_guide_scene", "others_homepage");
        bundle.putBoolean("login_activity_without_anim", true);
        String str = (String) OtherProfileLoginGuideDialogTitle.LIZ.getValue();
        if (str.length() <= 0) {
            z = false;
        }
        C0VH9 c0vh9 = null;
        if (z) {
            bundle.putString("login_title", str);
        }
        AwemeAccountStrategyService.LIZ.getClass();
        C0VW1.LIZ().LJ(a);
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ()) {
            c0vh9 = new C0VH9() { // from class: X.0VWx
                @Override // X.C0VH9
                public final void LIZ(C799280VGx result) {
                    PopViewCloseType popViewCloseType;
                    Intrinsics.checkNotNullParameter(result, "result");
                    LoginPageInteractionAction loginPageInteractionAction = result.LIZ;
                    LoginPageInteractionAction loginPageInteractionAction2 = LoginPageInteractionAction.CLOSE;
                    String str2 = "OtherProfileLoginGuideRegistry";
                    if (loginPageInteractionAction == loginPageInteractionAction2) {
                        C856560XcB c856560XcB = C856560XcB.LIZIZ;
                        String str3 = wrapper.LIZIZ;
                        if (str3 == null) {
                            str3 = "OtherProfileLoginGuideRegistry";
                        }
                        c856560XcB.LIZIZ(str3, PopViewClickType.CLOSE);
                    }
                    if (CollectionsKt__CollectionsKt.listOf((Object[]) new LoginPageInteractionAction[]{loginPageInteractionAction2, LoginPageInteractionAction.CLICK_OUTSIDE, LoginPageInteractionAction.ON_BACK_PRESSED}).contains(result.LIZ) && result.LIZIZ == LoginPageInteractionTiming.FIRST) {
                        C856560XcB c856560XcB2 = C856560XcB.LIZIZ;
                        String str4 = wrapper.LIZIZ;
                        if (str4 != null) {
                            str2 = str4;
                        }
                        C803230VWc c803230VWc = this;
                        LoginPageInteractionAction loginPageInteractionAction3 = result.LIZ;
                        c803230VWc.getClass();
                        Intrinsics.checkNotNullParameter(loginPageInteractionAction3, "<this>");
                        int i = C799750VIs.LIZ[loginPageInteractionAction3.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    popViewCloseType = PopViewCloseType.CLOSE_BY_X_BTN;
                                } else {
                                    popViewCloseType = PopViewCloseType.CLICK_OUTSIDE_CLOSE;
                                }
                            } else {
                                popViewCloseType = PopViewCloseType.CLOSE_BY_SYSTEM_BACK;
                            }
                        } else {
                            popViewCloseType = PopViewCloseType.CLOSE_BY_X_BTN;
                        }
                        c856560XcB2.LIZ(str2, popViewCloseType);
                    }
                }
            };
        }
        Context contextLIZJ = context.LIZJ();
        if (contextLIZJ == null) {
            contextLIZJ = ActivityStack.getTopActivity();
        }
        AccountProxyService.showLogin(contextLIZJ, "others_homepage", "enter_others_homepage", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0VWb
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                RelationLog.i("profile_login", "login onResultOK");
                wrapper.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                RelationLog.i("profile_login", "login onResultCancelled");
                wrapper.LIZIZ();
            }
        }, c0vh9);
    }
}
