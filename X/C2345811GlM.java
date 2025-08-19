package X;

import android.content.Context;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import org.json.JSONObject;

/* renamed from: X.1GlM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345811GlM extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("ListShow");

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        this.LIZ.logE(str);
    }

    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        C2219541BnB<?> c2219541BnBLJJLI;
        C622090OLk c622090OLk;
        JSONObject jSONObject2 = jSONObject;
        if (context != null && jSONObject2 != null) {
            String strOptString = jSONObject2.optString("room_id");
            String strOptString2 = jSONObject2.optString("room_unique_key");
            if (strOptString == null || strOptString.length() == 0) {
                this.LIZ.LIZ("room_id is null!");
            }
            if (!(obj instanceof C622090OLk) || (c622090OLk = (C622090OLk) obj) == null || (c2219541BnBLJJLI = c622090OLk.h) == null) {
                c2219541BnBLJJLI = ControllerCenter.LJIIIIZZ(strOptString, strOptString2).LJJLI();
            }
            if (jSONObject2.optBoolean("hiden_goods_list", false)) {
                if (c2219541BnBLJJLI != null) {
                    c2219541BnBLJJLI.sendEvent(new C2345251GkS(false));
                    if (interfaceC2346711Gmo != null) {
                        interfaceC2346711Gmo.onSuccess();
                        return;
                    }
                    return;
                }
                logE("cannot find ligoContext of controller");
                if (interfaceC2346711Gmo == null) {
                    return;
                }
                interfaceC2346711Gmo.onFail(0, "cannot find ligoContext of controller");
                return;
            }
            if (c2219541BnBLJJLI == null) {
                return;
            }
            c2219541BnBLJJLI.sendEvent(new C2345261GkT());
            return;
        }
        if (interfaceC2346711Gmo != null) {
            interfaceC2346711Gmo.onFail(0, "context or params is null");
        }
        logE("context or params is null");
    }
}
