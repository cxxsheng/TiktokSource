package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.IBDAccount;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.aweme.user.compat.UserInfoCompat;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V6R, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6R {
    public static int LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static void LJIIIIZZ(BaseAccountFlowFragment fragment) {
        C0V5M c0v5m;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (c0v5m = (C0V5M) ViewModelProviders.of(activity).get(C0V5M.class)) != null && (mediatorLiveData = c0v5m.c) != null && (value = mediatorLiveData.getValue()) != null) {
            value.setNationalNumber(0L);
        }
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putInt("next_page_need_to_jump", Step.RESET_EMPLOYEE_ACCOUNT_PASSWORD.getValue());
        fragment.notifyResult(arguments, 1);
    }

    public static void LJIIIZ(BaseAccountFlowFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String strLIZLLL = C800460VLl.LIZLLL();
        if (strLIZLLL != null) {
            DmtToast.makeNeutralToast(fragment.getContext(), "解绑成功", 3000).show();
            UserInfoCompat.LJ(strLIZLLL, "");
            EventBusWrapper.post(new C803820VYj("", "", true));
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ((C0V5P) ViewModelProviders.of(activity).get(C0V5P.class)).b.postValue(new Bundle());
        }
    }

    public static void LJ(BaseAccountFlowFragment fragment, NetworkException exception) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(exception, "exception");
        int errorCode = exception.getErrorCode();
        String message = exception.getMessage();
        if (message == null) {
            message = "";
        }
        LIZLLL(fragment, errorCode, message, exception.getScene(), exception.getStep(), exception.getExtra(), exception.getBaseApiResponse());
    }

    public static void LJIIJ(BaseAccountFlowFragment fragment, String password) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(password, "password");
        C800460VLl.LJIIL(8, 1, password);
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ((C0V5P) ViewModelProviders.of(activity).get(C0V5P.class)).b.postValue(arguments);
        }
    }

    public static void LJI(BaseAccountFlowFragment fragment, JSONObject jSONObject) {
        String strOptString;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String strLIZLLL = C800460VLl.LIZLLL();
        if (jSONObject == null || (strOptString = jSONObject.optString("user_safe_mobile_2fa")) == null) {
            strOptString = "";
        }
        if (strLIZLLL != null && strOptString.length() > 0) {
            UserInfoCompat.LJ(strLIZLLL, strOptString);
            EventBusWrapper.post(new C803820VYj(strOptString, "", true));
        }
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("is_safe_mobile_modify", true);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ((C0V5P) ViewModelProviders.of(activity).get(C0V5P.class)).b.postValue(arguments);
        }
    }

    public static void LJII(C0V4D fragment, JSONObject result) {
        String strOptString;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(result, "result");
        User userLIZJ = C800460VLl.LIZJ();
        JSONObject jSONObjectOptJSONObject = result.optJSONObject("data");
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("mobile")) == null) {
            strOptString = "";
        }
        if (userLIZJ != null && strOptString.length() > 0) {
            userLIZJ.setPhoneBinded(true);
            userLIZJ.setBindPhone(strOptString);
            String str = UserManager.c;
            C0VMX.LIZ.LJIIJ(userLIZJ, "account_modify_mobile");
            C800460VLl.LJIILIIL(C0V2W.LIZ(result));
        }
        if (jSONObjectOptJSONObject != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C800460VLl.LJIIL(7, 1, new C796510V6g(strOptString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        }
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("is_safe_mobile_modify", false);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            ((C0V5P) ViewModelProviders.of(activity).get(C0V5P.class)).b.postValue(arguments);
        }
    }

    public static void LIZJ(Scene scene, Step step, C810080VjP userInfo) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        C800460VLl.LJIILIIL(userInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle login success step is ");
        sb.append(step);
        AccountLog.LIZJ("login AccountNetworkResult", StringBuilderCache.release(sb));
        IBDAccount iBDAccountLIZ = C0VM8.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        String str = UserManager.c;
        iBDAccountLIZ.LJII(C0VMX.LIZ.LJ());
        C0VP0.LIZ().LJIILL("login", null);
        EnterpriseUserKeva.LJI(userInfo);
        if (userInfo instanceof C810030VjK) {
            MultiAccountsDataManager.LJIIJ((C810030VjK) userInfo);
        }
    }

    public static void LIZIZ(BaseAccountFlowFragment fragment, Scene scene, Step step, C810030VjK userInfo) {
        String str;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        C800460VLl.LJIILIIL(userInfo);
        String str2 = UserManager.c;
        UserManager userManager = C0VMX.LIZ;
        User userLIZIZ = userManager.LIZIZ();
        boolean z = true;
        userLIZIZ.setPhoneBinded(true);
        C810070VjO c810070VjO = (C810070VjO) ((HashMap) userInfo.LIZJ).get("mobile");
        if (c810070VjO == null || (str = c810070VjO.c) == null) {
            str = "";
        }
        userLIZIZ.setBindPhone(str);
        userManager.LJIIJ(userLIZIZ, "account_bind");
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            MediatorLiveData<Bundle> mediatorLiveData = ((C0V5P) ViewModelProviders.of(activity).get(C0V5P.class)).b;
            if (step != Step.ONE_KEY_BIND || !arguments.getBoolean("one_key_bind_half_screen_force", false)) {
                z = false;
            }
            arguments.putBoolean("one_key_bind_half_screen_force", z);
            mediatorLiveData.postValue(arguments);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r12, com.ss.android.ugc.aweme.account.business.common.Scene r13, com.ss.android.ugc.aweme.account.business.common.Step r14, X.C810080VjP r15) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0V6R.LJFF(com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.ss.android.ugc.aweme.account.business.common.Scene, com.ss.android.ugc.aweme.account.business.common.Step, X.0VjP):void");
    }

    public static void LJIIJJI(BaseAccountFlowFragment fragment, Scene scene, Step step, JSONObject jSONObject, C810080VjP c810080VjP) {
        String strOptString;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        if (c810080VjP != null) {
            C800460VLl.LJIILIIL(c810080VjP);
        }
        if (jSONObject == null || ((strOptString = jSONObject.optString("ticket")) == null && (strOptString = jSONObject.optString("verify_ticket")) == null)) {
            strOptString = "";
        }
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("verify_ticket", strOptString);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            C0V30.LIZIZ(activity).postValue(arguments);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(final com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r15, final int r16, final java.lang.String r17, com.ss.android.ugc.aweme.account.business.common.Scene r18, final com.ss.android.ugc.aweme.account.business.common.Step r19, final org.json.JSONObject r20, com.bytedance.sdk.account.api.call.BaseApiResponse r21) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0V6R.LIZLLL(com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, int, java.lang.String, com.ss.android.ugc.aweme.account.business.common.Scene, com.ss.android.ugc.aweme.account.business.common.Step, org.json.JSONObject, com.bytedance.sdk.account.api.call.BaseApiResponse):void");
    }
}
