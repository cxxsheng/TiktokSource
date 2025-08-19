package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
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
import com.ss.android.ugc.aweme.setting.privacy.findmyway.phonenumber.CanBeSearchedByPhoneNumberUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1J, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W1J extends C0W06 {
    public final CommonItemView c;
    public Integer d;

    @Override // X.C0W08
    public final boolean isVisible() {
        return CanBeSearchedByPhoneNumberUtils.LIZ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W1J.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W1J(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.M.getValue().observe(fragmentActivity, new C511810JvU(new ALambdaS903S0100000_19(this, 600)));
        if (commonItemView != null) {
            commonItemView.setLeftTextOnly(C0W1L.LIZIZ);
        }
        CanBeSearchedByPhoneNumberUtils.LIZJ();
    }

    public static void LIZ(C0W1J c0w1j, View view) {
        String simpleName;
        c0w1j.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (c0w1j.d == null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, c0w1j.a, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                C0W28.LIZ(c0w1j.b.d, "mobile_search");
            } else if (!c0w1j.a.isFinishing() && !c0w1j.a.isDestroyed()) {
                int iLJ = CanBeSearchedByPhoneNumberUtils.LJ();
                boolean z = true;
                if (iLJ != 1 && iLJ != 3) {
                    z = false;
                }
                String switchContentText = C0W1L.LIZIZ;
                C1464905hc c1464905hc = new C1464905hc(switchContentText);
                c1464905hc.LIZIZ = C0W1L.LIZJ;
                Intrinsics.checkNotNullParameter(switchContentText, "switchContentText");
                c1464905hc.LJIIJJI = switchContentText;
                c1464905hc.LIZJ(R.drawable.__res_0x7f08585b);
                c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
                c1464905hc.LJIIJ = !z;
                c1464905hc.LJIIIZ = z;
                c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(468);
                c1464905hc.LJI = new ALambdaS903S0100000_19(c0w1j, 601);
                C0W1G c0w1gLIZ = c1464905hc.LIZ();
                FragmentManager supportFragmentManager = c0w1j.a.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                c0w1gLIZ.showDialog(supportFragmentManager, "tag_can_be_searched_bt_phone_number_dialog");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w1j.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.FindMyWayCanBeSearchedByPhoneNumberItemAction", "com_ss_android_ugc_aweme_setting_ui_action_FindMyWayCanBeSearchedByPhoneNumberItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
