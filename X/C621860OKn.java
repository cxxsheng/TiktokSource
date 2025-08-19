package X;

import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import org.json.JSONObject;

/* renamed from: X.0OKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621860OKn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, C0OV6 c0ov6) {
        String strLJJJJJL;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_show", z);
        if (c0ov6.LJIL()) {
            strLJJJJJL = c0ov6.LJJJJJL();
        } else {
            strLJJJJJL = ControllerCenter.LIZLLL(null, null).LJJJJJL();
        }
        jSONObject.put("room_id", strLJJJJJL);
        ECLiveHybridUtil.enqueueEvent("ecom.cart.state", jSONObject);
    }
}
