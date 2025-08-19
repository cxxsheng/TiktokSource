package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940740aTl extends BaseStatefulMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = JSONObjectProtectorUtils.getBoolean(params, "status");
        String string = JSONObjectProtectorUtils.getString(params, "appointment_id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        RxBus.LIZJ().LIZ(new C940730aTk(Long.parseLong(string), z));
    }
}
