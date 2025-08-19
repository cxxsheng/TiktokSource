package X;

import android.content.SharedPreferences;
import com.bytedance.mira.Mira;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0Hr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458080Hr1 {
    public static volatile C458080Hr1 LIZLLL;
    public SharedPreferences LIZ;
    public volatile boolean LIZIZ;
    public final Object LIZJ = new Object();

    public static C458080Hr1 LIZ() {
        if (LIZLLL == null) {
            synchronized (C458080Hr1.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C458080Hr1();
                }
            }
        }
        return LIZLLL;
    }

    public C458080Hr1() {
        this.LIZIZ = true;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin_global_info", 0);
        this.LIZ = sharedPreferences;
        this.LIZIZ = sharedPreferences.getBoolean("device_support_key", true);
    }
}
