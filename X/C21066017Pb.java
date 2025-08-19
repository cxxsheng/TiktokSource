package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.recharge.trace.ExchangeTraceEvent;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17Pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21066017Pb {
    public static final C21066117Pc LIZ = (C21066117Pc) C21146617iP.LJJI.getValue(null, C21146617iP.LIZ[22]);

    public static void LIZ(RechargeTraceStep step, Map extra) {
        List<String> listLIZIZ;
        IRoom room;
        String idString;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : extra.entrySet()) {
            C460901k4.LIZ(jSONObject, (String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        String eventType = ExchangeTraceEvent.CLIENT_RECHARGE.getEventType();
        String value = step.getValue();
        C21066117Pc c21066117Pc = LIZ;
        if (c21066117Pc.LIZ() && (listLIZIZ = c21066117Pc.LIZIZ()) != null && listLIZIZ.contains(value)) {
            LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.RECHARGE;
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            String idStr = null;
            if (interfaceC1642330sjM != null) {
                room = interfaceC1642330sjM.k6();
            } else {
                room = null;
            }
            String name = eventModule.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ(eventType, name);
            String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iNextInt = new SecureRandom().nextInt(1000);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(currentUserId);
            sb.append(jCurrentTimeMillis);
            sb.append(iNextInt);
            c929660aBtLIZ.LIZJ = StringBuilderCache.release(sb);
            c929660aBtLIZ.LJ = "webcast_client_recharge";
            c929660aBtLIZ.LJIIIIZZ = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
            c929660aBtLIZ.LJIIIZ = 0;
            c929660aBtLIZ.LJIIJ = "";
            c929660aBtLIZ.LJFF = value;
            if (room != null && (owner = room.getOwner()) != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
            c929660aBtLIZ.LJII = String.valueOf(idString);
            if (room != null) {
                idStr = room.getIdStr();
            }
            c929660aBtLIZ.LJI = idStr;
            c929660aBtLIZ.LIZLLL = "";
            C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), jSONObject);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("disable report trace. due to setting:");
        sb2.append(c21066117Pc);
        ALogger.e("RechargeTraceMonitor", StringBuilderCache.release(sb2));
    }

    public static void LIZJ(Throwable th, Map extra, boolean z) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(extra);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mutableMap.put("success", str);
        if (th != null) {
            string = th.toString();
        } else {
            string = null;
        }
        mutableMap.put("error", string);
        LIZ(RechargeTraceStep.STEP_QUERY_ORDER, mutableMap);
    }

    public static void LIZIZ(boolean z, C1478990oTu c1478990oTu, Throwable th, Map extra) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(extra);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mutableMap.put("success", str);
        String string2 = null;
        if (c1478990oTu != null) {
            string = c1478990oTu.toString();
        } else {
            string = null;
        }
        mutableMap.put("order_info", string);
        if (th != null) {
            string2 = th.toString();
        }
        mutableMap.put("error", string2);
        LIZ(RechargeTraceStep.STEP_DIAMOND_BUY, mutableMap);
    }
}
