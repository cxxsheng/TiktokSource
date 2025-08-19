package X;

import Y.AObjectS157S0100000_19;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ab.PrivacySettingExplainTextSettings;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1H, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W1H extends C0W06 {
    public final CommonItemView c;
    public C10XR d;

    @Override // X.C0W08
    public final boolean isVisible() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W1H.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W1H(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.i.getValue().observe(fragmentActivity, new AObjectS157S0100000_19(this, 85));
    }

    public static void LIZ(C0W1H c0w1h, View view) {
        String simpleName;
        boolean z;
        c0w1h.getClass();
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            C820250Vzo c820250Vzo = new C820250Vzo();
            c820250Vzo.LIZ = c0w1h.b.d;
            C820240Vzn.LIZLLL("click_homepage_fresh_privacy", c820250Vzo.LIZ());
            if (!c0w1h.a.isFinishing()) {
                String string = c0w1h.a.getString(R.string.__res_0x7f117e2b);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C1464905hc c1464905hc = new C1464905hc(string);
                PrivacySettingExplainTextSettings.LIZ.getClass();
                c1464905hc.LIZIZ = PrivacySettingExplainTextSettings.LIZ().getShowInNearbySettingText();
                String string2 = c0w1h.a.getString(R.string.__res_0x7f117e7b);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c1464905hc.LIZLLL(string2);
                c1464905hc.LIZJ(R.drawable.__res_0x7f084e63);
                c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
                c0w1h.b.getClass();
                Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.i;
                Integer value = lazy.getValue().getValue();
                boolean z2 = false;
                if (value != null && value.intValue() == 1) {
                    z = false;
                } else {
                    z = true;
                }
                c1464905hc.LJIIJ = z;
                c0w1h.b.getClass();
                Integer value2 = lazy.getValue().getValue();
                if (value2 != null && value2.intValue() == 1) {
                    z2 = true;
                }
                c1464905hc.LJIIIZ = z2;
                c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(473);
                c1464905hc.LJI = new ALambdaS903S0100000_19(c0w1h, 630);
                C0W1G c0w1gLIZ = c1464905hc.LIZ();
                FragmentManager supportFragmentManager = c0w1h.a.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                c0w1gLIZ.showDialog(supportFragmentManager, "tag_nearby_dispatch_dialog");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w1h.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyNearbyDisplayItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyNearbyDisplayItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
