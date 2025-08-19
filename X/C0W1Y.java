package X;

import android.text.SpannableString;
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
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1Y, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W1Y extends C0W06 {
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        return C039C.LIZ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W1Y.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W1Y(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        MutableLiveData<Integer> value;
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        if (this.b != null && (value = PrivacySettingViewModel.o.getValue()) != null) {
            value.observe(fragmentActivity, new C511780JvR(new ALambdaS903S0100000_19(this, 624)));
        }
    }

    public static void LIZ(C0W1Y c0w1y, View view) {
        String simpleName;
        int iIntValue;
        int i;
        int iIntValue2;
        boolean z;
        boolean z2;
        int iIntValue3;
        MutableLiveData<Integer> value;
        Integer value2;
        MutableLiveData<Integer> value3;
        Integer value4;
        MutableLiveData<Integer> value5;
        Integer value6;
        c0w1y.getClass();
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            int i2 = 0;
            if (c0w1y.b != null && (value5 = PrivacySettingViewModel.o.getValue()) != null && (value6 = value5.getValue()) != null) {
                iIntValue = value6.intValue();
            } else {
                iIntValue = 0;
            }
            HashMap map = new HashMap();
            map.put("user_type", "user");
            map.put("promote_scene", "official");
            map.put("module_name", "comment_recomd_switch_entrance");
            StringBuilder sb = new StringBuilder("{\"status\":");
            if (iIntValue == 0) {
                i = 1;
            } else {
                i = 0;
            }
            sb.append(i);
            sb.append('}');
            map.put("attr", sb.toString());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_module_click", map, "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGameCommentsCanInEvaluateItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGameCommentsCanInEvaluateItemAction", "reportClickEvent", "()V", "0");
            if (!c0w1y.a.isFinishing() && c0w1y.a.getSupportFragmentManager() != null) {
                if (c0w1y.b != null && (value3 = PrivacySettingViewModel.o.getValue()) != null && (value4 = value3.getValue()) != null) {
                    iIntValue2 = value4.intValue();
                } else {
                    iIntValue2 = 0;
                }
                SpannableString spannableString = new SpannableString(c0w1y.a.getString(R.string.__res_0x7f117e1c));
                String string = c0w1y.a.getString(R.string.__res_0x7f117e1b);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C1464905hc c1464905hc = new C1464905hc(string);
                c1464905hc.LIZLLL = 0;
                String string2 = c0w1y.a.getString(R.string.__res_0x7f117e1b);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c1464905hc.LIZLLL(string2);
                c1464905hc.LIZJ(R.drawable.__res_0x7f085847);
                c1464905hc.LIZIZ(R.drawable.__res_0x7f084e59);
                if (iIntValue2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1464905hc.LJIIJ = z;
                if (iIntValue2 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1464905hc.LJIIIZ = z2;
                c1464905hc.LIZJ = spannableString;
                c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(472);
                c1464905hc.LJI = new ALambdaS903S0100000_19(c0w1y, 625);
                C0W1G c0w1gLIZ = c1464905hc.LIZ();
                FragmentManager supportFragmentManager = c0w1y.a.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                c0w1gLIZ.showDialog(supportFragmentManager, "tag_gamecp_player_rank_dialog");
                if (c0w1y.b != null && (value = PrivacySettingViewModel.o.getValue()) != null && (value2 = value.getValue()) != null) {
                    iIntValue3 = value2.intValue();
                } else {
                    iIntValue3 = 0;
                }
                HashMap map2 = new HashMap();
                map2.put("user_type", "user");
                map2.put("promote_scene", "official");
                map2.put("page_name", "comment_recomd_switch_page");
                StringBuilder sb2 = new StringBuilder("{\"status\":");
                if (iIntValue3 == 0) {
                    i2 = 1;
                }
                sb2.append(i2);
                sb2.append('}');
                map2.put("attr", sb2.toString());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_page_show", map2, "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGameCommentsCanInEvaluateItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGameCommentsCanInEvaluateItemAction", "reportCommentsCanInEvaluateDialogShowEvent", "()V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(c0w1y.toString());
                sb3.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyGameCommentsCanInEvaluateItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyGameCommentsCanInEvaluateItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
