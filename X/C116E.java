package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.116E, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116E extends BaseCommonJavaMethod {
    public boolean a;
    public boolean b;
    public JSONObject c;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
        String str;
        final int i;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            if (iReturn != null) {
                iReturn.onFailed(0, "no params found");
                return;
            }
            return;
        }
        final IMUser iMUser = new IMUser();
        iMUser.setUid(jSONObject.optString("uid"));
        iMUser.setNickName(jSONObject.optString("nick_name"));
        iMUser.setSignature(jSONObject.optString(MiPushMessage.KEY_ALIAS));
        iMUser.setSecUid(jSONObject.optString("sec_uid"));
        iMUser.setEnterprise(jSONObject.optBoolean("is_enterprise", false));
        iMUser.setFake(true);
        boolean zOptBoolean = jSONObject.optBoolean("is_author_service");
        if (zOptBoolean) {
            str = "message";
        } else {
            str = "poi_page";
        }
        if (zOptBoolean) {
            i = 12;
        } else {
            i = 0;
        }
        final String strOptString = jSONObject.optString("commerce_scene");
        final String str2 = "";
        if (strOptString == null) {
            strOptString = "";
        }
        final String strOptString2 = jSONObject.optString("object_id");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
        final String strOptString3 = jSONObject.optString("creative_id");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        String strOptString4 = jSONObject.optString("log_extra");
        if (strOptString4 != null) {
            str2 = strOptString4;
        }
        this.a = jSONObject.optBoolean("load_by_half_screen", false);
        this.b = jSONObject.optBoolean("show_live_float", false);
        try {
            jSONObject2 = new JSONObject(jSONObject.optString("extra_data"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.lau11", "h", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject2 = null;
        }
        this.c = jSONObject2;
        if (!AccountProxyService.userService().isLogin()) {
            Context actContext = getActContext();
            if (actContext != null && (actContext instanceof Activity)) {
                AccountProxyService.showLogin(actContext, str, "click_chat_button", null, new AccountProxyService.OnLoginCallback() { // from class: X.116F
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        C116E c116e = this.a;
                        if (c116e.LJIIIIZZ(c116e.getActContext(), iMUser, i, strOptString, strOptString2, jSONObjectOptJSONObject, strOptString3, str2)) {
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            if (iReturn2 != null) {
                                iReturn2.onSuccess(1);
                                return;
                            }
                            return;
                        }
                        BaseCommonJavaMethod.IReturn iReturn3 = iReturn;
                        if (iReturn3 == null) {
                            return;
                        }
                        iReturn3.onFailed(0, "open chat fail");
                    }
                });
                return;
            }
            return;
        }
        if (LJIIIIZZ(getActContext(), iMUser, i, strOptString, strOptString2, jSONObjectOptJSONObject, strOptString3, str2)) {
            if (iReturn != null) {
                iReturn.onSuccess(1);
            }
        } else {
            if (iReturn == null) {
                return;
            }
            iReturn.onFailed(0, "open chat fail");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a5  */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(android.content.Context r92, com.ss.android.ugc.aweme.im.service.model.IMUser r93, int r94, java.lang.String r95, java.lang.String r96, org.json.JSONObject r97, java.lang.String r98, java.lang.String r99) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C116E.LJIIIIZZ(android.content.Context, com.ss.android.ugc.aweme.im.service.model.IMUser, int, java.lang.String, java.lang.String, org.json.JSONObject, java.lang.String, java.lang.String):boolean");
    }
}
