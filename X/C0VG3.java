package X;

import X.C0VG3;
import X.C0XNL;
import X.C800460VLl;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.authorize.VerifyActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VG3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VG3 extends BaseAccountFlowFragment {
    public static final /* synthetic */ int V = 0;
    public String L;
    public String M;
    public DmtTextView N;

    /* renamed from: O, reason: collision with root package name */
    public DmtTextView f2330O;
    public AccountPhoneSmsView P;
    public DuxAccountActionButton Q;
    public C0V0J R;
    public int S;
    public String T;
    public final C0VG4 U = new AbstractC794490UzM() { // from class: X.0VG4
        @Override // X.AbstractC795540V2n
        public final /* bridge */ /* synthetic */ void LJ(BaseApiResponse baseApiResponse) {
        }

        @Override // X.AbstractC795540V2n
        public final void LJFF(BaseApiResponse baseApiResponse) {
            C795050V0q response = (C795050V0q) baseApiResponse;
            Intrinsics.checkNotNullParameter(response, "response");
            if (this.c.getActivity() != null) {
                C0VG3 c0vg3 = this.c;
                AccountPhoneSmsView accountPhoneSmsView = c0vg3.P;
                if (accountPhoneSmsView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApsvCode");
                    accountPhoneSmsView = null;
                }
                IBinder windowToken = accountPhoneSmsView.getWindowToken();
                Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
                c0vg3.IV(windowToken);
                Intent intent = new Intent();
                intent.putExtra("ticket", response.LIZ);
                FragmentActivity activity = this.c.getActivity();
                Intrinsics.checkNotNull(activity);
                activity.setResult(-1, intent);
                C0VHW.LIZ().LIZIZ(new C799310VHa(response.LIZ, -1, this.c.YV(), this.c.T));
                FragmentActivity activity2 = this.c.getActivity();
                Intrinsics.checkNotNull(activity2);
                activity2.finish();
            }
        }

        @Override // X.AbstractC795540V2n
        public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
            C795050V0q response = (C795050V0q) baseApiResponse;
            Intrinsics.checkNotNullParameter(response, "response");
            DuxAccountActionButton duxAccountActionButton = this.c.Q;
            AccountPhoneSmsView accountPhoneSmsView = null;
            if (duxAccountActionButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAabLogin");
                duxAccountActionButton = null;
            }
            duxAccountActionButton.setState(AccountActionState.NORMAL);
            AccountHeaderView accountHeaderView = this.c.A;
            if (accountHeaderView != null) {
                accountHeaderView.setEnabled(true);
            }
            if (((HashSet) C0VIQ.LIZ).contains(Integer.valueOf(response.error))) {
                Intent intent = new Intent();
                intent.putExtra("error_code", response.error);
                if (this.c.getActivity() != null) {
                    C0VHW.LIZ().LIZIZ(new C799310VHa(response.LIZ, 0, this.c.YV(), this.c.T));
                    C0VG3 c0vg3 = this.c;
                    AccountPhoneSmsView accountPhoneSmsView2 = c0vg3.P;
                    if (accountPhoneSmsView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mApsvCode");
                    } else {
                        accountPhoneSmsView = accountPhoneSmsView2;
                    }
                    IBinder windowToken = accountPhoneSmsView.getWindowToken();
                    Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
                    c0vg3.IV(windowToken);
                    FragmentActivity activity = this.c.getActivity();
                    Intrinsics.checkNotNull(activity);
                    activity.setResult(0, intent);
                    FragmentActivity activity2 = this.c.getActivity();
                    Intrinsics.checkNotNull(activity2);
                    activity2.finish();
                    return;
                }
                return;
            }
            if (this.c.getContext() == null || TextUtils.isEmpty(response.errorMsg)) {
                return;
            }
            this.c.aW(response.error, response.errorMsg);
        }
    };

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "VerifyMobileFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03ad;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/authorize/VerifyMobileFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VerifyMobileFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        ZV();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.VERIFY_MOBILE.getValue());
    }

    public final int YV() {
        if (getActivity() instanceof VerifyActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.authorize.VerifyActivity");
            Integer num = ((VerifyActivity) activity).h;
            Intrinsics.checkNotNull(num);
            return num.intValue();
        }
        return -1;
    }

    public final void ZV() {
        AccountPhoneSmsView accountPhoneSmsView = this.P;
        if (accountPhoneSmsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mApsvCode");
            accountPhoneSmsView = null;
        }
        IBinder windowToken = accountPhoneSmsView.getWindowToken();
        Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
        IV(windowToken);
        if (getActivity() != null) {
            C0VHW.LIZ().LIZIZ(new C799310VHa("", 0, YV(), this.T));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(0);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DmtTextView dmtTextView = this.f2330O;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorToast");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(0);
        DmtTextView dmtTextView3 = this.f2330O;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mErrorToast");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setText(message);
    }

    public final void aW(int i, String str) {
        if (C0VLN.LIZ.contains(Integer.valueOf(i))) {
            C0VLN.LIZ(getContext(), str);
            AccountPhoneSmsView accountPhoneSmsView = this.P;
            if (accountPhoneSmsView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mApsvCode");
                accountPhoneSmsView = null;
            }
            LambdaSubscriber lambdaSubscriber = accountPhoneSmsView.getCountDownView().d;
            if (lambdaSubscriber != null) {
                lambdaSubscriber.dispose();
                return;
            }
            return;
        }
        if (str == null) {
            str = "";
        }
        showErrorToast(str);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._17y_res_0x7f0ab715);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.N = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a3n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.P = (AccountPhoneSmsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ckh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.Q = (DuxAccountActionButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hv7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f2330O = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        AccountPhoneSmsView accountPhoneSmsView = this.P;
        String str = null;
        if (accountPhoneSmsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mApsvCode");
            accountPhoneSmsView = null;
        }
        accountPhoneSmsView.setOnSmsCodeWatcher(new C0VGF() { // from class: X.0VG6
            @Override // X.C0VGF
            public final void LIZ(String str2) {
                C0VG3 c0vg3 = this.LIZ;
                DmtTextView dmtTextView = c0vg3.f2330O;
                DuxAccountActionButton duxAccountActionButton = null;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mErrorToast");
                    dmtTextView = null;
                }
                dmtTextView.setVisibility(8);
                DmtTextView dmtTextView2 = c0vg3.f2330O;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mErrorToast");
                    dmtTextView2 = null;
                }
                dmtTextView2.setText("");
                if (str2.length() == 4) {
                    DuxAccountActionButton duxAccountActionButton2 = this.LIZ.Q;
                    if (duxAccountActionButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAabLogin");
                    } else {
                        duxAccountActionButton = duxAccountActionButton2;
                    }
                    duxAccountActionButton.setEnabled(true);
                    return;
                }
                DuxAccountActionButton duxAccountActionButton3 = this.LIZ.Q;
                if (duxAccountActionButton3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAabLogin");
                    duxAccountActionButton3 = null;
                }
                if (!duxAccountActionButton3.isEnabled()) {
                    return;
                }
                DuxAccountActionButton duxAccountActionButton4 = this.LIZ.Q;
                if (duxAccountActionButton4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAabLogin");
                } else {
                    duxAccountActionButton = duxAccountActionButton4;
                }
                duxAccountActionButton.setEnabled(false);
            }
        });
        AccountPhoneSmsView accountPhoneSmsView2 = this.P;
        if (accountPhoneSmsView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mApsvCode");
            accountPhoneSmsView2 = null;
        }
        accountPhoneSmsView2.setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.authorize.VerifyMobileFragment$setLisntener$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, VerifyMobileFragment$setLisntener$2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(VerifyMobileFragment$setLisntener$2 verifyMobileFragment$setLisntener$2, View view2) {
                verifyMobileFragment$setLisntener$2.getClass();
                C0VG3 c0vg3 = verifyMobileFragment$setLisntener$2.a;
                String str2 = c0vg3.M;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPhone");
                    str2 = null;
                }
                Scene scene = Scene.LOGIN;
                Step step = Step.IDENTITY_VERIFICATION;
                String str3 = verifyMobileFragment$setLisntener$2.a.L;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mShareTicket");
                    str3 = null;
                }
                String str4 = verifyMobileFragment$setLisntener$2.a.L;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mShareTicket");
                    str4 = null;
                }
                AccountPhoneSmsView accountPhoneSmsView3 = verifyMobileFragment$setLisntener$2.a.P;
                if (accountPhoneSmsView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApsvCode");
                    accountPhoneSmsView3 = null;
                }
                String simpleName = null;
                NetworkHelper.LJJIIJZLJL(c0vg3, str2, scene, step, str3, str4, 1, accountPhoneSmsView3.L1(), null, null, null, false, null, null, null, null, 65280).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(verifyMobileFragment$setLisntener$2.a, 82), 39)).LJIIL();
                AccountMobHelper.LJIJ(verifyMobileFragment$setLisntener$2.a, "22", "user_click", "text", null);
                MobClickHelper.onEvent(verifyMobileFragment$setLisntener$2.a.getActivity(), "resend_click", "verification_code", C800460VLl.LIZLLL(), 0L);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(verifyMobileFragment$setLisntener$2.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.aut7.VerifyMobileFragment$setLisntener$2", "com_ss_android_ugc_aweme_account_business_authorize_VerifyMobileFragment$setLisntener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 105));
        }
        DuxAccountActionButton duxAccountActionButton = this.Q;
        if (duxAccountActionButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAabLogin");
            duxAccountActionButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton, new ACListenerS56S0100000_19(this, 4));
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("type");
        } else {
            i = 0;
        }
        this.S = i;
        Bundle arguments2 = getArguments();
        String str2 = "";
        if (arguments2 == null || (string = arguments2.getString("mobile")) == null) {
            string = "";
        }
        this.M = string;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string2 = arguments3.getString("ticket")) == null) {
            string2 = "";
        }
        this.L = string2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string3 = arguments4.getString("uid")) != null) {
            str2 = string3;
        }
        this.T = str2;
        DmtTextView dmtTextView = this.N;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvDsp");
            dmtTextView = null;
        }
        DmtTextView dmtTextView2 = this.N;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvDsp");
            dmtTextView2 = null;
        }
        String string4 = dmtTextView2.getText().toString();
        Object[] objArr = new Object[1];
        String str3 = this.M;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhone");
        } else {
            str = str3;
        }
        objArr[0] = str;
        String str4 = String.format(string4, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        dmtTextView.setText(str4);
        C0V0J c0v0jCreateBDAccountApi = BDAccountDelegate.createBDAccountApi(getContext());
        Intrinsics.checkNotNullExpressionValue(c0v0jCreateBDAccountApi, "createBDAccountApi(...)");
        this.R = c0v0jCreateBDAccountApi;
    }
}
