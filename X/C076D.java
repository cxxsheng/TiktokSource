package X;

import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.076D, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C076D {
    public static long LIZ;
    public static long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;

    public static Map LIZJ() {
        Map<String, String> mapLIZLLL = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService().LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = mapLIZLLL.get("is_game_connection");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("is_game_connection", str);
        String str3 = mapLIZLLL.get("link_game_id");
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("link_game_id", str3);
        String str4 = mapLIZLLL.get("link_game_name");
        if (str4 != null) {
            str2 = str4;
        }
        linkedHashMap.put("link_game_name", str2);
        return linkedHashMap;
    }

    @JvmStatic
    public static final void LIZ(DataCenter dataCenter, Room room) {
        String string;
        System.currentTimeMillis();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C076E c076e = new C076E(room, dataCenter);
        AFLambdaS355S0000000_3.get$arr$(91).invoke(c076e);
        Map<String, Object> map = c076e.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || (string = value.toString()) == null) {
                string = "";
            }
            linkedHashMap.put(key, string);
        }
        C076C c076c = new C076C(linkedHashMap, c076e.LIZ, c076e.LIZIZ);
        LIZIZ += System.currentTimeMillis() - LIZ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(c076c.LIZ);
        Room room2 = c076c.LIZIZ;
        if (room2 != null) {
            linkedHashMap2.put("room_id", String.valueOf(room2.getRoomId()));
            String ownerUserIdString = room2.getOwnerUserIdString();
            ownerUserIdString.toString();
            linkedHashMap2.put("anchor_id", ownerUserIdString);
            linkedHashMap2.put("duration", String.valueOf(System.currentTimeMillis() - LIZ));
            linkedHashMap2.put("current_time", String.valueOf(System.currentTimeMillis()));
            linkedHashMap2.put("live_room_type", C0C7G.LIZJ(room2));
            linkedHashMap2.put("landscape_duration", String.valueOf(LIZIZ));
        }
        iLiveLoggerLIZLLL.sendLog("live_landscape_duration", linkedHashMap2, new C274780Aj3(), Room.class);
        LIZ = 0L;
    }

    @JvmStatic
    public static final void LIZIZ(String str, DataCenter dataCenter, Room room, Function1<? super C076E, Unit> function1) {
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(str, "<this>");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C076E c076e = new C076E(room, dataCenter);
        if (function1 == null) {
            function1 = AFLambdaS355S0000000_3.get$arr$(90);
        }
        function1.invoke(c076e);
        Map<String, Object> map = c076e.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (true) {
            str2 = "";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && (string = value.toString()) != null) {
                str2 = string;
            }
            linkedHashMap.put(key, str2);
        }
        C076B c076b = new C076B(linkedHashMap, c076e.LIZ, c076e.LIZIZ);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(c076b.LIZ);
        Room room2 = c076b.LIZIZ;
        if (room2 != null) {
            String strValueOf = String.valueOf(room2.getRoomId());
            if (strValueOf == null) {
                strValueOf = "";
            }
            linkedHashMap2.put("room_id", strValueOf);
            String ownerUserIdString = room2.getOwnerUserIdString();
            if (ownerUserIdString != null) {
                str2 = ownerUserIdString;
            }
            linkedHashMap2.put("anchor_id", str2);
            linkedHashMap2.put("live_room_type", C0C7G.LIZJ(room2));
        }
        iLiveLoggerLIZLLL.sendLog(str, linkedHashMap2, new C274780Aj3(), Room.class);
    }
}
