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
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListActivity;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820150Vze extends C0W06 {
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C820150Vze.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820150Vze(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        if (C805902yc.LIZ()) {
            this.b.getClass();
            PrivacySettingViewModel.A.getValue().observe(fragmentActivity, new C511900Jvd(new ALambdaS492S0200000_19(this, fragmentActivity, 108)));
        } else {
            this.b.getClass();
            PrivacySettingViewModel.x.getValue().observe(fragmentActivity, new C511900Jvd(new ALambdaS492S0200000_19(this, fragmentActivity, 109)));
        }
    }

    public static void LIZ(C820150Vze c820150Vze, View view) {
        String simpleName;
        c820150Vze.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (C805902yc.LIZ()) {
                C820250Vzo c820250Vzo = new C820250Vzo();
                c820250Vzo.LIZ = c820150Vze.b.d;
                C820240Vzn.LIZLLL("exclude_work_list", c820250Vzo.LIZ());
            } else {
                C820250Vzo c820250Vzo2 = new C820250Vzo();
                c820250Vzo2.LIZ = c820150Vze.b.d;
                C820240Vzn.LIZLLL("exclude_list", c820250Vzo2.LIZ());
            }
            PrivacyPermissionService.LIZIZ.LJJIIJ(-1, "隐私设置页", "点击item:不让Ta看");
            if (C805902yc.LIZ()) {
                Intent intent = new Intent(c820150Vze.a, (Class<?>) PrivacyListActivity.class);
                intent.putExtra("block_type", 1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(c820150Vze.a, intent, 1);
            } else {
                Intent intent2 = new Intent(c820150Vze.a, (Class<?>) BlackListActivity.class);
                intent2.putExtra("theme_mode", !TiktokSkinHelper.isNightMode() ? 1 : 0);
                intent2.putExtra("block_type", 1);
                intent2.putExtra("enter_from", c820150Vze.b.d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(c820150Vze.a, intent2, 1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820150Vze.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyNotLetHimSeeItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyNotLetHimSeeItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
