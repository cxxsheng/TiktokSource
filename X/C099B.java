package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099B, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C099B {
    public static final JsonObject LIZ;
    public static C2082607z3 LIZIZ;

    static {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("enable_background_timeout_detect", Boolean.FALSE);
        jsonObject.addProperty("leave_room_time_threshold", (Number) 3600000L);
        JsonArray jsonArray = new JsonArray();
        jsonArray.add("1vN");
        jsonObject.add("enable_scene", jsonArray);
        LIZ = jsonObject;
    }

    public static C2082607z3 LIZ() {
        C2082607z3 c2082607z3;
        if (LIZIZ == null) {
            JsonObject jsonObjectLJ = C1E0O.LIZ().LJ();
            if (jsonObjectLJ == null) {
                jsonObjectLJ = LIZ;
            }
            try {
                Object objFromJson = Json.INSTANCE.getGson().fromJson((JsonElement) jsonObjectLJ, (Class<Object>) C2082607z3.class);
                Intrinsics.checkNotNull(objFromJson);
                c2082607z3 = (C2082607z3) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.for.set1.BackGroundTimeoutSettingHelper", "getTimeOutSharedTimeOutConfig", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getSharedTimeOutConfig error: ");
                sb.append(e.getMessage());
                ALogger.e("TimeoutSettingHelper", StringBuilderCache.release(sb));
                c2082607z3 = new C2082607z3(Boolean.FALSE, 3600000L, CollectionsKt__CollectionsKt.emptyList());
            }
            LIZIZ = c2082607z3;
        }
        return LIZIZ;
    }
}
