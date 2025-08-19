package X;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerGameCPActivity;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0O, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0O extends C0W06 implements C0W0R {
    @Override // X.C0W0R
    public final void release() {
    }

    @Override // X.C0W08
    public final boolean isVisible() {
        return C039C.LIZ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W0O.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W0O(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (commonItemView != null) {
            commonItemView.setLeftText(fragmentActivity.getString(R.string.__res_0x7f117e15));
            commonItemView.setRightText("");
        }
    }

    public static void LIZ(C0W0O c0w0o, View view) {
        String simpleName;
        c0w0o.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            HashMap map = new HashMap();
            map.put("user_type", "user");
            map.put("promote_scene", "official");
            map.put("module_name", "private_rights_game_icon");
            map.put("attr", "{}");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_module_click", map, "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGameMainItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyGameMainItemAction", "reportClickEvent", "()V", "0");
            Intent intent = new Intent(c0w0o.a, (Class<?>) PrivacyManagerGameCPActivity.class);
            intent.putExtra("enter_from", c0w0o.b.d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c0w0o.a, intent);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w0o.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyGameMainItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyGameMainItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
