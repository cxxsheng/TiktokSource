package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HEY, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HEY extends BaseStatefulMethod<JSONObject, JSONObject> implements IAuthHalfResponseListener {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onCancel(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        finishWithResult(jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onError(SendAuth$Response response, String isAutoAuth) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        finishWithResult(jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onSuccess(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ticket", response.authCode);
        jSONObject2.put("grant_permissions", response.grantedPermissions);
        if (response instanceof C0LJN) {
            jSONObject2.put("grant_templateIds", ((C0LJN) response).LIZIZ);
        }
        jSONObject.put("code", 1);
        jSONObject.put("response", jSONObject2);
        finishWithResult(jSONObject);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (params.has("client_key")) {
            JSONObjectProtectorUtils.getString(params, "client_key");
        }
        Bundle bundle = new Bundle();
        C2334631GKc c2334631GKc = C2334631GKc.LIZ;
        ALambdaS987S0100000_51 aLambdaS987S0100000_51 = new ALambdaS987S0100000_51(this, 41);
        c2334631GKc.getClass();
        if (C2334631GKc.LJI(params, bundle, aLambdaS987S0100000_51) && context.getContext() != null) {
            Context context2 = context.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, this, (FragmentActivity) context2, AuthJsbType.AUTH_TEMPLATE);
        }
    }
}
