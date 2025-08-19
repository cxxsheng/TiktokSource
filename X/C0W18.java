package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W18, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W18 extends C0W06 {
    public final CommonItemView c;
    public Integer d;

    @Override // X.C0W08
    public final boolean isVisible() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W18.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W18(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.I.getValue().observe(fragmentActivity, new C511790JvS(new ALambdaS903S0100000_19(this, 598)));
    }

    public static void LIZ(C0W18 c0w18, View view) {
        String simpleName;
        boolean z;
        boolean z2;
        c0w18.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (c0w18.d == null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, c0w18.a, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                C0W28.LIZ(c0w18.b.d, "hide_followx_list");
            } else {
                int i = 1;
                boolean z3 = true;
                if (C805902yc.LIZ()) {
                    C820250Vzo c820250Vzo = new C820250Vzo();
                    PrivacySettingViewModel privacySettingViewModel = c0w18.b;
                    c820250Vzo.LIZ = privacySettingViewModel.d;
                    c820250Vzo.LIZIZ = privacySettingViewModel.e;
                    C820240Vzn.LIZLLL("click_other_follow_fans_list", c820250Vzo.LIZ());
                    FragmentActivity fragmentActivity = c0w18.a;
                    if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
                        String string = c0w18.a.getString(R.string.__res_0x7f117dfd);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C1464905hc c1464905hc = new C1464905hc(string);
                        c1464905hc.LIZIZ = "关闭后，你的账号将不显示在他人的关注和粉丝列表中。";
                        c1464905hc.LIZLLL = 0;
                        c1464905hc.LJIIJJI = string;
                        c1464905hc.LIZJ(R.drawable.__res_0x7f084e62);
                        c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
                        c0w18.b.getClass();
                        Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.I;
                        Integer value = lazy.getValue().getValue();
                        if (value != null && value.intValue() == 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        c1464905hc.LJIIJ = z2;
                        c0w18.b.getClass();
                        Integer value2 = lazy.getValue().getValue();
                        if (value2 == null || value2.intValue() != 0) {
                            z3 = false;
                        }
                        c1464905hc.LJIIIZ = z3;
                        c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(467);
                        c1464905hc.LJI = new ALambdaS903S0100000_19(c0w18, 599);
                        C0W1G c0w1gLIZ = c1464905hc.LIZ();
                        FragmentManager supportFragmentManager = c0w18.a.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        c0w1gLIZ.showDialog(supportFragmentManager, "tag_appear_in_others_list_dialog");
                    }
                } else {
                    C820250Vzo c820250Vzo2 = new C820250Vzo();
                    c820250Vzo2.LIZ = c0w18.b.d;
                    CommonItemView commonItemView = c0w18.c;
                    if (commonItemView != null && commonItemView.LJIIIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c820250Vzo2.LIZJ = Boolean.valueOf(z);
                    C820240Vzn.LIZLLL("click_appear_in_list", c820250Vzo2.LIZ());
                    CommonItemView commonItemView2 = c0w18.c;
                    if (commonItemView2 == null || !commonItemView2.LJIIIZ()) {
                        i = 0;
                    }
                    c0w18.b.al1(i, "hide_followx_list", new ALambdaS123S0101000_19(i, c0w18, 10));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.FindMyWayAppearInOthersListItemAction", "com_ss_android_ugc_aweme_setting_ui_action_FindMyWayAppearInOthersListItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
