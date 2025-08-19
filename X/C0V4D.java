package X;

import X.C0V1J;
import X.C0V3K;
import X.C0V3L;
import X.C0V4D;
import X.C0V5M;
import X.C0XNL;
import X.C794430UzG;
import X.C794480UzL;
import Y.AActionS583S0100000_19;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.MaybeBindLifeCycleTransformerKt;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileStep;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V4D, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V4D extends BaseModifyMobileFragment {
    public AccountPhoneSmsView H0;
    public C0V5M L0;

    /* renamed from: Y, reason: collision with root package name */
    public Map<Integer, View> f2324Y = new LinkedHashMap();
    public boolean Z;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "ModifyMobileInputCodeFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d037e;
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/modifymobile/ModifyMobileInputCodeFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ModifyMobileInputCodeFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void startCountDown(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.f2324Y.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment
    public final View hW() {
        return _$_findCachedViewById(R.id.root_view);
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.MODIFY_MOBILE_VERIFY_CODE.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment
    public final DmtEditText gW() {
        View viewD1;
        AccountPhoneSmsView accountPhoneSmsView = this.H0;
        if (accountPhoneSmsView != null) {
            viewD1 = accountPhoneSmsView.D1(R.id.ym9);
        } else {
            viewD1 = null;
        }
        return (DmtEditText) viewD1;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(this.H0);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        RightAreaType rightAreaType;
        LeftAreaType leftAreaType = LeftAreaType.BACK;
        if (dW()) {
            AccountHeaderView accountHeaderView = this.A;
            if (accountHeaderView != null) {
                accountHeaderView.setInterceptRightClick(new ALambdaS850S0100000_19(this, 159));
            }
            rightAreaType = RightAreaType.SKIP;
        } else if (eW()) {
            AccountHeaderView accountHeaderView2 = this.A;
            if (accountHeaderView2 != null) {
                accountHeaderView2.setInterceptRightClick(new ALambdaS850S0100000_19(this, BalanceExecutionNormalLow.ID));
            }
            rightAreaType = RightAreaType.SKIP;
        } else {
            rightAreaType = RightAreaType.NONE;
        }
        return new Pair<>(leftAreaType, rightAreaType);
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        if (ZV() == ModifyMobileStep.VERIFY_NEW_NUMBER) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.remove("confirm_risk");
            }
            mW("back");
        }
        if (ZV() == ModifyMobileStep.VERIFY_ORIGINAL_NUMBER) {
            oW("back");
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        String smsCode;
        super.onStart();
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        AccountPhoneSmsView accountPhoneSmsView = this.H0;
        boolean z = false;
        if (accountPhoneSmsView != null && (smsCode = accountPhoneSmsView.getSmsCode()) != null && smsCode.length() == 4) {
            z = true;
        }
        duxAccountActionButton.setEnabled(z);
        AccountPhoneSmsView accountPhoneSmsView2 = this.H0;
        if (accountPhoneSmsView2 != null) {
            accountPhoneSmsView2.setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V4V
                @Override // X.C0VGF
                public final void LIZ(String str) {
                    boolean z2;
                    DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
                    if (str.length() == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    duxAccountActionButton2.setEnabled(z2);
                    this.LIZ._$_findCachedViewById(R.id.hv7).setVisibility(8);
                    if (((DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).isEnabled()) {
                        this.LIZ._$_findCachedViewById(R.id.r_v_res_0x7f0a786e).performClick();
                    }
                }
            });
        }
    }

    public final HashMap<String, String> kW() {
        String str;
        boolean z;
        String string;
        String string2;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("bind_type", "sms_bind");
        if (fW()) {
            str = "second";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        pairArr[1] = TuplesKt.to("mobile_type", str);
        pairArr[2] = TuplesKt.to("send_method", "sms");
        pairArr[3] = TuplesKt.to("uid_type", AccountMobHelper.LIZLLL());
        pairArr[4] = TuplesKt.to("original_trust_type", "low");
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("creds_guide_type")) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("creds_guide_type")) == null) {
                string2 = "";
            }
            mapHashMapOf.put("creds_guide_type", string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("creds_guide_task_id")) {
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (string = arguments4.getString("creds_guide_task_id")) != null) {
                str2 = string;
            }
            mapHashMapOf.put("creds_guide_task_id", str2);
        }
        return mapHashMapOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> lW() {
        String str;
        boolean z;
        String string;
        String string2;
        HashMap<String, String> map = new HashMap<>();
        map.put("bind_channel", this.T.getValue());
        map.put("send_method", "sms");
        if (fW()) {
            str = "second";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("mobile_type", str);
        map.put("button", "next");
        map.put("bind_type", "sms_bind");
        map.put("page_type", "new_sms");
        map.put("page_kind", "separate");
        map.put("uid_type", AccountMobHelper.LIZLLL());
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("creds_guide_type")) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("creds_guide_type")) == null) {
                string2 = "";
            }
            map.put("creds_guide_type", string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("creds_guide_task_id")) {
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (string = arguments4.getString("creds_guide_task_id")) != null) {
                str2 = string;
            }
            map.put("creds_guide_task_id", str2);
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        _$_findCachedViewById(R.id.hv7).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.hv7)).setText(message);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.f2324Y == null) {
            this.f2324Y = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f2324Y.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f2324Y.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void mW(String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, lW());
        C0V5I.LIZIZ(this, c793650Uy0);
        c793650Uy0.LIZLLL("button", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment", "mobBindSubmit", "(Ljava/lang/String;)V", "0");
    }

    public final void oW(String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, kW());
        C0V5I.LIZIZ(this, c793650Uy0);
        c793650Uy0.LIZLLL("button", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("origin_bind_sms_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment", "mobOriginalSmsSubmit", "(Ljava/lang/String;)V", "0");
    }

    public final void nW(NetworkException networkException) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, kW());
        C0V5I.LIZIZ(this, c793650Uy0);
        c793650Uy0.LIZLLL("button", "next");
        if (networkException != null) {
            c793650Uy0.LJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", "fail"), TuplesKt.to("error_code", String.valueOf(networkException.getErrorCode())), TuplesKt.to("fail_info", networkException.getErrorMsg())));
        } else {
            c793650Uy0.LIZLLL("status", "success");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("origin_bind_sms_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment", "mobOriginSmsResult", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/account/business/network/NetworkException;)V", "0");
    }

    public final void pW(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
        AccountCountDownView countDownView;
        AccountCountDownView countDownView2;
        int currentCountdownTime = i;
        AccountCountDownView accountCountDownViewLIZ = C0V6G.LIZ(getActivity(), phoneNumber, false);
        if (accountCountDownViewLIZ != null) {
            AccountPhoneSmsView accountPhoneSmsView = this.H0;
            if (accountPhoneSmsView != null) {
                accountPhoneSmsView.setCountdownView(accountCountDownViewLIZ);
            }
            AccountPhoneSmsView accountPhoneSmsView2 = this.H0;
            if (accountPhoneSmsView2 != null && (countDownView2 = accountPhoneSmsView2.getCountDownView()) != null) {
                currentCountdownTime = countDownView2.getCurrentCountdownTime();
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AccountPhoneSmsView accountPhoneSmsView3 = this.H0;
            if (accountPhoneSmsView3 != null) {
                AccountPhoneSmsView.Q1(accountPhoneSmsView3, activity, null, currentCountdownTime, 0, null, 26);
            }
            AccountPhoneSmsView accountPhoneSmsView4 = this.H0;
            if (accountPhoneSmsView4 != null && (countDownView = accountPhoneSmsView4.getCountDownView()) != null) {
                C0V6G.LIZJ(getActivity(), phoneNumber, countDownView);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        boolean z2;
        PhoneNumberUtil.PhoneNumber value;
        MediatorLiveData<String> mediatorLiveData;
        String value2;
        boolean zL1;
        MediatorLiveData<String> mediatorLiveData2;
        String value3;
        int i;
        PhoneNumberUtil.PhoneNumber value4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("label", "phone");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("modify_phone_in", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.H0 = new AccountPhoneSmsView(context);
        ((ViewGroup) _$_findCachedViewById(R.id.ynb)).addView(this.H0);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("has_send_code_already")) {
            z = true;
        } else {
            z = false;
        }
        final Integer numValueOf = null;
        if (z) {
            this.Z = true;
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.remove("has_send_code_already");
            }
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                i = arguments3.getInt("countdown_interval", AccountCountDownView.n);
            } else {
                i = AccountCountDownView.n;
            }
            MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData3 = this.W;
            if (mediatorLiveData3 != null) {
                value4 = mediatorLiveData3.getValue();
            } else {
                value4 = null;
            }
            pW(value4, i);
        }
        int value5 = EV().getValue();
        Step step = Step.SAFE_MOBILE_VERIFY;
        if (value5 == step.getValue()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C0V5M c0v5m = (C0V5M) ViewModelProviders.of(activity).get(C0V5M.class);
                this.L0 = c0v5m;
                if (c0v5m != null && (mediatorLiveData2 = c0v5m.d) != null && (value3 = mediatorLiveData2.getValue()) != null) {
                    ((TextView) _$_findCachedViewById(R.id.kn3)).setText(getString(R.string.__res_0x7f116700, value3));
                }
            }
            ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).LJ(getString(R.string.__res_0x7f1162e5), "", null);
            AccountPhoneSmsView accountPhoneSmsView = this.H0;
            if (accountPhoneSmsView != null) {
                accountPhoneSmsView.setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment$initVerifySafeMobileLayout$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ModifyMobileInputCodeFragment$initVerifySafeMobileLayout$1.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ModifyMobileInputCodeFragment$initVerifySafeMobileLayout$1 modifyMobileInputCodeFragment$initVerifySafeMobileLayout$1, View view2) {
                        String simpleName;
                        MediatorLiveData<String> mediatorLiveData4;
                        String value6;
                        AccountPhoneSmsView accountPhoneSmsView2 = modifyMobileInputCodeFragment$initVerifySafeMobileLayout$1.a.H0;
                        boolean zL12 = false;
                        if (accountPhoneSmsView2 != null && accountPhoneSmsView2.E1()) {
                            C0V5M c0v5m2 = modifyMobileInputCodeFragment$initVerifySafeMobileLayout$1.a.L0;
                            if (c0v5m2 != null && (mediatorLiveData4 = c0v5m2.a) != null && (value6 = mediatorLiveData4.getValue()) != null) {
                                C0V4D c0v4d = modifyMobileInputCodeFragment$initVerifySafeMobileLayout$1.a;
                                Scene scene = Scene.LOGIN;
                                Step step2 = Step.SAFE_MOBILE_VERIFY;
                                AccountPhoneSmsView accountPhoneSmsView3 = c0v4d.H0;
                                if (accountPhoneSmsView3 != null) {
                                    zL12 = accountPhoneSmsView3.L1();
                                }
                                NetworkHelper.LJJIIJZLJL(c0v4d, "", scene, step2, value6, "", 1, zL12, null, null, null, false, null, null, null, value6, 32512).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(c0v4d, 110), 48)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(142), 48), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(143), 48), new Action() { // from class: X.0V3S
                                    @Override // io.reactivex.functions.Action
                                    public final void run() {
                                    }
                                });
                            }
                        } else {
                            C0V4D c0v4d2 = modifyMobileInputCodeFragment$initVerifySafeMobileLayout$1.a;
                            String string = c0v4d2.getString(R.string.__res_0x7f11b7ee);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            c0v4d2.showErrorToast(string);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(modifyMobileInputCodeFragment$initVerifySafeMobileLayout$1.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputCodeFragment$initVerifySafeMobileLayout$1", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputCodeFragment$initVerifySafeMobileLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new ACListenerS56S0100000_19(this, 6));
            C0V5M c0v5m2 = this.L0;
            if (c0v5m2 != null && (mediatorLiveData = c0v5m2.a) != null && (value2 = mediatorLiveData.getValue()) != null) {
                Scene scene = Scene.LOGIN;
                AccountPhoneSmsView accountPhoneSmsView2 = this.H0;
                if (accountPhoneSmsView2 != null) {
                    zL1 = accountPhoneSmsView2.L1();
                } else {
                    zL1 = false;
                }
                NetworkHelper.LJJIIJZLJL(this, "", scene, step, value2, "", 1, zL1, null, null, null, false, null, null, null, value2, 32512).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(144), 48), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(145), 48), new Action() { // from class: X.0V4u
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                });
                int i2 = AccountCountDownView.n;
                AccountPhoneSmsView accountPhoneSmsView3 = this.H0;
                if (accountPhoneSmsView3 != null) {
                    AccountPhoneSmsView.Q1(accountPhoneSmsView3, this, null, i2, 0, null, 26);
                }
            }
            z2 = true;
            this.Z = true;
        } else {
            z2 = true;
            int i3 = C0V4S.LIZ[ZV().ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    DmtToast.makeNegativeToast(getActivity(), "抱歉，出现异常，请重试！");
                    FragmentActivity activity2 = getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                } else {
                    Bundle arguments4 = getArguments();
                    if (arguments4 != null) {
                        arguments4.remove("unusable_mobile_ticket");
                    }
                    ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).LJ(getString(R.string.__res_0x7f1162e5), "", null);
                    AccountPhoneSmsView accountPhoneSmsView4 = this.H0;
                    if (accountPhoneSmsView4 != null) {
                        accountPhoneSmsView4.setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment$initOriginalLayout$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ViewEventTracker.onViewClick(view2);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view2);
                                } else {
                                    OperateMonitor.onClick(view2, ModifyMobileInputCodeFragment$initOriginalLayout$1.class.getName());
                                    LIZ(this, view2);
                                }
                            }

                            public static void LIZ(ModifyMobileInputCodeFragment$initOriginalLayout$1 modifyMobileInputCodeFragment$initOriginalLayout$1, View view2) {
                                String simpleName;
                                PhoneNumberUtil.PhoneNumber value6;
                                Step step2;
                                AccountPhoneSmsView accountPhoneSmsView5 = modifyMobileInputCodeFragment$initOriginalLayout$1.a.H0;
                                if (accountPhoneSmsView5 != null && accountPhoneSmsView5.E1()) {
                                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData4 = modifyMobileInputCodeFragment$initOriginalLayout$1.a.W;
                                    if (mediatorLiveData4 != null && (value6 = mediatorLiveData4.getValue()) != null) {
                                        C0V4D c0v4d = modifyMobileInputCodeFragment$initOriginalLayout$1.a;
                                        if (c0v4d.fW()) {
                                            step2 = Step.VERIFY_OLD_SAFE_MOBILE_WHEN_CHANGE;
                                        } else {
                                            step2 = Step.CHANGE_MOBILE_VERIFY;
                                        }
                                        NetworkHelper.LJJIIJZLJL(c0v4d, BaseModifyMobileFragment.YV(value6), Scene.MODIFY_PHONE, step2, "", "", 0, false, null, null, null, false, null, null, null, null, 65472).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(c0v4d, value6, 21), 48)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(140), 48), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(141), 48), new Action() { // from class: X.0V3O
                                            @Override // io.reactivex.functions.Action
                                            public final void run() {
                                            }
                                        });
                                        c0v4d.oW("resend");
                                    }
                                } else {
                                    C0V4D c0v4d2 = modifyMobileInputCodeFragment$initOriginalLayout$1.a;
                                    String string = c0v4d2.getString(R.string.__res_0x7f11b7ee);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    c0v4d2.showErrorToast(string);
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(modifyMobileInputCodeFragment$initOriginalLayout$1.toString());
                                        sb.append(',');
                                        if (view2 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view2.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputCodeFragment$initOriginalLayout$1", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputCodeFragment$initOriginalLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment$initOriginalLayout$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ModifyMobileInputCodeFragment$initOriginalLayout$2.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ModifyMobileInputCodeFragment$initOriginalLayout$2 modifyMobileInputCodeFragment$initOriginalLayout$2, View view2) {
                            int i4;
                            String smsCode;
                            String simpleName;
                            ((DuxAccountActionButton) modifyMobileInputCodeFragment$initOriginalLayout$2.a._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.LOADING);
                            if (modifyMobileInputCodeFragment$initOriginalLayout$2.a.fW()) {
                                i4 = 40;
                            } else {
                                i4 = 28;
                            }
                            C0V4D c0v4d = modifyMobileInputCodeFragment$initOriginalLayout$2.a;
                            AccountPhoneSmsView accountPhoneSmsView5 = c0v4d.H0;
                            if (accountPhoneSmsView5 == null || (smsCode = accountPhoneSmsView5.getSmsCode()) == null) {
                                smsCode = "";
                            }
                            C0V3K c0v3k = new C0V3K(smsCode, i4, modifyMobileInputCodeFragment$initOriginalLayout$2.a.getEnterFrom(), modifyMobileInputCodeFragment$initOriginalLayout$2.a.fW());
                            Maybe maybeSubscribeOn = Maybe.create(new C794480UzL(c0v4d, c0v3k.LIZ, c0v3k.LIZIZ, c0v3k.LIZJ, c0v3k.LIZLLL, c0v3k.LJ, c0v3k.LJFF, c0v3k.LJII)).subscribeOn(AndroidSchedulers.mainThread());
                            Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
                            MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, c0v4d).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(modifyMobileInputCodeFragment$initOriginalLayout$2.a, 108), 48)).LJIIJ(new C0V3L(new ALambdaS903S0100000_19(modifyMobileInputCodeFragment$initOriginalLayout$2.a, 109))).doFinally(new AActionS583S0100000_19(modifyMobileInputCodeFragment$initOriginalLayout$2.a, 3)).LJIIL();
                            modifyMobileInputCodeFragment$initOriginalLayout$2.a.oW("next");
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(modifyMobileInputCodeFragment$initOriginalLayout$2.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputCodeFragment$initOriginalLayout$2", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputCodeFragment$initOriginalLayout$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    if (fW() && !C3186015h.LIZ) {
                        _$_findCachedViewById(R.id.wrn).setVisibility(8);
                    } else {
                        _$_findCachedViewById(R.id.wrn).setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wrn), new ACListenerS50S0100000_13(this, 8));
                    }
                    if (eW()) {
                        AccountPhoneSmsView accountPhoneSmsView5 = this.H0;
                        if (accountPhoneSmsView5 != null) {
                            accountPhoneSmsView5.setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment$specialSceneUiForCurrent$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ViewEventTracker.onViewClick(view2);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view2);
                                    } else {
                                        OperateMonitor.onClick(view2, ModifyMobileInputCodeFragment$specialSceneUiForCurrent$1.class.getName());
                                        LIZ(this, view2);
                                    }
                                }

                                public static void LIZ(ModifyMobileInputCodeFragment$specialSceneUiForCurrent$1 modifyMobileInputCodeFragment$specialSceneUiForCurrent$1, View view2) {
                                    String simpleName;
                                    PhoneNumberUtil.PhoneNumber value6;
                                    AccountPhoneSmsView accountPhoneSmsView6 = modifyMobileInputCodeFragment$specialSceneUiForCurrent$1.a.H0;
                                    if (accountPhoneSmsView6 != null && accountPhoneSmsView6.E1()) {
                                        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData4 = modifyMobileInputCodeFragment$specialSceneUiForCurrent$1.a.W;
                                        if (mediatorLiveData4 != null && (value6 = mediatorLiveData4.getValue()) != null) {
                                            C0V4D c0v4d = modifyMobileInputCodeFragment$specialSceneUiForCurrent$1.a;
                                            c0v4d.getClass();
                                            NetworkHelper.LJJIIJZLJL(c0v4d, BaseModifyMobileFragment.YV(value6), Scene.MODIFY_PHONE, Step.CHANGE_MOBILE_VERIFY, "", "", 0, false, null, null, null, false, null, null, c0v4d.aW(), null, 49088).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(c0v4d, value6, 23), 48)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(146), 48), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 48), new Action() { // from class: X.0V3R
                                                @Override // io.reactivex.functions.Action
                                                public final void run() {
                                                }
                                            });
                                            c0v4d.oW("resend");
                                        }
                                    } else {
                                        C0V4D c0v4d2 = modifyMobileInputCodeFragment$specialSceneUiForCurrent$1.a;
                                        String string = c0v4d2.getString(R.string.__res_0x7f11b7ee);
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        c0v4d2.showErrorToast(string);
                                    }
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(modifyMobileInputCodeFragment$specialSceneUiForCurrent$1.toString());
                                            sb.append(',');
                                            if (view2 == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view2.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputCodeFragment$specialSceneUiForCurrent$1", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputCodeFragment$specialSceneUiForCurrent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment$specialSceneUiForCurrent$2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ViewEventTracker.onViewClick(view2);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view2);
                                } else {
                                    OperateMonitor.onClick(view2, ModifyMobileInputCodeFragment$specialSceneUiForCurrent$2.class.getName());
                                    LIZ(this, view2);
                                }
                            }

                            public static void LIZ(ModifyMobileInputCodeFragment$specialSceneUiForCurrent$2 modifyMobileInputCodeFragment$specialSceneUiForCurrent$2, View view2) {
                                PhoneNumberUtil.PhoneNumber value6;
                                String smsCode;
                                ((DuxAccountActionButton) modifyMobileInputCodeFragment$specialSceneUiForCurrent$2.a._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.LOADING);
                                C0V4D c0v4d = modifyMobileInputCodeFragment$specialSceneUiForCurrent$2.a;
                                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData4 = c0v4d.W;
                                String simpleName = null;
                                if (mediatorLiveData4 != null) {
                                    value6 = mediatorLiveData4.getValue();
                                } else {
                                    value6 = null;
                                }
                                String mobile = BaseModifyMobileFragment.YV(value6);
                                AccountPhoneSmsView accountPhoneSmsView6 = modifyMobileInputCodeFragment$specialSceneUiForCurrent$2.a.H0;
                                String str = "";
                                if (accountPhoneSmsView6 == null || (smsCode = accountPhoneSmsView6.getSmsCode()) == null) {
                                    smsCode = "";
                                }
                                String strAW = modifyMobileInputCodeFragment$specialSceneUiForCurrent$2.a.aW();
                                if (strAW != null) {
                                    str = strAW;
                                }
                                Intrinsics.checkNotNullParameter(mobile, "mobile");
                                Maybe maybeSubscribeOn = Maybe.create(new MaybeOnSubscribe<C0V1J>(c0v4d, mobile, smsCode, str) { // from class: X.0V0Z
                                    public final BaseAccountFlowFragment LIZ;
                                    public final String LIZIZ;
                                    public final String LIZJ;
                                    public final int LIZLLL;
                                    public final String LJ;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r5v0, types: [X.0V0a] */
                                    @Override // io.reactivex.MaybeOnSubscribe
                                    public final void subscribe(final MaybeEmitter<C0V1J> emitter) {
                                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        String str2 = this.LJ;
                                        if (str2 != null) {
                                            linkedHashMap.put("not_login_ticket", str2);
                                        }
                                        BDAccountDelegate.createBDAccountApi(this.LIZ.getContext()).LJIJJLI(this.LIZIZ, this.LIZJ, this.LIZLLL, linkedHashMap, new AbstractC794900V0b() { // from class: X.0V0a
                                            @Override // X.AbstractC795540V2n
                                            public final void LJFF(BaseApiResponse baseApiResponse) {
                                                if (baseApiResponse != null) {
                                                    emitter.onSuccess(baseApiResponse);
                                                } else {
                                                    emitter.onError(new NetworkException(-1, "no data", Scene.MODIFY_PHONE, Step.MODIFY_MOBILE_VERIFY_CODE, null, baseApiResponse));
                                                }
                                                emitter.onComplete();
                                            }

                                            @Override // X.AbstractC795540V2n
                                            public final void LIZLLL(BaseApiResponse baseApiResponse, int i4) {
                                                String str3;
                                                JSONObject jSONObject;
                                                MaybeEmitter<C0V1J> maybeEmitter = emitter;
                                                if (baseApiResponse != null) {
                                                    str3 = baseApiResponse.errorMsg;
                                                } else {
                                                    str3 = null;
                                                }
                                                Scene scene2 = Scene.MODIFY_PHONE;
                                                Step step2 = Step.MODIFY_MOBILE_VERIFY_CODE;
                                                if (baseApiResponse == null || (jSONObject = baseApiResponse.result) == null) {
                                                    jSONObject = new JSONObject();
                                                }
                                                maybeEmitter.onError(new NetworkException(i4, str3, scene2, step2, jSONObject, baseApiResponse));
                                                emitter.onComplete();
                                            }
                                        });
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(c0v4d, "fragment");
                                        Intrinsics.checkNotNullParameter(mobile, "mobile");
                                        Intrinsics.checkNotNullParameter(smsCode, "code");
                                        this.LIZ = c0v4d;
                                        this.LIZIZ = mobile;
                                        this.LIZJ = smsCode;
                                        this.LIZLLL = 28;
                                        this.LJ = str;
                                    }
                                }).subscribeOn(AndroidSchedulers.mainThread());
                                Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
                                MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, c0v4d).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(modifyMobileInputCodeFragment$specialSceneUiForCurrent$2.a, 112), 48)).LJIIJ(new C0V3L(new ALambdaS903S0100000_19(modifyMobileInputCodeFragment$specialSceneUiForCurrent$2.a, 113))).doFinally(new AActionS583S0100000_19(modifyMobileInputCodeFragment$specialSceneUiForCurrent$2.a, 4)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(148), 48), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(149), 48), new Action() { // from class: X.0V3M
                                    @Override // io.reactivex.functions.Action
                                    public final void run() {
                                    }
                                });
                                modifyMobileInputCodeFragment$specialSceneUiForCurrent$2.a.oW("next");
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(modifyMobileInputCodeFragment$specialSceneUiForCurrent$2.toString());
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputCodeFragment$specialSceneUiForCurrent$2", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputCodeFragment$specialSceneUiForCurrent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                }
            } else {
                ((DuxAccountActionButton) _$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).LJ(getString(R.string.__res_0x7f1130a6), "", null);
                Bundle arguments5 = getArguments();
                if (arguments5 != null) {
                    numValueOf = Integer.valueOf(arguments5.getInt("confirm_risk"));
                }
                AccountPhoneSmsView accountPhoneSmsView6 = this.H0;
                if (accountPhoneSmsView6 != null) {
                    accountPhoneSmsView6.setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment$initNewLayout$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ModifyMobileInputCodeFragment$initNewLayout$1.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ModifyMobileInputCodeFragment$initNewLayout$1 modifyMobileInputCodeFragment$initNewLayout$1, View view2) {
                            String simpleName;
                            PhoneNumberUtil.PhoneNumber value6;
                            Step step2;
                            AccountPhoneSmsView accountPhoneSmsView7 = modifyMobileInputCodeFragment$initNewLayout$1.a.H0;
                            if (accountPhoneSmsView7 != null && accountPhoneSmsView7.E1()) {
                                modifyMobileInputCodeFragment$initNewLayout$1.a.mW("resend");
                                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData4 = modifyMobileInputCodeFragment$initNewLayout$1.a.W;
                                if (mediatorLiveData4 != null && (value6 = mediatorLiveData4.getValue()) != null) {
                                    C0V4D c0v4d = modifyMobileInputCodeFragment$initNewLayout$1.a;
                                    Integer num = numValueOf;
                                    c0v4d.getClass();
                                    if (AccountProxyService.userService().isBusinessAccount()) {
                                        step2 = Step.VERIFY_NEW_OPERATOR_MOBILE_WHEN_CHANGE;
                                    } else if (c0v4d.fW()) {
                                        step2 = Step.VERIFY_NEW_SAFE_MOBILE_WHEN_CHANGE;
                                    } else {
                                        step2 = Step.CHANGE_MOBILE;
                                    }
                                    NetworkHelper.LJJIIJZLJL(c0v4d, BaseModifyMobileFragment.YV(value6), Scene.MODIFY_PHONE, step2, (String) c0v4d.M.getValue(), "", 1, false, (String) c0v4d.N.getValue(), null, c0v4d.getEnterFrom(), true, 1, num, null, null, 49792).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(c0v4d, value6, 20), 48)).LJIIL();
                                }
                            } else {
                                C0V4D c0v4d2 = modifyMobileInputCodeFragment$initNewLayout$1.a;
                                String string = c0v4d2.getString(R.string.__res_0x7f11b7ee);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                c0v4d2.showErrorToast(string);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(modifyMobileInputCodeFragment$initNewLayout$1.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputCodeFragment$initNewLayout$1", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputCodeFragment$initNewLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new ACListenerS56S0100000_19(this, 5));
                if (eW()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r_v_res_0x7f0a786e), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment$specialSceneUiForNew$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ModifyMobileInputCodeFragment$specialSceneUiForNew$1.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ModifyMobileInputCodeFragment$specialSceneUiForNew$1 modifyMobileInputCodeFragment$specialSceneUiForNew$1, View view2) {
                            String simpleName;
                            PhoneNumberUtil.PhoneNumber value6;
                            String smsCode;
                            Integer numCW;
                            MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData4 = modifyMobileInputCodeFragment$specialSceneUiForNew$1.a.W;
                            if (mediatorLiveData4 != null && (value6 = mediatorLiveData4.getValue()) != null) {
                                ((DuxAccountActionButton) modifyMobileInputCodeFragment$specialSceneUiForNew$1.a._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.LOADING);
                                AccountPhoneSmsView accountPhoneSmsView7 = modifyMobileInputCodeFragment$specialSceneUiForNew$1.a.H0;
                                String str = "";
                                if (accountPhoneSmsView7 == null || (smsCode = accountPhoneSmsView7.getSmsCode()) == null) {
                                    smsCode = "";
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                Integer numCW2 = modifyMobileInputCodeFragment$specialSceneUiForNew$1.a.cW();
                                if ((numCW2 != null && numCW2.intValue() == 1) || ((numCW = modifyMobileInputCodeFragment$specialSceneUiForNew$1.a.cW()) != null && numCW.intValue() == 2)) {
                                    String strAW = modifyMobileInputCodeFragment$specialSceneUiForNew$1.a.aW();
                                    if (strAW == null) {
                                        strAW = "";
                                    }
                                    linkedHashMap.put("not_login_ticket", strAW);
                                    linkedHashMap.put("need_sms_code_key", ProfileManager.VERSION);
                                }
                                modifyMobileInputCodeFragment$specialSceneUiForNew$1.a.mW("next");
                                C0V4D c0v4d = modifyMobileInputCodeFragment$specialSceneUiForNew$1.a;
                                c0v4d.getClass();
                                String strYV = BaseModifyMobileFragment.YV(value6);
                                String str2 = (String) modifyMobileInputCodeFragment$specialSceneUiForNew$1.a.V.getValue();
                                if (str2 != null) {
                                    str = str2;
                                }
                                NetworkHelper.LIZIZ(c0v4d, new C794430UzG(strYV, smsCode, str, linkedHashMap), modifyMobileInputCodeFragment$specialSceneUiForNew$1.a.lW()).doFinally(new AActionS583S0100000_19(modifyMobileInputCodeFragment$specialSceneUiForNew$1.a, 5)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(modifyMobileInputCodeFragment$specialSceneUiForNew$1.a, value6, 24), 48)).LJIIJ(new C0V3L(new ALambdaS903S0100000_19(modifyMobileInputCodeFragment$specialSceneUiForNew$1.a, 114))).LJIIL();
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(modifyMobileInputCodeFragment$specialSceneUiForNew$1.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.ModifyMobileInputCodeFragment$specialSceneUiForNew$1", "com_ss_android_ugc_aweme_account_business_modifymobile_ModifyMobileInputCodeFragment$specialSceneUiForNew$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
            MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData4 = this.W;
            if (mediatorLiveData4 != null && (value = mediatorLiveData4.getValue()) != null) {
                ((TextView) _$_findCachedViewById(R.id.kn3)).setText(getString(R.string.__res_0x7f116700, "+" + value.getCountryCode() + ' ' + value.getNationalNumber() + ' '));
            }
        }
        if (!this.Z) {
            this.Z = z2;
            _$_findCachedViewById(R.id.u4).performClick();
        }
    }
}
