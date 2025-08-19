package X;

import O.O;
import Y.ACallableS406S0100000_19;
import Y.AContinuationS668S0100000_19;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.KeyEventDispatcher;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.android.ClipboardCompat;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthApi;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VNK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VNK extends C0VNG implements View.OnClickListener, C0VN8 {
    public final String h;
    public View i;
    public TextView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f2334m;
    public TextView n;
    public C800940VNh o;
    public HandlerC276560Alv p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2335t;
    public int u;
    public long v;

    @Override // X.C0VN8
    public final boolean onBackPressed() {
        if (!this.f2335t) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_url", this.g);
            c793650Uy0.LJFF("page_type", "up_send");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_return", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "onBackPressed", "()Z", "0");
        }
        return this.f2335t;
    }

    @Override // X.C0VNG
    public final View LIZJ() {
        boolean z;
        String string;
        boolean zHasSystemFeature;
        Task<C0VNX> taskFetchUpSmsContent;
        Task<TContinuationResult> taskContinueWith;
        if (this.a.getLayoutResource() <= 0) {
            this.a.setLayoutResource(R.layout.__res_0x7f0d03c5);
        }
        View viewInflate = this.a.inflate();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.i = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3m__res_0x7f0ac072);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3nd_res_0x7f0ac078);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.i;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3m9_res_0x7f0ac070);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.i;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3na_res_0x7f0ac075);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.n = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        String str = this.h;
        int i = 0;
        int i2 = 1;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            TextView textView = this.n;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("remindView");
                textView = null;
            }
            textView.setText(this.h);
        }
        View view4 = this.i;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._3m5_res_0x7f0ac06c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f2334m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        C1362860lSb.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View view5 = this.f2334m;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openSmsBtn");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, this);
        TextView textView2 = this.k;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsTargetText");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        TextView textView3 = this.l;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSmsBtn");
            textView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        TextView textView4 = this.l;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSmsBtn");
            textView4 = null;
        }
        textView4.setEnabled(false);
        TextView textView5 = this.l;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmSmsBtn");
            textView5 = null;
        }
        new StringBuilder();
        AppCompatActivity appCompatActivityLIZIZ = LIZIZ();
        if (appCompatActivityLIZIZ != null) {
            string = appCompatActivityLIZIZ.getString(R.string.__res_0x7f113a6a);
        } else {
            string = null;
        }
        textView5.setText(O.C(string, " (5s)"));
        View view6 = this.f2334m;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openSmsBtn");
            view6 = null;
        }
        AppCompatActivity appCompatActivityLIZIZ2 = LIZIZ();
        if (appCompatActivityLIZIZ2 != null && appCompatActivityLIZIZ2.getPackageManager() != null) {
            zHasSystemFeature = appCompatActivityLIZIZ2.getPackageManager().hasSystemFeature("android.hardware.telephony");
        } else {
            zHasSystemFeature = false;
        }
        if (!zHasSystemFeature) {
            i2 = 0;
            i = 8;
        }
        view6.setVisibility(i);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_url", this.g);
        c793650Uy0.LIZ(i2, "is_edit_show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_edit_sms", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "initViews", "()V", "0");
        if (LIZIZ() instanceof C0VN9) {
            KeyEventDispatcher.Component componentLIZIZ = LIZIZ();
            Intrinsics.checkNotNull(componentLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.interfaces.IBackPressManager");
            ((C0VN9) componentLIZIZ).h1(this);
        }
        HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(LIZIZ());
        QmiHandler.setName2(handlerC276560Alv, "SendSmsAuthenticator_initViews_handler");
        this.p = handlerC276560Alv;
        if (this.c) {
            TwoStepAuthApi.Api api = TwoStepAuthApi.LIZ;
            C0VXD.LIZ(IaC.INSTANCE).LIZ();
            String aid = String.valueOf(1128);
            Intrinsics.checkNotNullParameter(aid, "aid");
            if (PassportErrorInterceptRefactorExp.LIZ()) {
                final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                HashMap map = new HashMap();
                map.put("aid", aid);
                BDAccountDelegate.getCommonRequestProxy().LJI("/passport/upsms/gen_verify_ticket/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VNQ
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final void onResponse(BaseApiResponse baseApiResponse) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        JSONObject jSONObject;
                        try {
                            TaskCompletionSource<C0VNX> taskCompletionSource2 = taskCompletionSource;
                            if (baseApiResponse != null && (jSONObject = baseApiResponse.result) != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                            taskCompletionSource2.trySetResult(GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0VNX.class));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.TwoStepAuthApi$fetchUpSmsContent$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            AccountLog.LIZLLL("TwoStepAuthApi", e);
                            taskCompletionSource.LIZLLL(e);
                        }
                    }
                });
                taskFetchUpSmsContent = taskCompletionSource.getTask();
            } else {
                try {
                    taskFetchUpSmsContent = TwoStepAuthApi.LIZ.fetchUpSmsContent(aid);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.two", "fetupsmscon2", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                    taskFetchUpSmsContent = null;
                }
            }
            if (taskFetchUpSmsContent != null && (taskContinueWith = taskFetchUpSmsContent.continueWith(new AContinuationS668S0100000_19(this, 19))) != 0) {
                taskContinueWith.continueWith(new AContinuationS668S0100000_19(this, 20), Task.UI_THREAD_EXECUTOR);
            }
        } else if (this.f != null) {
            Task.callInBackground(new ACallableS406S0100000_19(this, 10)).continueWith(new AContinuationS668S0100000_19(this, 18), Task.UI_THREAD_EXECUTOR);
        }
        View view7 = this.i;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bodyView");
            return null;
        }
        return view7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, C0VNK.class.getName());
            LJFF(this, view);
        }
    }

    public static void LJFF(final C0VNK c0vnk, View view) {
        Integer numValueOf;
        String string;
        c0vnk.getClass();
        String simpleName = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id._3m5_res_0x7f0ac06c) {
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("enter_url", c0vnk.g);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_edit_msg", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com_ss_android_ugc_aweme_account_business_twostep_SendSmsAuthenticator__onClick$___twin___", "(Landroid/view/View;)V", "0");
                C817820Vvt.LIZ(c0vnk.LIZIZ(), c0vnk.s, c0vnk.r);
            } else if (numValueOf.intValue() == R.id._3m9_res_0x7f0ac070) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c0vnk.u == 1) {
                    C793650Uy0 c793650Uy02 = new C793650Uy0();
                    c793650Uy02.LJFF("n_times_click", String.valueOf(c0vnk.u));
                    c793650Uy02.LJFF("n_click_interval", null);
                    c793650Uy02.LJFF("enter_url", c0vnk.g);
                    c793650Uy02.LJFF("action_type", "up_send");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_msg_done", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com_ss_android_ugc_aweme_account_business_twostep_SendSmsAuthenticator__onClick$___twin___", "(Landroid/view/View;)V", "0");
                } else {
                    C793650Uy0 c793650Uy03 = new C793650Uy0();
                    c793650Uy03.LIZ(c0vnk.u, "n_times_click");
                    c793650Uy03.LJFF("n_click_interval", String.valueOf(jCurrentTimeMillis - c0vnk.v));
                    c793650Uy03.LJFF("action_type", "up_send");
                    c793650Uy03.LJFF("enter_url", c0vnk.g);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_msg_done", c793650Uy03.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com_ss_android_ugc_aweme_account_business_twostep_SendSmsAuthenticator__onClick$___twin___", "(Landroid/view/View;)V", "0");
                }
                c0vnk.u++;
                c0vnk.v = jCurrentTimeMillis;
                AppCompatActivity appCompatActivityLIZIZ = c0vnk.LIZIZ();
                if (appCompatActivityLIZIZ != null) {
                    string = appCompatActivityLIZIZ.getString(R.string.__res_0x7f118785);
                } else {
                    string = null;
                }
                AppCompatActivity appCompatActivityLIZIZ2 = c0vnk.LIZIZ();
                if (appCompatActivityLIZIZ2 != null) {
                    C0VO9.LIZJ(new C0VNW(c0vnk, string, appCompatActivityLIZIZ2));
                }
                HandlerC276560Alv handlerC276560Alv = c0vnk.p;
                if (handlerC276560Alv == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("handler");
                    handlerC276560Alv = null;
                }
                handlerC276560Alv.postDelayed(new Runnable() { // from class: X.0VNM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task<C0VNE> taskVerifySms;
                        C0VNK c0vnk2 = this.a;
                        c0vnk2.getClass();
                        TwoStepAuthApi.Api api = TwoStepAuthApi.LIZ;
                        String str = c0vnk2.q;
                        C0VXD.LIZ(IaC.INSTANCE).LIZ().getClass();
                        String aid = String.valueOf(1128);
                        Intrinsics.checkNotNullParameter(aid, "aid");
                        if (PassportErrorInterceptRefactorExp.LIZ()) {
                            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            HashMap map = new HashMap();
                            if (str == null) {
                                str = "";
                            }
                            map.put("verify_ticket", str);
                            map.put("aid", aid);
                            BDAccountDelegate.getCommonRequestProxy().LJI("/passport/upsms/verify/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VNS
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                                public final void onResponse(BaseApiResponse baseApiResponse) {
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                    JSONObject jSONObject;
                                    try {
                                        TaskCompletionSource<C0VNE> taskCompletionSource2 = taskCompletionSource;
                                        if (baseApiResponse != null && (jSONObject = baseApiResponse.result) != null) {
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                        } else {
                                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                                        }
                                        taskCompletionSource2.trySetResult(GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0VNE.class));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.TwoStepAuthApi$verifySms$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                                        AccountLog.LIZLLL("TwoStepAuthApi", e);
                                        taskCompletionSource.LIZLLL(e);
                                    }
                                }
                            });
                            taskVerifySms = taskCompletionSource.getTask();
                        } else {
                            try {
                                taskVerifySms = TwoStepAuthApi.LIZ.verifySms(str, aid);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.two", "versms", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                            }
                        }
                        if (taskVerifySms != null) {
                            taskVerifySms.continueWith(new AContinuationS668S0100000_19(c0vnk2, 21), Task.UI_THREAD_EXECUTOR);
                            return;
                        }
                        c0vnk2.LJI(null, "TwoStepAuthApi.verifySms bolts Task null", null);
                    }
                }, PageSessionHandleDelay.DEFAULT);
            } else if (numValueOf.intValue() == R.id._3nd_res_0x7f0ac078) {
                ClipboardCompat.setText(c0vnk.LIZIZ(), "", c0vnk.s);
                DmtToast.makeNeutralToast(c0vnk.LIZIZ(), R.string.__res_0x7f111f1e).show();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0vnk.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tw.SendSmsAuthenticator", "com_ss_android_ugc_aweme_account_business_twostep_SendSmsAuthenticator_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public /* synthetic */ C0VNK(AppCompatActivity appCompatActivity, ViewStub viewStub, InterfaceC800920VNf interfaceC800920VNf) {
        this(appCompatActivity, viewStub, interfaceC800920VNf, "");
    }

    public final void LJI(Integer num, String str, String str2) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_url", this.g);
        c793650Uy0.LJFF("verify_way", "sms_verify");
        c793650Uy0.LIZ(0, "verify_pass");
        if (num != null) {
            num.intValue();
            c793650Uy0.LIZ(num.intValue(), "error_code");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_pass", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "onSmsFailed", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
        LIZ();
        if (TextUtils.isEmpty(str2)) {
            AppCompatActivity appCompatActivityLIZIZ = LIZIZ();
            if (appCompatActivityLIZIZ != null) {
                str2 = appCompatActivityLIZIZ.getString(R.string.__res_0x7f110709);
            } else {
                str2 = null;
            }
        }
        DmtToast.makeNeutralToast(LIZIZ(), str2).show();
        InterfaceC800920VNf interfaceC800920VNf = this.b;
        if (interfaceC800920VNf != null) {
            interfaceC800920VNf.onError(num, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VNK(AppCompatActivity activity, ViewStub viewStub, InterfaceC800920VNf authCallback, String remindText) {
        super(activity, viewStub, authCallback);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(authCallback, "authCallback");
        Intrinsics.checkNotNullParameter(remindText, "remindText");
        this.h = remindText;
        this.u = 1;
    }
}
