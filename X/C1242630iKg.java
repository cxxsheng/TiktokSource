package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.report.TMDataCollector;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242630iKg {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static int LIZJ;

    public static boolean LIZIZ() {
        int i;
        if (!LIZ || (i = LIZJ) == 0) {
            return false;
        }
        if (i != 1 && SystemClock.elapsedRealtime() % LIZJ != 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(JsonObject jsonObject) {
        boolean asBoolean;
        int asInt;
        try {
            JsonElement jsonElement = jsonObject.get("enable");
            if (jsonElement != null) {
                asBoolean = jsonElement.getAsBoolean();
            } else {
                asBoolean = false;
            }
            LIZ = asBoolean;
            if (!asBoolean) {
                return false;
            }
            JsonElement jsonElement2 = jsonObject.get("sample_rate");
            if (jsonElement2 != null) {
                asInt = jsonElement2.getAsInt();
            } else {
                asInt = 1000;
            }
            LIZJ = asInt;
            LIZIZ = true;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.ht.detect.con1.HttpDetectConfigManager", "in", "java/lang/Exception", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("HttpDetectConfigManager", e, "parse json failed", MapsKt__MapsKt.emptyMap(), false);
            return false;
        }
    }
}
