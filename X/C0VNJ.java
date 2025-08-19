package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VNJ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VNJ extends C0VNG {
    public final String h;
    public EditText i;
    public DmtTextView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public String f2333m;

    @Override // X.C0VNG
    public final void LJ() {
        EditText editText = this.i;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordInput");
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
    }

    @Override // X.C0VNG
    public final View LIZJ() {
        if (this.a.getLayoutResource() <= 0) {
            this.a.setLayoutResource(R.layout.__res_0x7f0d03c4);
        }
        View viewInflate = this.a.inflate();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.l = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3mv_res_0x7f0ac062);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3m6_res_0x7f0ac06d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3m7_res_0x7f0ac06e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s4l), "findViewById(...)");
        DmtTextView dmtTextView = this.j;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS56S0100000_19(this, 34));
        EditText editText = this.i;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordInput");
            editText = null;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: X.0VNY
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                View view = this.a.k;
                DmtTextView dmtTextView2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteButton");
                    view = null;
                }
                int i = 0;
                if (editable == null || editable.length() == 0) {
                    i = 8;
                }
                view.setVisibility(i);
                C0VNJ c0vnj = this.a;
                boolean z = !TextUtils.isEmpty(editable);
                DmtTextView dmtTextView3 = c0vnj.j;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
                } else {
                    dmtTextView2 = dmtTextView3;
                }
                dmtTextView2.setEnabled(z);
            }
        });
        View view = this.k;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteButton");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1330));
        DmtTextView dmtTextView2 = this.j;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
            dmtTextView2 = null;
        }
        dmtTextView2.setEnabled(false);
        if (this.h.length() > 0) {
            DmtTextView dmtTextView3 = this.j;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmBtn");
                dmtTextView3 = null;
            }
            dmtTextView3.setText(this.h);
        }
        C0VO9.LIZIZ(new Runnable() { // from class: X.0VNc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strOptString;
                JSONObject jSONObject;
                C0VNJ c0vnj = this.a;
                JSONObject jSONObject2 = c0vnj.f;
                if (jSONObject2 != null && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data")) != null) {
                    strOptString = jSONObject.optString("verify_ticket");
                } else {
                    strOptString = null;
                }
                c0vnj.f2333m = strOptString;
            }
        }, "PasswordAuthenticator");
        View view2 = this.l;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyView");
            return null;
        }
        return view2;
    }

    public final void LJFF(Integer num, String str, String str2) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_url", this.g);
        c793650Uy0.LJFF("verify_way", "code_verify");
        c793650Uy0.LIZ(0, "verify_pass");
        if (num != null) {
            num.intValue();
            c793650Uy0.LIZ(num.intValue(), "error_code");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_pass", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.PasswordAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.PasswordAuthenticator", "onPasswordFailed", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
        LIZ();
        if (TextUtils.isEmpty(str2)) {
            AppCompatActivity appCompatActivityLIZIZ = LIZIZ();
            if (appCompatActivityLIZIZ != null) {
                str2 = appCompatActivityLIZIZ.getString(R.string.__res_0x7f110709);
            } else {
                str2 = null;
            }
        }
        DmtToast.makeNegativeToast(LIZIZ(), str2).show();
        InterfaceC800920VNf interfaceC800920VNf = this.b;
        if (interfaceC800920VNf != null) {
            interfaceC800920VNf.onError(num, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VNJ(AppCompatActivity activity, ViewStub viewStub, InterfaceC800920VNf authCallback, String btnWord) {
        super(activity, viewStub, authCallback);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(authCallback, "authCallback");
        Intrinsics.checkNotNullParameter(btnWord, "btnWord");
        this.h = btnWord;
    }
}
