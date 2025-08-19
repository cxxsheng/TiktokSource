package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954830aqU extends BaseStatelessMethod<JSONObject, Unit> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Unit invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("user_id");
        String strOptString2 = params.optString("poi_id_str");
        String strOptString3 = params.optString("room_id");
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            iHostBusiness.showPoiInfoDialogForAudience(context.getContext(), strOptString2, strOptString, strOptString3);
        }
        return Unit.INSTANCE;
    }
}
