package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288540BCn extends BaseStatefulMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext p1) {
        String strOptString;
        JSONObject p0 = jSONObject;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.LJIIJ(IHostCommerceServiceLive.class);
        JSONObject jSONObjectOptJSONObject = p0.optJSONObject("data");
        String strOptString2 = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("categoriesName");
        } else {
            strOptString = null;
        }
        JSONObject jSONObjectOptJSONObject2 = p0.optJSONObject("data");
        if (jSONObjectOptJSONObject2 != null) {
            strOptString2 = jSONObjectOptJSONObject2.optString("categoriesIds");
        }
        iHostCommerceServiceLive.chooseCategory(strOptString, strOptString2);
    }
}
