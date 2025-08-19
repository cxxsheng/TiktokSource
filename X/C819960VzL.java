package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819960VzL extends C0W06 {
    public final CommonItemView c;

    @Override // X.C0W08
    public final boolean isVisible() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C819960VzL.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C819960VzL(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.b.getClass();
        PrivacySettingViewModel.f12321O.getValue().observe(fragmentActivity, new C511850JvY(new ALambdaS903S0100000_19(this, 628)));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C819960VzL r4, android.view.View r5) {
        /*
            r4.getClass()
            com.bytedance.ies.ugc.aha.util.ui.ClickUtils r0 = com.bytedance.ies.ugc.aha.util.ui.ClickUtils.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r5)
            if (r0 != 0) goto L2a
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r0 = r4.c
            if (r0 == 0) goto L28
            boolean r0 = r0.LJIIIZ()
            r3 = 1
            if (r0 != r3) goto L28
        L19:
            com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel r2 = r4.b
            kotlin.jvm.internal.ALambdaS123S0101000_19 r1 = new kotlin.jvm.internal.ALambdaS123S0101000_19
            r0 = 16
            r1.<init>(r3, r4, r0)
            java.lang.String r0 = "disable_im_typing_push"
            r2.al1(r3, r0, r1)
            goto L2a
        L28:
            r3 = 0
            goto L19
        L2a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L79
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L85
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L79
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L85
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L79
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L79
            r2.<init>()     // Catch: java.lang.Exception -> L79
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L79
            r2.append(r0)     // Catch: java.lang.Exception -> L79
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L79
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L79
            r2.append(r0)     // Catch: java.lang.Exception -> L79
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L79
            if (r5 == 0) goto L5c
            goto L5e
        L5c:
            r0 = 0
            goto L66
        L5e:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L79
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L79
        L66:
            r2.append(r0)     // Catch: java.lang.Exception -> L79
            r2.append(r1)     // Catch: java.lang.Exception -> L79
            r2.append(r3)     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L79
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L79
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L79
            return
        L79:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.set.ui.act1.PrivacyImTypingStatusItemAction"
            java.lang.String r2 = "com_ss_android_ugc_aweme_setting_ui_action_PrivacyImTypingStatusItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C819960VzL.LIZ(X.0VzL, android.view.View):void");
    }
}
