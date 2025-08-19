package X;

import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kGS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316890kGS implements IJavaMethod {
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg request, JSONObject res) {
        User curUser;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(res, "res");
        JSONObject jSONObject = request.params;
        if (jSONObject == null || (curUser = AccountProxyService.userService().getCurUser()) == null) {
            return;
        }
        C855730Xaq.LIZJ.LIZLLL(jSONObject.optInt("value"), new C1316870kGQ(C1316930kGW.LJII(curUser)).LIZ);
        AntiAddictionNoticeComponent.a.getClass();
        AntiAddictionNoticeComponent.LIZJ(false);
    }
}
