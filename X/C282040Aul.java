package X;

import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282040Aul {
    @JvmStatic
    public static final void LIZ(String str, Room room, Function1<? super C282060Aun, Unit> function1) {
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(str, "<this>");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C282060Aun c282060Aun = new C282060Aun();
        if (function1 == null) {
            function1 = AFLambdaS358S0000000_6.get$arr$(189);
        }
        function1.invoke(c282060Aun);
        Map<String, Object> map = c282060Aun.LIZ;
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
        C282050Aum c282050Aum = new C282050Aum(linkedHashMap);
        c282050Aum.LIZIZ = room;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(c282050Aum.LIZ);
        Room room2 = c282050Aum.LIZIZ;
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
        }
        iLiveLoggerLIZLLL.sendLog(str, linkedHashMap2, new C274780Aj3(), Room.class);
    }
}
