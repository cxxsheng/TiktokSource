package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* renamed from: X.0mra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416790mra extends BaseStatefulMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObjectProtectorUtils.getInt(jSONObject, "status");
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0mrb
        });
    }
}
