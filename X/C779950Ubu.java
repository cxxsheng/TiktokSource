package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ubu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779950Ubu implements IJavaMethod {
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        response.put("value", ProfileManager.VERSION);
    }
}
