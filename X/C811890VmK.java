package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811890VmK {
    public static JSONObject LIZ(AuthorizationRequest authorizationRequest) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state", authorizationRequest.state);
            jSONObject.put("redirectUri", authorizationRequest.redirectUri);
            jSONObject.put("authFrom", authorizationRequest.authFrom);
            jSONObject.put("scope", authorizationRequest.scope);
            jSONObject.put("optionalScope0", authorizationRequest.optionalScope0);
            jSONObject.put("optionalScope1", authorizationRequest.optionalScope1);
            jSONObject.put("wapRequestedOrientation", authorizationRequest.wapRequestedOrientation);
            jSONObject.put("callerVersion", authorizationRequest.callerVersion);
            jSONObject.put("callerLocalEntry", authorizationRequest.callerLocalEntry);
            jSONObject.put("callerPackage", authorizationRequest.callerPackage);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.vie1.aut24", "reqtjson", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("log auth req error: ");
            sb.append(e);
            C535900KtF.LIZJ("AUTH_AuthViewModel", StringBuilderCache.release(sb), null);
            return jSONObject;
        }
    }

    public static JSONObject LIZIZ(SendAuth$Response sendAuth$Response) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (sendAuth$Response != null) {
            try {
                jSONObject.put("errorCode", sendAuth$Response.errorCode);
                jSONObject.put("errorMsg", sendAuth$Response.errorMsg);
                jSONObject.put("state", sendAuth$Response.LIZ);
                jSONObject.put("authCode", sendAuth$Response.authCode);
                jSONObject.put("grantedPermissions", sendAuth$Response.grantedPermissions);
                if (sendAuth$Response instanceof C0LJN) {
                    jSONObject.put("grant_templateIds", ((C0LJN) sendAuth$Response).LIZIZ);
                    return jSONObject;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.vie1.aut24", "res11tjson", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("log auth resp error: ");
                sb.append(e);
                C535900KtF.LIZJ("AUTH_AuthViewModel", StringBuilderCache.release(sb), null);
            }
        }
        return jSONObject;
    }
}
