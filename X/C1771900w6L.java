package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0w6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771900w6L {
    public static final C1771900w6L LIZ = new C1771900w6L();

    public final void onEventV3(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LIZIZ(eventName, new JSONObject());
    }

    public static void LIZ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1795780wir.LIZ().getMonitorService().onEventV3(eventName, (Map<String, String>) map);
    }

    public static void LIZIZ(String eventName, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        C1795780wir.LIZ().getMonitorService().onEventV3(eventName, jsonObject);
    }
}
