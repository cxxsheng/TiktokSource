package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Foc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322351Foc {
    public static C2322361Fod LIZ;

    public static void LIZ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (C5821028q.LIZ() && LIZ != null) {
            if (Intrinsics.areEqual(eventName, "enter_room")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("event_name", eventName);
                linkedHashMap.put("order", ProfileManager.VERSION);
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                LiveLifeSaaSUtil.LJ().d("LSLIVE", linkedHashMap.toString());
                return;
            }
            C2322361Fod c2322361Fod = LIZ;
            if (c2322361Fod == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("event_name", eventName);
            linkedHashMap2.put("room_id", c2322361Fod.LIZ);
            linkedHashMap2.put("order", String.valueOf(c2322361Fod.LIZIZ.incrementAndGet()));
            if (map != null) {
                linkedHashMap2.putAll(map);
            }
            LiveLifeSaaSUtil.LJ().d("LSLIVE", linkedHashMap2.toString());
        }
    }
}
