package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* renamed from: X.0n6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426240n6p extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
        RxBus rxBusLIZJ = RxBus.LIZJ();
        JSONObjectProtectorUtils.getLong(jSONObject, "gift_id");
        rxBusLIZJ.LIZ(new Object() { // from class: X.0n6q
        });
        return null;
    }
}
