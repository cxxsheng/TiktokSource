package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820660W1d extends C0W06 {
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        boolean z = false;
        if ((!C0W2B.LIZIZ.LIZ().booleanValue()) && C2397761Imx.LIZIZ.getPushFollowerCommentUtils().getPushComment2FollowerStatus() < 0 && C855730Xaq.LIZJ.LIZ(0, "view_comment_block_keyword") != 1 && C0W1N.LIZIZ.LIZ(0, "disable_favorite_permission") == 1) {
            z = true;
        }
        return !z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C820660W1d.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820660W1d(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0W1e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C820660W1d c820660W1d = this.a;
                c820660W1d.getClass();
                boolean z = false;
                if (C855730Xaq.LIZJ.LIZ(0, "view_comment_block_keyword") == 1) {
                    z = true;
                }
                if (!C0W2B.LIZIZ.LIZ().booleanValue() && !C2397761Imx.LIZIZ.getPushFollowerCommentUtils().canShowSwitch() && !z) {
                    CommonItemView commonItemView2 = c820660W1d.c;
                    if (commonItemView2 != null) {
                        commonItemView2.setLeftText(c820660W1d.a.getString(R.string.__res_0x7f117c14));
                        return;
                    }
                    return;
                }
                CommonItemView commonItemView3 = c820660W1d.c;
                if (commonItemView3 == null) {
                    return;
                }
                commonItemView3.setLeftText(c820660W1d.a.getString(R.string.__res_0x7f117e0b));
            }
        });
    }

    public static void LIZ(C820660W1d c820660W1d, View view) {
        c820660W1d.getClass();
        String simpleName = null;
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            C820250Vzo c820250Vzo = new C820250Vzo();
            c820250Vzo.LIZ = c820660W1d.b.d;
            C820240Vzn.LIZLLL("click_like_n_comment_privacy", c820250Vzo.LIZ());
            C0W2A c0w2a = new C0W2A();
            FragmentTransaction fragmentTransactionBeginTransaction = c820660W1d.a.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            fragmentTransactionBeginTransaction.replace(R.id.un6, c0w2a, (String) null);
            fragmentTransactionBeginTransaction.addToBackStack(null);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820660W1d.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyLikeAndCommentAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyLikeAndCommentAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
