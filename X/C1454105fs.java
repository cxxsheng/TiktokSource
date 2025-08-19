package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenPhoneNumberInputView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1454105fs extends AmeBaseFragment {
    public C1454705fy c;
    public TeenPhoneNumberInputView d;
    public String e = "";
    public DuxButton f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/teenintropage/guide/ageselect/TeenNewUserPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenNewUserPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        DmtEditText editText;
        TeenPhoneNumberInputView teenPhoneNumberInputView = this.d;
        if (teenPhoneNumberInputView != null) {
            editText = teenPhoneNumberInputView.getEditText();
        } else {
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r9, android.os.Bundle r10) {
        /*
            r8 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            super.onViewCreated(r9, r10)
            int r0 = com.ss.android.ugc.aweme.utils.StatusBarUtil.getStatusBarHeight()
            r4 = 0
            r9.setPadding(r4, r0, r4, r4)
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            X.05fy r0 = X.C1454305fu.LIZ(r0)
            r8.c = r0
            android.os.Bundle r2 = r8.getArguments()
            r1 = 1
            if (r2 == 0) goto Lf5
            java.lang.String r0 = "from_reset"
            boolean r0 = r2.getBoolean(r0)
            if (r0 != r1) goto Lf5
            r0 = 1
        L2a:
            r8.g = r0
            r0 = 2131403586(0x7f0aa342, float:1.8428115E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L48
            boolean r0 = r8.g
            if (r0 != 0) goto L43
            com.ss.android.ugc.aweme.compliance.common.ComplianceManager r0 = com.ss.android.ugc.aweme.compliance.common.ComplianceManager.LIZ
            boolean r0 = com.ss.android.ugc.aweme.compliance.common.ComplianceManager.LJIIIIZZ()
            if (r0 == 0) goto L48
        L43:
            java.lang.String r0 = "/2"
            r1.setText(r0)
        L48:
            r0 = 2131394314(0x7f0a7f0a, float:1.8409309E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenPhoneNumberInputView r2 = (com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenPhoneNumberInputView) r2
            r8.d = r2
            r1 = 0
            if (r2 == 0) goto L6b
            X.05ft r0 = new X.05ft
            r0.<init>()
            r2.setPhoneNumberWatcher(r0)
            com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenPhoneNumberInputView r0 = r8.d
            if (r0 == 0) goto L6b
            com.bytedance.ies.dmt.ui.widget.DmtEditText r0 = r0.getEditText()
            if (r0 == 0) goto L6b
            r0.setText(r1)
        L6b:
            r0 = 2131368301(0x7f0a196d, float:1.8356548E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            com.bytedance.dux.button.DuxButton r2 = (com.bytedance.dux.button.DuxButton) r2
            r8.f = r2
            if (r2 == 0) goto L85
            r2.setEnabled(r4)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 1748(0x6d4, float:2.45E-42)
            r1.<init>(r8, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L85:
            r0 = 2131369754(0x7f0a1f1a, float:1.8359495E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L9f
            int r2 = android.os.Build.VERSION.SDK_INT
            r1 = 24
            java.lang.String r0 = "忘记密码时<b><font color='#161823'>给预留的手机号发送验证码</font></b>, 验证家长身份"
            if (r2 < r1) goto Lf0
            android.text.Spanned r0 = android.text.Html.fromHtml(r0, r4)
        L9c:
            r3.setText(r0)
        L9f:
            r0 = 2131379272(0x7f0a4448, float:1.83788E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            if (r2 == 0) goto Lba
            r0 = 2131236471(0x7f081677, float:1.8089165E38)
            r2.setImageResource(r0)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 1749(0x6d5, float:2.451E-42)
            r1.<init>(r8, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        Lba:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            r0.builder()
            java.lang.String r1 = "teen_reserve_tel_page_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r0 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.util.Map r2 = r0.builder()
            java.lang.String r3 = "com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPhoneFragment"
            java.lang.String r4 = "com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPhoneFragment"
            java.lang.String r5 = "mobPageShow"
            java.lang.String r6 = "()V"
            java.lang.String r7 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r1, r2, r3, r4, r5, r6, r7)
            com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenPhoneNumberInputView r0 = r8.d
            if (r0 == 0) goto Lef
            com.bytedance.ies.dmt.ui.widget.DmtEditText r3 = r0.getEditText()
            if (r3 == 0) goto Lef
            r3.requestFocus()
            X.05eZ r2 = new X.05eZ
            r2.<init>()
            r0 = 400(0x190, double:1.976E-321)
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
        Lef:
            return
        Lf0:
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            goto L9c
        Lf5:
            r0 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1454105fs.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a35, viewGroup, false);
    }
}
