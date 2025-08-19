package X;

import android.os.SystemClock;
import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.0H7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440130H7o {
    public static final SettingKey<Boolean> LIZ;
    public static final SettingKey<Boolean> LIZIZ;
    public static final SettingKey<Boolean> LIZJ;
    public static long LIZLLL;
    public static String LJ;
    public static long LJFF;
    public static String LJI;

    static {
        new SettingKey("live_mt_enable_instant_cpu_rate", "mt是否使用采取瞬时获取cpurate的方法，1为是", 1, 1);
        Boolean bool = Boolean.FALSE;
        LIZ = new SettingKey<>("live_mt_enable_use_proc_file_cpu_rate", "mt是否在8.0以下使用proc计算CPU使用率", bool, bool);
        Boolean bool2 = Boolean.TRUE;
        LIZIZ = new SettingKey<>("live_mt_enable_cpu_rate", "mt是否使用CPU利用率（proc/stat 或者 adb top）", bool2, bool2);
        LIZJ = new SettingKey<>("live_mt_enable_cpu_speed_rate", "mt是否使用Jiffies计算CPU使用速率", bool, bool);
        LIZLLL = -1L;
        LJ = "";
        LJFF = -1L;
        LJI = "";
    }

    public static String LIZ() {
        if (LIZJ.getValue().booleanValue() && SystemClock.elapsedRealtime() - LJFF > 5000) {
            if (C0H50.LIZIZ == null) {
                C0H50.LIZIZ = new C440070H7i();
            }
            C0H50.LIZIZ.LIZ();
            LJI = String.valueOf(C0H50.LIZIZ.LJFF);
            LJFF = SystemClock.elapsedRealtime();
        }
        return LJI;
    }

    public static String LIZIZ() {
        double dLIZJ;
        if (LIZIZ.getValue().booleanValue() && SystemClock.elapsedRealtime() - LIZLLL > 5000) {
            if (C0H50.LIZIZ() && LIZ.getValue().booleanValue()) {
                if (C0H50.LIZIZ == null) {
                    C0H50.LIZIZ = new C440070H7i();
                }
                C0H50.LIZIZ.LIZ();
                dLIZJ = C0H50.LIZIZ.LIZIZ;
            } else {
                dLIZJ = C0H50.LIZJ();
            }
            LJ = String.valueOf(dLIZJ);
            LIZLLL = SystemClock.elapsedRealtime();
        }
        return LJ;
    }
}
