package X;

import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0BfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298050BfU extends BaseStatelessMethod<JSONObject, Unit> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Unit invoke(JSONObject jSONObject, CallContext context) {
        boolean z;
        long jLongValue;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        int iOptInt = params.optInt("is_in_room", 0);
        String strOptString = params.optString("room_id");
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness != null) {
            Context context2 = context.getContext();
            if (iOptInt == 1) {
                z = true;
            } else {
                z = false;
            }
            Intrinsics.checkNotNull(strOptString);
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            iMiddlewareHostBusiness.showManagePoiDialog(context2, z, jLongValue, null);
        }
        return Unit.INSTANCE;
    }
}
