package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12EJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12EJ implements C127P {
    public static void LIZIZ(SendAuth$Response sendAuth$Response) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auth responsegrantedPermissions = ");
        sb.append(sendAuth$Response.grantedPermissions);
        sb.append("authCode = ");
        sb.append(sendAuth$Response.authCode);
        sb.append("type = ");
        sb.append(sendAuth$Response.getType());
        sb.append("errorMsg = ");
        sb.append(sendAuth$Response.errorMsg);
        sb.append("errorCode= ");
        sb.append(sendAuth$Response.errorCode);
        C1EWE.LIZIZ(4, "DyOpenImpl", StringBuilderCache.release(sb));
    }

    @Override // X.C127P
    public final void LIZ(FragmentActivity activity, String clientKey, String str, String str2, JSONObject jSONObject, final Function1<? super C197464127n, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reqAuth clientKet = ");
        sb.append(clientKey);
        sb.append(" ,scope = ");
        sb.append(str);
        sb.append(" ,state=");
        sb.append(str2);
        sb.append(" ,extraInfo=");
        sb.append(jSONObject);
        C1EWE.LIZIZ(4, "DyOpenImpl", StringBuilderCache.release(sb));
        Bundle bundle = new Bundle();
        bundle.putString("_bytedance_params_client_key", clientKey);
        bundle.putString("_bytedance_params_scope", str);
        if (str2 != null && str2.length() != 0) {
            bundle.putString("_bytedance_params_state", str2);
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            Bundle bundle2 = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle2.putString(next, jSONObject.get(next).toString());
            }
            bundle.putBundle("_bytedance_params_extra", bundle2);
        }
        OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, new IAuthHalfResponseListener() { // from class: X.12EK
            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onCancel(SendAuth$Response response, String isAutoAuth) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                this.a.getClass();
                C12EJ.LIZIZ(response);
                callback.invoke(new C197464127n(response.getType(), response.errorCode, 6, null, null, response.errorMsg, false));
            }

            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onError(SendAuth$Response response, String isAutoAuth) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                this.a.getClass();
                C12EJ.LIZIZ(response);
                callback.invoke(new C197464127n(response.getType(), response.errorCode, 6, null, null, response.errorMsg, false));
            }

            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onSuccess(SendAuth$Response response, String isAutoAuth) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                this.a.getClass();
                C12EJ.LIZIZ(response);
                callback.invoke(new C197464127n(response.getType(), 0, 48, response.grantedPermissions, response.authCode, null, true));
            }
        }, activity, AuthJsbType.AUTH_NORMAL);
    }
}
