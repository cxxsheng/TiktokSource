package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.agilelogger.ALog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322381Fof {
    public static C2322391Fog LIZ;

    public static void LIZ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (C302500zc.LIZ() && LIZ != null) {
            if (Intrinsics.areEqual(eventName, "enter_room")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("event_name", eventName);
                linkedHashMap.put("order", ProfileManager.VERSION);
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                ALog.d("LSLIVE", linkedHashMap.toString());
                return;
            }
            C2322391Fog c2322391Fog = LIZ;
            if (c2322391Fog == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("event_name", eventName);
            linkedHashMap2.put("room_id", c2322391Fog.LIZ);
            linkedHashMap2.put("order", String.valueOf(c2322391Fog.LIZIZ.incrementAndGet()));
            if (map != null) {
                linkedHashMap2.putAll(map);
            }
            ALog.d("LSLIVE", linkedHashMap2.toString());
        }
    }
}
