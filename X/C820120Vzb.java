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
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820120Vzb extends C0W06 {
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
            OperateMonitor.onClick(view, C820120Vzb.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820120Vzb(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.E.getValue().observe(fragmentActivity, new C1176204c9(new ALambdaS492S0200000_19(this, fragmentActivity, 106)));
    }

    public static void LIZ(C820120Vzb c820120Vzb, View view) {
        String simpleName;
        c820120Vzb.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C820250Vzo c820250Vzo = new C820250Vzo();
            c820250Vzo.LIZ = c820120Vzb.b.d;
            C820240Vzn.LIZLLL("block_list", c820250Vzo.LIZ());
            Intent intent = new Intent(c820120Vzb.a, (Class<?>) BlackListActivity.class);
            intent.putExtra("theme_mode", !TiktokSkinHelper.isNightMode() ? 1 : 0);
            intent.putExtra("block_type", 0);
            intent.putExtra("enter_from", c820120Vzb.b.d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(c820120Vzb.a, intent, 1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820120Vzb.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyBlockListItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyBlockListItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
