package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import kotlin.jvm.internal.AFLambdaS495S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HEX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HEX extends BaseStatefulMethod<JSONObject, JSONObject> implements IAuthHalfResponseListener {
    public String a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onCancel(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.a;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(response.errorCode));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", response.errorMsg);
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        eventJsonBuilderNewBuilder.addValuePair("type", "live");
        TerminalMonitor.monitorStatusRate("monitor_jsb_showOpenAuth", 1, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        finishWithResult(jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onError(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.a;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(response.errorCode));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", response.errorMsg);
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        eventJsonBuilderNewBuilder.addValuePair("type", "live");
        TerminalMonitor.monitorStatusRate("monitor_jsb_showOpenAuth", 1, eventJsonBuilderNewBuilder.build());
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
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.a;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        TerminalMonitor.monitorStatusRate("monitor_jsb_showOpenAuth", 0, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ticket", response.authCode);
        jSONObject2.put("grant_permissions", response.grantedPermissions);
        jSONObject.put("code", 1);
        jSONObject.put("response", jSONObject2);
        finishWithResult(jSONObject);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        String host;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        if (TextUtils.isEmpty(context.getUrl())) {
            host = "";
        } else {
            host = Uri.parse(context.getUrl()).getHost();
        }
        if (params.has("client_key")) {
            this.a = JSONObjectProtectorUtils.getString(params, "client_key");
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str2 = this.a;
        if (str2 == null) {
            str2 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str2);
        eventJsonBuilderNewBuilder.addValuePair("web_url", context.getUrl());
        eventJsonBuilderNewBuilder.addValuePair("type", "live");
        if (host != null) {
            str = host;
        }
        eventJsonBuilderNewBuilder.addValuePair("host", str);
        TerminalMonitor.monitorStatusRate("open_jsb_showOpenAuth_invoke", 0, eventJsonBuilderNewBuilder.build());
        Bundle bundle = new Bundle();
        C2334631GKc c2334631GKc = C2334631GKc.LIZ;
        AFLambdaS495S0000000_42 aFLambdaS495S0000000_42 = AFLambdaS495S0000000_42.get$arr$(2);
        c2334631GKc.getClass();
        C2334631GKc.LIZLLL(params, bundle, aFLambdaS495S0000000_42);
        if (context.getContext() != null) {
            Context context2 = context.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, this, (FragmentActivity) context2, AuthJsbType.AUTH_NORMAL);
        }
    }
}
