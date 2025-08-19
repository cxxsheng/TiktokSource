package X;

import com.bytedance.timonbase.ITMLifecycleService;
import com.bytedance.timonbase.TMEnv;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* renamed from: X.0Wg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833450Wg0 {
    public static boolean LIZ(ITMLifecycleService iTMLifecycleService) {
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        if (!TMEnv.LIZLLL && (jsonObjectLIZ = C1243460iM1.LIZ(iTMLifecycleService.LIZ())) != null && (jsonElement = jsonObjectLIZ.get("enable")) != null) {
            return jsonElement.getAsBoolean();
        }
        return true;
    }
}
