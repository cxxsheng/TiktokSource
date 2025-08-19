package X;

import com.bytedance.android.livesdk.chatroom.event.TopRightBannerAdjustEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0AbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270040AbP extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext p1) {
        boolean z;
        JSONObject p0 = jSONObject;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Integer numValueOf = Integer.valueOf(p0.optInt("width"));
        if (numValueOf.intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            RxBus.LIZJ().LIZ(new TopRightBannerAdjustEvent(numValueOf.intValue()));
        }
        return null;
    }
}
