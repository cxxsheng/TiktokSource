package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0bJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972820bJV {
    public static C966350b94 LIZ;
    public static boolean LIZIZ;

    public static boolean LIZIZ() {
        C966350b94 c966350b94 = LIZ;
        if (c966350b94 != null) {
            return c966350b94.LIZ();
        }
        return false;
    }

    public static void LIZ(JsonObject jsonObject) {
        if (jsonObject != null) {
            try {
                LIZ = (C966350b94) TMInjection.LIZ().fromJson((JsonElement) jsonObject, C966350b94.class);
                LIZIZ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.n.appmode.con1.AppModeConfigManager", "assignConfig", "java/lang/Exception", ProfileManager.VERSION);
                TMDataCollector.INSTANCE.reportException("AppModeConfigManager_assignConfig", e, String.valueOf(jsonObject), MapsKt__MapsKt.emptyMap(), false);
            }
        }
    }

    public static boolean LIZLLL(String str, String str2) {
        C966350b94 c966350b94 = LIZ;
        if (c966350b94 == null || ((str != null && str.length() != 0 && c966350b94.LJFF().contains(str)) || (str2 != null && str2.length() != 0 && c966350b94.LIZJ().contains(str2)))) {
            return true;
        }
        return false;
    }

    public static Pair LIZJ(String str, String str2) {
        C966350b94 c966350b94 = LIZ;
        if (c966350b94 != null) {
            if (str != null && str.length() != 0 && c966350b94.LJI().contains(str)) {
                return new Pair(Boolean.TRUE, "black_path");
            }
            if (str2 != null && str2.length() != 0 && c966350b94.LIZLLL().contains(str2)) {
                return new Pair(Boolean.TRUE, "black_host");
            }
            return new Pair(Boolean.FALSE, "");
        }
        return new Pair(Boolean.FALSE, "");
    }
}
