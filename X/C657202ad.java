package X;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C657202ad {
    public static final /* synthetic */ int LIZ = 0;

    public static JsonObject LIZIZ(Map info) {
        Intrinsics.checkNotNullParameter(info, "info");
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : ((HashMap) info).entrySet()) {
            jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
        }
        return LIZ(jsonObject, "dual_device_broadcast_status");
    }

    public static JsonObject LIZJ(Map info) {
        Intrinsics.checkNotNullParameter(info, "info");
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : ((HashMap) info).entrySet()) {
            jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
        }
        return LIZ(jsonObject, "dual_device_check_uer_info");
    }

    public static JsonObject LIZ(JsonObject data, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("event", event);
        jsonObject.add("data", data);
        return jsonObject;
    }
}
