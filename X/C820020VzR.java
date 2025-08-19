package X;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VzR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820020VzR extends C0W06 {
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        return C19362310iI.LIZIZ.LJJII();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C820020VzR.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820020VzR(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.y.getValue().observe(fragmentActivity, new C03M2(new ALambdaS492S0200000_19(this, fragmentActivity, 110)));
    }

    public static void LIZ(C820020VzR c820020VzR, View view) {
        String simpleName;
        c820020VzR.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Intent intent = new Intent(c820020VzR.a, (Class<?>) BlackListActivity.class);
            intent.putExtra("theme_mode", !TiktokSkinHelper.isNightMode() ? 1 : 0);
            intent.putExtra("block_type", 4);
            intent.putExtra("enter_from", c820020VzR.b.d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(c820020VzR.a, intent, 1);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "privacy_setting");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mute_story_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyNotSeeDailyItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyNotSeeDailyItemAction", "mobMuteStoryList", "()V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820020VzR.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyNotSeeDailyItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyNotSeeDailyItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
