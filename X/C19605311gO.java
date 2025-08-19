package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11gO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19605311gO {
    public static boolean LIZ(String json) {
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            JsonElement jsonElement = C19776212Iz.LIZLLL.parse(json);
            if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null) {
                return false;
            }
            if (asJsonObject.size() <= 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.uti.JsonUtils", "isvaljstr", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
