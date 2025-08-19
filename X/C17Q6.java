package X;

import Y.AObjectS134S0000000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceKey;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceScene;
import com.bytedance.android.live.recharge.trace.ExchangeTraceEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17Q6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Q6 {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    public static void LIZ() {
        String str;
        IRoom room;
        String idString;
        IBaseUser owner;
        String eventType = ExchangeTraceEvent.DIAMOND_EXCHANGE.getEventType();
        AObjectS134S0000000_43 aObjectS134S0000000_43 = new AObjectS134S0000000_43(208);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        JSONObject jSONObject = new JSONObject();
        String value = ExchangeTraceKey.KEY_IS_AUTO_EXCHANGE.getValue();
        if (!C17Q7.LIZ()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        C946760adT.LIZIZ(jSONObject, value, str);
        String value2 = ExchangeTraceKey.KEY_EXCHANGE_SWITCH_OPT.getValue();
        C17Q8 c17q8 = C17Q8.LIZ;
        c17q8.getClass();
        C946760adT.LIZIZ(jSONObject, value2, C17Q8.LJ.getValue(c17q8, C17Q8.LIZIZ[3]));
        for (Map.Entry entry : ((LinkedHashMap) LIZ).entrySet()) {
            C946760adT.LIZIZ(jSONObject, (String) entry.getKey(), entry.getValue());
        }
        Map<String, String> map = LIZ;
        ExchangeTraceKey exchangeTraceKey = ExchangeTraceKey.KEY_IS_LACK_DIAMOND_DIALOG;
        if (!map.containsKey(exchangeTraceKey.getValue())) {
            C946760adT.LIZIZ(jSONObject, exchangeTraceKey.getValue(), "0");
        }
        aObjectS134S0000000_43.invoke(jSONObject);
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.EXCHANGE;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        String idStr = null;
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ExchangeTraceKey exchangeTraceKey2 = ExchangeTraceKey.KEY_EXCHANGE_SCENE;
        String value3 = exchangeTraceKey2.getValue();
        Comparable comparableOptString = jSONObject.optString(exchangeTraceKey2.getValue());
        if (comparableOptString == null) {
            comparableOptString = ExchangeTraceScene.EXCHANGE_SCENE_UNKNOWN;
        }
        linkedHashMap.put(value3, comparableOptString);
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
        c929660aBtLIZ.LJ = "webcast_client_exchange";
        c929660aBtLIZ.LJIIIIZZ = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        c929660aBtLIZ.LJIIIZ = 0;
        c929660aBtLIZ.LJIIJ = "";
        c929660aBtLIZ.LJFF = null;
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
        c929660aBtLIZ.LJIIJJI = linkedHashMap;
        C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), jSONObject);
        ((LinkedHashMap) map).clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            LIZ.put(entry.getKey(), entry.getValue());
        }
    }

    public static void LIZIZ(ExchangeTraceKey key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ.put(key.getValue(), value);
    }
}
