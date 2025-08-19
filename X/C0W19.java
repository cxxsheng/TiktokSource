package X;

import Y.AObjectS157S0100000_19;
import android.content.Intent;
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
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.experiment.UserLabelSocialExposureRevertExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W19, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W19 extends C0W06 {
    public final CommonItemView c;
    public boolean d;

    @Override // X.C0W08
    public final boolean isVisible() {
        if (((Boolean) UserLabelSocialExposureRevertExperiment.LIZ.getValue()).booleanValue() || !C221800mb.LIZ || C3192015n.LIZ) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W19.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(String str) {
        Intent intent = this.a.getIntent();
        String stringExtra = null;
        if (intent != null && intent.getStringExtra("enter_from") != null) {
            Intent intent2 = this.a.getIntent();
            if (intent2 != null) {
                stringExtra = intent2.getStringExtra("enter_from");
            }
        } else {
            stringExtra = this.b.d;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", stringExtra);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("loyal_fans_setting_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyShowIronFansItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyShowIronFansItemAction", "mobClickShowIronFansItemAction", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W19(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        String stringExtra;
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.s.getValue().observe(fragmentActivity, new AObjectS157S0100000_19(this, 84));
        if (isVisible()) {
            Intent intent = fragmentActivity.getIntent();
            String stringExtra2 = null;
            if (intent != null) {
                stringExtra = intent.getStringExtra("enter_from");
            } else {
                stringExtra = null;
            }
            if (Intrinsics.areEqual("loyal_fans_description", stringExtra)) {
                Intent intent2 = fragmentActivity.getIntent();
                if (intent2 != null) {
                    stringExtra2 = intent2.getStringExtra("enter_from");
                }
            } else {
                Intent intent3 = fragmentActivity.getIntent();
                if (intent3 != null) {
                    stringExtra2 = intent3.getStringExtra("previous_page");
                }
            }
            if (Intrinsics.areEqual("loyal_fans_description", stringExtra2) || Intrinsics.areEqual("setting_page", stringExtra2)) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_button");
                eventMapBuilderNewBuilder.appendParam("previous_page", stringExtra2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_privacy_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyShowIronFansItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyShowIronFansItemAction", "<init>", "(Lcom/bytedance/ies/dmt/ui/common/views/CommonItemView;Landroidx/fragment/app/FragmentActivity;)V", "0");
            }
        }
    }

    public static void LIZ(C0W19 c0w19, View view) {
        String simpleName;
        boolean z;
        c0w19.getClass();
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            c0w19.LIZIZ("show");
            if (!c0w19.a.isFinishing()) {
                String string = c0w19.a.getString(R.string.__res_0x7f117e39);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C1464905hc c1464905hc = new C1464905hc(string);
                c1464905hc.LIZIZ = c0w19.a.getString(R.string.__res_0x7f117e3a);
                String string2 = c0w19.a.getString(R.string.__res_0x7f117e39);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c1464905hc.LIZLLL(string2);
                c1464905hc.LIZJ(R.drawable.__res_0x7f08583c);
                c1464905hc.LIZIZ(R.drawable.__res_0x7f085828);
                c0w19.b.getClass();
                Lazy<MutableLiveData<Integer>> lazy = PrivacySettingViewModel.s;
                Integer value = lazy.getValue().getValue();
                boolean z2 = false;
                if (value != null && value.intValue() == 1) {
                    z = false;
                } else {
                    z = true;
                }
                c1464905hc.LJIIJ = z;
                c0w19.b.getClass();
                Integer value2 = lazy.getValue().getValue();
                if (value2 == null || value2.intValue() != 1) {
                    z2 = true;
                }
                c1464905hc.LJIIIZ = z2;
                c1464905hc.LJII = AFLambdaS377S0000000_19.get$arr$(478);
                c1464905hc.LJI = new ALambdaS903S0100000_19(c0w19, 642);
                c1464905hc.LJIIIIZZ = new ALambdaS903S0100000_19(c0w19, 643);
                C0W1G c0w1gLIZ = c1464905hc.LIZ();
                FragmentManager supportFragmentManager = c0w19.a.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                c0w1gLIZ.showDialog(supportFragmentManager, "tag_iron_fans_dialog");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyShowIronFansItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyShowIronFansItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
