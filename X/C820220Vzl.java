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

/* renamed from: X.0Vzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820220Vzl extends C0W06 {
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        IExternalContactService contactService;
        IIMService iIMService = IMProxy.get();
        if (iIMService == null || (contactService = iIMService.getContactService()) == null) {
            return false;
        }
        contactService.LJJJJZ();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C820220Vzl.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820220Vzl(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.j.getValue().observe(fragmentActivity, new C511860JvZ(new ALambdaS903S0100000_19(this, 612)));
    }

    public static void LIZ(C820220Vzl c820220Vzl, View view) {
        String simpleName;
        IIMService iIMService;
        IExternalContactService contactService;
        c820220Vzl.getClass();
        if (!ClickUtils.LIZ.isDoubleClick(view, 500L)) {
            C820250Vzo c820250Vzo = new C820250Vzo();
            c820250Vzo.LIZ = c820220Vzl.b.d;
            C820240Vzn.LIZLLL("click_online_status_privacy", c820250Vzo.LIZ());
            if (!c820220Vzl.a.isFinishing() && (iIMService = IMProxy.get()) != null && (contactService = iIMService.getContactService()) != null) {
                FragmentManager supportFragmentManager = c820220Vzl.a.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                contactService.LJJII(supportFragmentManager, c820220Vzl.b.d, new ALambdaS903S0100000_19(c820220Vzl, 613));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820220Vzl.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyActiveStatusItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyActiveStatusItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
