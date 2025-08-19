package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820470W0k extends C0W06 {
    public static final int e;
    public static final boolean f;
    public static final boolean g;
    public final CommonItemView c;
    public boolean d;

    @Override // X.C0W08
    public final boolean isVisible() {
        if (g && this.d && e != 0 && f) {
            return true;
        }
        return false;
    }

    static {
        IMProxy.get().getContactService().LJJJJZ();
        e = 2;
        IMProxy.get().getExperimentService().LJJIIZI();
        f = true;
        IMProxy.get().getExperimentService().LJJIL();
        g = false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C820470W0k.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820470W0k(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.d = true;
        this.b.getClass();
        PrivacySettingViewModel.f12321O.getValue().observe(fragmentActivity, new C511910Jve(new ALambdaS903S0100000_19(this, 615)));
        this.b.getClass();
        PrivacySettingViewModel.j.getValue().observe(fragmentActivity, new C511910Jve(new ALambdaS903S0100000_19(this, 616)));
    }

    public static void LIZ(C820470W0k c820470W0k, View view) {
        String simpleName;
        IIMService iIMService;
        IExternalContactService contactService;
        c820470W0k.getClass();
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L) && !c820470W0k.a.isFinishing() && (iIMService = IMProxy.get()) != null && (contactService = iIMService.getContactService()) != null) {
            FragmentManager supportFragmentManager = c820470W0k.a.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            contactService.LJJIIZI(supportFragmentManager, c820470W0k.b.d, new ALambdaS903S0100000_19(c820470W0k, 617));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820470W0k.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ui.act1.PrivacyChattingStatusItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyChattingStatusItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
