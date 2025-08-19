package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VTb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802440VTb {
    public static void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", false);
        jSONObject.put("code", 1);
        jSONObject.put("status", "cancelled");
        if (z) {
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onSuccess(jSONObject);
            }
        } else {
            if (interfaceC537170KvI == null) {
                return;
            }
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    public static void LIZJ(InterfaceC537170KvI interfaceC537170KvI, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            C19512111Fk.LIZIZ.getAccountService().LJIIIIZZ(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.web.br.LoginMethod$Companion", "loginSuccessCallback", "org/json/JSONException", ProfileManager.VERSION);
        }
        jSONObject.put("status", "loggedIn");
        if (z) {
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onSuccess(jSONObject);
            }
        } else {
            if (interfaceC537170KvI == null) {
                return;
            }
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    public static void LIZ(Activity activity, JSONObject jSONObject, boolean z, final boolean z2, final InterfaceC537170KvI interfaceC537170KvI, final Runnable runnable) throws JSONException {
        String strOptString;
        String strOptString2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (jSONObject == null || (strOptString = jSONObject.optString("enter_from", "h5")) == null) {
            strOptString = "";
        }
        String strOptString3 = null;
        if (jSONObject != null) {
            strOptString3 = jSONObject.optString("action", "default");
        }
        Bundle bundle = new Bundle();
        if (AccountProxyService.userService().isLogin()) {
            AccountSwitcher.LIZ.getClass();
            bundle.putAll(AccountSwitcher.LIZ(false));
        }
        if (AccountProxyService.userService().isLogin() && !TextUtils.equals(strOptString3, "switch")) {
            LIZJ(interfaceC537170KvI, z2);
            return;
        }
        if (jSONObject == null || (strOptString2 = jSONObject.optString("platform", "")) == null) {
            strOptString2 = "";
        }
        if (jSONObject != null && jSONObject.has("need_restart")) {
            bundle.putBoolean("need_restart", jSONObject.optBoolean("need_restart"));
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            for (C801390VPa c801390VPa : AccountProxyService.loginService().LJFF()) {
                if (TextUtils.equals(strOptString2, c801390VPa.LIZIZ)) {
                    bundle.putString("setting_page", "feedback_faq_list_page");
                    bundle.putBoolean("is_login", z);
                    ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                    IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                    loginParamBuilder.setActivity(activity);
                    loginParamBuilder.setEnterFrom(strOptString);
                    loginParamBuilder.LIZLLL = bundle;
                    loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VTd
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                        public final void onResult(int i, int i2, Object obj) throws JSONException {
                            if (i == 1) {
                                if (i2 == 1) {
                                    C802440VTb.LIZJ(interfaceC537170KvI, z2);
                                    return;
                                }
                                C802440VTb.LIZIZ(interfaceC537170KvI, z2);
                                Runnable runnable2 = runnable;
                                if (runnable2 == null) {
                                    return;
                                }
                                runnable2.run();
                            }
                        }
                    });
                    iLoginServiceLoginService.LJJIJLIJ(loginParamBuilder.build(), c801390VPa);
                    return;
                }
            }
        }
        AccountProxyService.showLogin(activity, strOptString, "", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0VTc
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() throws JSONException {
                C802440VTb.LIZJ(interfaceC537170KvI, z2);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle2) throws JSONException {
                C802440VTb.LIZIZ(interfaceC537170KvI, z2);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
