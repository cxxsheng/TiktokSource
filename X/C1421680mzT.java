package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421680mzT extends BaseStatelessMethod<JSONObject, Object> {
    public final InterfaceC1413200mln a;

    public C1421680mzT(InterfaceC1413200mln interfaceC1413200mln) {
        this.a = interfaceC1413200mln;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1413200mln interfaceC1413200mln = this.a;
        if (interfaceC1413200mln instanceof InterfaceC1421710mzW) {
            String strOptString = params.optString("forbid_right_back", "");
            if (Intrinsics.areEqual(strOptString, "0")) {
                ((InterfaceC1421690mzU) this.a).LIZ();
                return null;
            }
            if (!Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                return null;
            }
            ((InterfaceC1421690mzU) this.a).LIZ();
            return null;
        }
        if (!(interfaceC1413200mln instanceof InterfaceC1421700mzV)) {
            return null;
        }
        String strOptString2 = params.optString("forbid_right_back", "");
        if (Intrinsics.areEqual(strOptString2, "0")) {
            ((InterfaceC1421700mzV) this.a).LIZ();
            return null;
        }
        if (!Intrinsics.areEqual(strOptString2, ProfileManager.VERSION)) {
            return null;
        }
        ((InterfaceC1421700mzV) this.a).LIZ();
        return null;
    }
}
