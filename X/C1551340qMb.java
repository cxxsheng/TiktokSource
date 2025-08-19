package X;

import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import org.json.JSONObject;

/* renamed from: X.0qMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551340qMb implements IJavaMethod {
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            curUser.userHadLocalAds = true;
        }
    }
}
