package X;

import Y.ACListenerS56S0100000_19;
import Y.ACallableS406S0100000_19;
import Y.AContinuationS668S0100000_19;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VNF extends C0VNG implements AmeSSActivity.IOnActivityResultListener {
    public LinearLayout h;
    public ACListenerS56S0100000_19 i;
    public String j;

    @Override // X.C0VNG
    public final View LIZJ() {
        if (this.a.getLayoutResource() <= 0) {
            this.a.setLayoutResource(R.layout.__res_0x7f0d03c7);
        }
        View viewInflate = this.a.inflate();
        if (viewInflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3nf_res_0x7f0ac07a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.i = new ACListenerS56S0100000_19(this, 31);
            if (this.f != null) {
                Task.callInBackground(new ACallableS406S0100000_19(this, 7)).continueWith(new AContinuationS668S0100000_19(this, 14), Task.UI_THREAD_EXECUTOR);
            }
        }
        return viewInflate;
    }

    public final void LJFF(Integer num, String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_url", this.g);
        c793650Uy0.LJFF("verify_way", "third_party_verify");
        c793650Uy0.LIZ(0, "verify_pass");
        if (num != null) {
            num.intValue();
            c793650Uy0.LIZ(num.intValue(), "error_code");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_pass", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.ThirdPartyAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.ThirdPartyAuthenticator", "onThirdPartyFailed", "(Ljava/lang/Integer;Ljava/lang/String;)V", "0");
        LIZ();
        DmtToast.makeNegativeToast(LIZIZ(), R.string.__res_0x7f110709).show();
        InterfaceC800920VNf interfaceC800920VNf = this.b;
        if (interfaceC800920VNf != null) {
            interfaceC800920VNf.onError(num, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VNF(AppCompatActivity activity, ViewStub viewStub, InterfaceC800920VNf authCallback) {
        super(activity, viewStub, authCallback);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(authCallback, "authCallback");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r13, int r14, android.content.Intent r15) {
        /*
            r12 = this;
            r0 = 123(0x7b, float:1.72E-43)
            if (r13 != r0) goto L50
            r0 = -1
            r3 = 0
            if (r14 != r0) goto L5f
            if (r15 == 0) goto L57
            java.lang.String r0 = "ori_platform"
            java.lang.String r5 = r15.getStringExtra(r0)
            java.lang.String r0 = "ori_platform_app_id"
            java.lang.String r6 = r15.getStringExtra(r0)
            if (r6 != 0) goto L1a
        L18:
            java.lang.String r6 = ""
        L1a:
            if (r15 == 0) goto L51
            java.lang.String r0 = "AUTHORIZE_OK_STATE"
            java.lang.String r8 = r15.getStringExtra(r0)
            java.lang.String r0 = "AUTHORIZE_OK_CODE"
            java.lang.String r7 = r15.getStringExtra(r0)
            java.lang.String r0 = "AUTHORIZE_OK_OPEN_ID"
            java.lang.String r9 = r15.getStringExtra(r0)
            java.lang.String r0 = "AUTHORIZE_OK_ACCESS_TOKEN"
            java.lang.String r10 = r15.getStringExtra(r0)
            java.lang.String r0 = "AUTHORIZE_OK_EXPIRE_IN"
            java.lang.String r11 = r15.getStringExtra(r0)
        L3a:
            com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthApi$Api r0 = com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthApi.LIZ
            java.lang.String r4 = r12.j
            bolts.Task r2 = com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthApi.LIZIZ(r4, r5, r6, r7, r8, r9, r10, r11)
            if (r2 == 0) goto L59
            Y.AContinuationS668S0100000_19 r1 = new Y.AContinuationS668S0100000_19
            r0 = 15
            r1.<init>(r12, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            r2.continueWith(r1, r0)
        L50:
            return
        L51:
            r8 = r3
            r7 = r3
            r9 = r3
            r10 = r3
            r11 = r3
            goto L3a
        L57:
            r5 = r3
            goto L18
        L59:
            java.lang.String r0 = "TwoStepAuthApi.verifyThirdParty bolts Task null"
            r12.LJFF(r3, r0)
            return
        L5f:
            if (r15 == 0) goto L76
            java.lang.String r1 = "error_code"
            r0 = 0
            int r0 = r15.getIntExtra(r1, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "description"
            java.lang.String r3 = r15.getStringExtra(r0)
        L72:
            r12.LJFF(r1, r3)
            return
        L76:
            r1 = r3
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VNF.onActivityResult(int, int, android.content.Intent):void");
    }
}
