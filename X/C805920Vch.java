package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805920Vch extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C805920Vch(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    public static void LJIIJ(BaseCommonJavaMethod.IReturn iReturn) throws NumberFormatException {
        JSONObject jSONObject = new JSONObject();
        try {
            LJIIIIZZ(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.log54", "loginSuccessCallback", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
    }

    public final void LJIIIZ(BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", false);
        jSONObject.put("code", 1);
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", "loginCanceled");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", 1);
            jSONObject2.put("args", jSONObject3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.log54", "sendLoginCanceledEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        sendEvent("H5_nativeEvent", jSONObject2, 3);
    }

    public static void LJIIIIZZ(JSONObject res) throws JSONException, NumberFormatException {
        long j;
        String uniqueId;
        String bindPhone;
        Intrinsics.checkNotNullParameter(res, "res");
        User curUser = AccountProxyService.userService().getCurUser();
        boolean z = false;
        if (curUser != null && AccountProxyService.userService().isLogin()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            j = Long.parseLong(curUserId);
            if (!TextUtils.isEmpty(curUser.getUniqueId()) ? (uniqueId = curUser.getUniqueId()) == null : (uniqueId = curUser.getShortId()) == null) {
                uniqueId = "";
            }
            bindPhone = curUser.getBindPhone();
            if (bindPhone == null) {
                bindPhone = "";
            }
            UrlModel avatarMedium = curUser.getAvatarMedium();
            if (avatarMedium != null && avatarMedium.getUrlList() != null) {
                List<String> urlList = avatarMedium.getUrlList();
                Intrinsics.checkNotNull(urlList);
                if (!urlList.isEmpty()) {
                    List<String> urlList2 = avatarMedium.getUrlList();
                    Intrinsics.checkNotNull(urlList2);
                    res.put("avatar_url", urlList2.get(0));
                }
            }
            z = true;
        } else {
            j = -1;
            uniqueId = "";
            bindPhone = "";
        }
        res.put("is_login", z);
        res.put("success", z);
        res.put("user_id", String.valueOf(j));
        res.put("nickname", "");
        res.put("unique_id", uniqueId);
        res.put("bind_phone", bindPhone);
        res.put("code", 1);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) throws NumberFormatException {
        Activity activity;
        Context actContext = getActContext();
        if (!(actContext instanceof Activity) || (activity = (Activity) actContext) == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("enter_from", "h5");
        if (!AccountProxyService.userService().isLogin()) {
            String strOptString2 = jSONObject.optString("platform", "");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            if (!TextUtils.isEmpty(strOptString2)) {
                for (C801390VPa c801390VPa : AccountProxyService.loginService().LJFF()) {
                    if (TextUtils.equals(strOptString2, c801390VPa.LIZIZ)) {
                        Bundle bundle = new Bundle();
                        bundle.putString("setting_page", "feedback_faq_list_page");
                        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                        loginParamBuilder.setActivity(activity);
                        loginParamBuilder.setEnterFrom(strOptString);
                        loginParamBuilder.LIZLLL = bundle;
                        loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0Vck
                            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                            public final void onResult(int i, int i2, Object obj) throws JSONException, NumberFormatException {
                                if (i == 1) {
                                    if (i2 == 1) {
                                        C805920Vch c805920Vch = this.a;
                                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                                        c805920Vch.getClass();
                                        C805920Vch.LJIIJ(iReturn2);
                                        return;
                                    }
                                    this.a.LJIIIZ(iReturn);
                                }
                            }
                        });
                        iLoginServiceLoginService.LJJIJLIJ(loginParamBuilder.build(), c801390VPa);
                        return;
                    }
                }
            }
            ILoginService iLoginServiceLoginService2 = AccountProxyService.loginService();
            IAccountService.LoginParamBuilder loginParamBuilder2 = new IAccountService.LoginParamBuilder();
            loginParamBuilder2.setActivity(activity);
            loginParamBuilder2.setEnterFrom(strOptString);
            loginParamBuilder2.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0Vcl
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                public final void onResult(int i, int i2, Object obj) throws JSONException, NumberFormatException {
                    if (i == 1) {
                        if (i2 == 1) {
                            C805920Vch c805920Vch = this.a;
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            c805920Vch.getClass();
                            C805920Vch.LJIIJ(iReturn2);
                            return;
                        }
                        this.a.LJIIIZ(iReturn);
                    }
                }
            });
            iLoginServiceLoginService2.showLoginAndRegisterView(loginParamBuilder2.build());
            return;
        }
        LJIIJ(iReturn);
    }
}
