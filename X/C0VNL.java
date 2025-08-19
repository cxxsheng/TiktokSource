package X;

import Y.ACallableS406S0100000_19;
import Y.AContinuationS668S0100000_19;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.KeyEventDispatcher;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthApi;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VNL extends C0VNG implements View.OnClickListener, C0VN8 {
    public final boolean h;
    public C800940VNh i;
    public TextView j;
    public EditText k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f2336m;
    public View n;
    public boolean o;
    public String p;
    public final C0VNV q;

    @Override // X.C0VNG
    public final void LJ() {
        EditText editText = this.k;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsEditView");
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
    }

    @Override // X.C0VN8
    public final boolean onBackPressed() {
        if (!this.o) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_url", this.g);
            c793650Uy0.LJFF("page_type", "down_receive");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_return", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.SmsCodeAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.SmsCodeAuthenticator", "onBackPressed", "()Z", "0");
        }
        return this.o;
    }

    @Override // X.C0VNG
    public final View LIZJ() {
        if (this.a.getLayoutResource() <= 0) {
            this.a.setLayoutResource(R.layout.__res_0x7f0d03c6);
        }
        View viewInflate = this.a.inflate();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.n = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3mv_res_0x7f0ac062);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f2336m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3m__res_0x7f0ac072);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3nb_res_0x7f0ac076);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3m9_res_0x7f0ac070);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        EditText editText = this.k;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsEditView");
            editText = null;
        }
        editText.addTextChangedListener(this.q);
        View view = this.f2336m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteButton");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        TextView textView = this.j;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resendCodeBtn");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        DmtTextView dmtTextView = this.l;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmButton");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, this);
        LJI(false);
        this.i = new C800940VNh(60000L, new C800930VNg() { // from class: X.0VNZ
            @Override // X.InterfaceC800950VNi
            public final void onStart() {
                TextView textView2 = this.LIZ.j;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resendCodeBtn");
                    textView2 = null;
                }
                textView2.setEnabled(false);
            }

            @Override // X.InterfaceC800950VNi
            public final void onFinish() {
                TextView textView2 = this.LIZ.j;
                TextView textView3 = null;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resendCodeBtn");
                    textView2 = null;
                }
                textView2.setText("重新发送");
                TextView textView4 = this.LIZ.j;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resendCodeBtn");
                } else {
                    textView3 = textView4;
                }
                textView3.setEnabled(true);
            }

            @Override // X.InterfaceC800950VNi
            public final void onTick(long j) {
                TextView textView2 = this.LIZ.j;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resendCodeBtn");
                    textView2 = null;
                }
                textView2.setText(new StringBuilder(String.valueOf(j / 1000)).toString());
            }
        });
        if (LIZIZ() instanceof C0VN9) {
            KeyEventDispatcher.Component componentLIZIZ = LIZIZ();
            Intrinsics.checkNotNull(componentLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.interfaces.IBackPressManager");
            ((C0VN9) componentLIZIZ).h1(this);
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_url", this.g);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_receive_sms_page", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.SmsCodeAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.SmsCodeAuthenticator", "initViews", "(Landroid/view/View;)V", "0");
        Task.callInBackground(new ACallableS406S0100000_19(this, 11));
        View view2 = this.n;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyView");
            return null;
        }
        return view2;
    }

    public final void LJIIIIZZ() {
        Task<C0VN6> taskSendSmsCode;
        TextView textView = null;
        if (Intrinsics.areEqual(this.g, "/passport/auth/lark_login/")) {
            TwoStepAuthApi.Api api = TwoStepAuthApi.LIZ;
            String larkEmployeeTicket = this.p;
            Intrinsics.checkNotNullParameter(larkEmployeeTicket, "larkEmployeeTicket");
            if (PassportErrorInterceptRefactorExp.LIZ()) {
                taskSendSmsCode = TwoStepAuthApi.LIZ(37, null, larkEmployeeTicket);
            } else {
                try {
                    taskSendSmsCode = TwoStepAuthApi.LIZ.sendSmsCode(37, null, larkEmployeeTicket);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.two", "lar3sensmscod", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                    return;
                }
            }
        } else {
            TwoStepAuthApi.Api api2 = TwoStepAuthApi.LIZ;
            String verifyTicket = this.p;
            Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
            if (PassportErrorInterceptRefactorExp.LIZ()) {
                taskSendSmsCode = TwoStepAuthApi.LIZ(22, verifyTicket, null);
            } else {
                try {
                    taskSendSmsCode = TwoStepAuthApi.LIZ.sendSmsCode(22, verifyTicket, null);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.tw.two", "sensmscod", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
                    return;
                }
            }
        }
        if (taskSendSmsCode != null) {
            TextView textView2 = this.j;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resendCodeBtn");
            } else {
                textView = textView2;
            }
            textView.setEnabled(false);
            taskSendSmsCode.continueWith(new AContinuationS668S0100000_19(this, 22), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void LJI(boolean z) {
        DmtTextView dmtTextView = this.l;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmButton");
            dmtTextView = null;
        }
        dmtTextView.setEnabled(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, C0VNL.class.getName());
            LJFF(this, view);
        }
    }

    public final void LJII(Integer num, String str) {
        String string;
        LIZ();
        AppCompatActivity appCompatActivityLIZIZ = LIZIZ();
        if (appCompatActivityLIZIZ == null || (string = appCompatActivityLIZIZ.getString(R.string.__res_0x7f112c3b)) == null) {
            string = "发生错误，请稍后再试";
        }
        if (num != null && num.intValue() != 1066 && !TextUtils.isEmpty(str)) {
            string = str;
        }
        DmtToast.makeNeutralToast(LIZIZ(), string).show();
        InterfaceC800920VNf interfaceC800920VNf = this.b;
        if (interfaceC800920VNf != null) {
            interfaceC800920VNf.onError(num, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C0VNL r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VNL.LJFF(X.0VNL, android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0VNV] */
    public C0VNL(AppCompatActivity activity, ViewStub stub, InterfaceC800920VNf authCallback, boolean z) {
        super(activity, stub, authCallback);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(stub, "stub");
        Intrinsics.checkNotNullParameter(authCallback, "authCallback");
        this.h = z;
        this.p = "";
        this.q = new SimpleTextWatcher() { // from class: X.0VNV
            /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void afterTextChanged(android.text.Editable r6) {
                /*
                    r5 = this;
                    X.0VNL r0 = r5.a
                    android.view.View r1 = r0.f2336m
                    r4 = 0
                    if (r1 != 0) goto Ld
                    java.lang.String r0 = "deleteButton"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r1 = r4
                Ld:
                    r3 = 1
                    if (r6 == 0) goto L5d
                    int r0 = r6.length()
                    if (r0 == 0) goto L5d
                    r0 = 0
                L17:
                    r1.setVisibility(r0)
                    X.0VNL r2 = r5.a
                    android.widget.EditText r0 = r2.k
                    java.lang.String r1 = "smsEditView"
                    if (r0 != 0) goto L29
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    if (r0 == 0) goto L58
                L29:
                    android.widget.EditText r0 = r2.k
                    if (r0 != 0) goto L31
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r0 = r4
                L31:
                    android.text.Editable r0 = r0.getText()
                    java.lang.String r0 = r0.toString()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto L5b
                    android.widget.EditText r0 = r2.k
                    if (r0 != 0) goto L59
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                L46:
                    android.text.Editable r0 = r4.getText()
                    java.lang.String r0 = r0.toString()
                    int r1 = r0.length()
                    r0 = 4
                    if (r1 != r0) goto L5b
                L55:
                    r2.LJI(r3)
                L58:
                    return
                L59:
                    r4 = r0
                    goto L46
                L5b:
                    r3 = 0
                    goto L55
                L5d:
                    r0 = 8
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0VNV.afterTextChanged(android.text.Editable):void");
            }
        };
    }
}
