package X;

import android.content.Context;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.eventcenter.ability.LiveListAtomicRefreshType;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.1GlG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345751GlG extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("ListRefresh");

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
                this.LIZ.LIZ("room_id is null");
            }
            if ((!(obj instanceof C622090OLk) || (c622090OLk = (C622090OLk) obj) == null || (c2219541BnBLJJLI = c622090OLk.h) == null) && (c2219541BnBLJJLI = ControllerCenter.LJIIIIZZ(strOptString, strOptString2).LJJLI()) == null) {
                if (interfaceC2346711Gmo != null) {
                    interfaceC2346711Gmo.onFail(0, "cannot find ligoContext of current room");
                }
                logE("ligoContext is null");
                return;
            }
            int iOptInt = jSONObject2.optInt("refresh_type", 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh type is ");
            sb.append(iOptInt);
            String strRelease = StringBuilderCache.release(sb);
            C2260851DUi c2260851DUi = this.LIZ;
            c2260851DUi.getClass();
            ECLogService.INSTANCE.tag(c2260851DUi.LIZIZ).i(strRelease);
            if (iOptInt == LiveListAtomicRefreshType.SILENCE.getValue()) {
                c2219541BnBLJJLI.sendEvent(new C2345231GkQ(false, false, 6));
            } else if (iOptInt == LiveListAtomicRefreshType.SILENCE_RESET_TO_ALL_TAB.getValue()) {
                c2219541BnBLJJLI.sendEvent(new C2345231GkQ(false, true, true));
            } else if (iOptInt == LiveListAtomicRefreshType.LOADING_RESET.getValue()) {
                c2219541BnBLJJLI.sendEvent(new C2345231GkQ(true, false, 6));
            } else if (iOptInt == LiveListAtomicRefreshType.SILENCE_RESET_TO_TOP.getValue()) {
                c2219541BnBLJJLI.sendEvent(new C2345231GkQ(false, true, 4));
            } else {
                if (interfaceC2346711Gmo == null) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unsupported refresh type ");
                sb2.append(iOptInt);
                sb2.append('!');
                interfaceC2346711Gmo.onFail(0, StringBuilderCache.release(sb2));
                return;
            }
            if (interfaceC2346711Gmo == null) {
                return;
            }
            interfaceC2346711Gmo.onSuccess();
            return;
        }
        if (interfaceC2346711Gmo != null) {
            interfaceC2346711Gmo.onFail(0, "context or params is null");
        }
        logE("context or params is null");
    }
}
