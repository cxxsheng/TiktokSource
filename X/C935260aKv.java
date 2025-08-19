package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935260aKv {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static boolean LIZLLL;
    public static int LJ;
    public static boolean LJFF;
    public static long LJI;
    public static boolean LJII;
    public static long LJIIIIZZ;
    public static int LJIIIZ;
    public static long LJIIJ;
    public static long LJIIJJI;
    public static long LJIIL;
    public static boolean LJIILIIL;

    public static void LIZ(String stopType) {
        String str;
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        long jCurrentTimeMillis = System.currentTimeMillis() - LJI;
        HashMap map = new HashMap();
        map.put("enter_from_merge", LIZ);
        map.put("enter_method", LIZIZ);
        map.put("room_id", LIZJ);
        map.put("stop_type", stopType);
        map.put("battery_level", String.valueOf(LJ));
        if (LIZLLL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_charging", str);
        map.put("low_duration", String.valueOf(jCurrentTimeMillis));
        C04QF c04qfLJI = C936980aNh.LJI();
        if (c04qfLJI != null) {
            c04qfLJI.sendLog("livesdk_live_lowbattery_stop", map, new Object[0]);
        }
        LJFF = false;
    }

    public static void LIZIZ(String stopType) {
        Intrinsics.checkNotNullParameter(stopType, "stopType");
        long jCurrentTimeMillis = System.currentTimeMillis() - LJIIIIZZ;
        HashMap map = new HashMap();
        map.put("enter_from_merge", LIZ);
        map.put("enter_method", LIZIZ);
        map.put("room_id", LIZJ);
        map.put("stop_type", stopType);
        map.put("low_duration", String.valueOf(jCurrentTimeMillis));
        C04QF c04qfLJI = C936980aNh.LJI();
        if (c04qfLJI != null) {
            c04qfLJI.sendLog("livesdk_live_overheating_stop", map, new Object[0]);
        }
        LJII = false;
    }
}
