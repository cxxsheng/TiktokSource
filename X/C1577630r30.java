package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r30, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577630r30 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, Boolean bool, Map map) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (bool != null && bool.booleanValue()) {
            str = "anchor";
        } else {
            str = "admin";
        }
        linkedHashMap.put("role", str);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        MiddlewareLiveLogger.inst().sendLog(eventName, linkedHashMap, IRoom.class, C274780Aj3.class);
    }
}
