package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0P, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0P extends C0W06 {
    public final CommonItemView c;
    public boolean d;
    public C0W06 e;

    @Override // X.C0W08
    public final boolean isVisible() {
        C0W06 c0w06 = this.e;
        if (c0w06 != null) {
            return c0w06.isVisible();
        }
        return false;
    }

    public final void LIZIZ() {
        C0W06 c0w0l;
        int i;
        C0W0R c0w0r;
        View.OnClickListener onClickListener = this.e;
        if ((onClickListener instanceof C0W0R) && (c0w0r = (C0W0R) onClickListener) != null) {
            c0w0r.release();
        }
        if (this.d) {
            c0w0l = new C0W0O(this.a, this.c);
        } else {
            c0w0l = new C0W0L(this.a, this.c);
        }
        this.e = c0w0l;
        CommonItemView commonItemView = this.c;
        if (commonItemView != null) {
            if (isVisible()) {
                i = 0;
            } else {
                i = 8;
            }
            commonItemView.setVisibility(i);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0W0P.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W0P(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.d = C039C.LIZ();
        LIZIZ();
        this.b.getClass();
        PrivacySettingViewModel.n.getValue().observe(fragmentActivity, new C1175904c6(new ALambdaS903S0100000_19(this, 626)));
    }

    public static void LIZ(C0W0P c0w0p, View view) {
        String simpleName;
        C0W06 c0w06 = c0w0p.e;
        if (c0w06 != null) {
            c0w06.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0w0p.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyGameItemActionWrapper", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyGameItemActionWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
