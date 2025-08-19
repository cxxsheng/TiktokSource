package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0I2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464340I2r {
    public static volatile boolean LIZ = false;
    public static SharedPreferences LIZIZ = null;
    public static int LIZJ = 0;
    public static int LIZLLL = 0;
    public static long LJ = 16408;

    public static boolean LIZ(int i) {
        if ((i & LIZJ) != 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Context context) {
        if (LIZ) {
            return;
        }
        LIZ = true;
        if (LIZIZ == null) {
            LIZIZ = KevaSpAopHook.getSharedPreferences(context, "monitor_switch_config", 0);
        }
        SharedPreferences sharedPreferences = LIZIZ;
        if (sharedPreferences != null) {
            int i = sharedPreferences.getInt("monitor_switch_config_first_flag", 0);
            LIZJ = i;
            LIZLLL = i;
            LJ = LIZIZ.getLong("monitor_switch_config_atrace_flag", 0L);
        }
    }

    public static void LIZJ(int i, boolean z) {
        if (z) {
            LIZLLL = i | LIZLLL;
        } else {
            LIZLLL = (~i) & LIZLLL;
        }
    }
}
