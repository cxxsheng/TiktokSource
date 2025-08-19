package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.exp.CloseRecommendPageSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.aweme.setting.ab.PrivacySettingExplainTextSettings;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.RelationLog;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W16, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W16 extends C0W06 implements C0W6N {
    public final CommonItemView c;
    public Integer d;
    public final C2244551CmQ<C0G80<BaseResponse>, C0W6N> e;
    public C0W1G f;

    @Override // X.C0W6N
    public final void fj1() {
        this.f = null;
        FragmentActivity fragmentActivity = this.a;
        DmtToast.makeNeutralToast(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f116bbd)).show();
    }

    @Override // X.C0W08
    public final boolean isVisible() {
        if (!C805902yc.LIZ() && PrivacySettingManager.INSTANCE.isRecUserNewSetting()) {
            return false;
        }
        return true;
    }

    @Override // X.C0W6N
    public final void kB0() {
        boolean z;
        boolean z2;
        boolean z3;
        C0W1G c0w1g = this.f;
        boolean z4 = true;
        if (c0w1g != null && !c0w1g.isSwitchOn()) {
            z = true;
        } else {
            z = false;
        }
        int iLIZ = C820240Vzn.LIZ(Boolean.valueOf(z));
        C0W1G c0w1g2 = this.f;
        if (c0w1g2 != null) {
            if (iLIZ == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            c0w1g2.setIndicatorOn(z3);
        }
        C0W1G c0w1g3 = this.f;
        if (c0w1g3 != null) {
            if (iLIZ == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0w1g3.setSwitchOn(z2);
        }
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        if (iLIZ != 0) {
            z4 = false;
        }
        curUser.setHideSearch(z4);
        AccountProxyService.userService().updateCurUser(curUser, "recommend_me_to_familiar_setting");
        this.b.getClass();
        PrivacySettingViewModel.ml1(iLIZ);
        this.f = null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W16.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W16(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        if (C805902yc.LIZ() && commonItemView != null) {
            commonItemView.setLeftText(CloseRecommendPageSettings.LIZ(((C781802uj) CloseRecommendPageSettings.LIZIZ.getValue()).LJ(), "把我推荐给可能认识的人"));
        }
        this.b.getClass();
        PrivacySettingViewModel.f12320J.getValue().observe(fragmentActivity, new C511830JvW(new ALambdaS903S0100000_19(this, 607)));
        C2244551CmQ<C0G80<BaseResponse>, C0W6N> c2244551CmQProvideShieldPresenter = C2397761Imx.LIZIZ.provideShieldPresenter();
        c2244551CmQProvideShieldPresenter.LJJ(this);
        this.e = c2244551CmQProvideShieldPresenter;
    }

    public static void LIZ(C0W16 c0w16, View view) {
        boolean z;
        String newRecommendToFamiliarSettingText;
        int i;
        boolean z2;
        String simpleName;
        c0w16.getClass();
        ClickUtils.LIZ.getClass();
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            RelationLog.i("private_setting_log", "click RecommendMeToFamiliar, debounce");
        } else {
            RelationLog.i("private_setting_log", "click RecommendMeToFamiliar");
            if (c0w16.d == null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, c0w16.a, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                C0W28.LIZ(c0w16.b.d, "hide_search");
            } else {
                boolean z3 = true;
                if (C805902yc.LIZ()) {
                    C820250Vzo c820250Vzo = new C820250Vzo();
                    PrivacySettingViewModel privacySettingViewModel = c0w16.b;
                    c820250Vzo.LIZ = privacySettingViewModel.d;
                    c820250Vzo.LIZIZ = privacySettingViewModel.e;
                    C820240Vzn.LIZLLL("click_recommend_me", c820250Vzo.LIZ());
                } else {
                    C820250Vzo c820250Vzo2 = new C820250Vzo();
                    c820250Vzo2.LIZ = c0w16.b.d;
                    CommonItemView commonItemView = c0w16.c;
                    if (commonItemView != null && commonItemView.LJIIIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c820250Vzo2.LIZJ = Boolean.valueOf(z);
                    C820240Vzn.LIZLLL("click_shield_button", c820250Vzo2.LIZ());
                }
                if (c0w16.a.isFinishing()) {
                    RelationLog.i("private_setting_log", "showRecommendMeToFamiliarDialog failed, isFinishing");
                } else {
                    PrivacySettingExplainTextSettings.LIZ.getClass();
                    String recommendToFamiliarSettingTitle = PrivacySettingExplainTextSettings.LIZ().getRecommendToFamiliarSettingTitle();
                    if (recommendToFamiliarSettingTitle == null) {
                        recommendToFamiliarSettingTitle = c0w16.a.getString(R.string.__res_0x7f117e36);
                        Intrinsics.checkNotNullExpressionValue(recommendToFamiliarSettingTitle, "getString(...)");
                    }
                    if (C805902yc.LIZ()) {
                        newRecommendToFamiliarSettingText = "关闭后，他人不能通过作品推荐、可能认识的人找到我。";
                    } else {
                        newRecommendToFamiliarSettingText = PrivacySettingExplainTextSettings.LIZ().getNewRecommendToFamiliarSettingText();
                    }
                    C1464905hc c1464905hc = new C1464905hc(recommendToFamiliarSettingTitle);
                    c1464905hc.LIZIZ = newRecommendToFamiliarSettingText;
                    c1464905hc.LIZLLL = 0;
                    c1464905hc.LJIIJJI = recommendToFamiliarSettingTitle;
                    if (C805902yc.LIZ()) {
                        i = R.drawable.__res_0x7f084e66;
                    } else {
                        i = R.drawable.__res_0x7f085859;
                    }
                    c1464905hc.LIZJ(i);
                    c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
                    c0w16.b.getClass();
                    Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.f12320J;
                    Integer value = lazy.getValue().getValue();
                    if (value != null && value.intValue() == 1) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    c1464905hc.LJIIJ = z2;
                    c0w16.b.getClass();
                    Integer value2 = lazy.getValue().getValue();
                    if (value2 == null || value2.intValue() != 1) {
                        z3 = false;
                    }
                    c1464905hc.LJIIIZ = z3;
                    c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(470);
                    c1464905hc.LJI = new ALambdaS903S0100000_19(c0w16, 608);
                    C0W1G c0w1gLIZ = c1464905hc.LIZ();
                    FragmentManager supportFragmentManager = c0w16.a.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    c0w1gLIZ.showDialog(supportFragmentManager, "tag_recommend_me_to_familiar_dialog");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w16.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.FindMyWayRecommendMeToFamiliarItemAction", "com_ss_android_ugc_aweme_setting_ui_action_FindMyWayRecommendMeToFamiliarItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
