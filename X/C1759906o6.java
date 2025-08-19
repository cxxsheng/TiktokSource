package X;

import android.content.Context;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1759906o6 extends BaseStatefulMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject params, CallContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHostCommerceServiceLive iHostCommerceServiceLiveLIZJ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZJ();
        if (iHostCommerceServiceLiveLIZJ != null) {
            Context context2 = context.getContext();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("entry_name", "from_webview");
            iHostCommerceServiceLiveLIZJ.showLivePromotionListFragment(context2, jSONObject);
        }
    }
}
