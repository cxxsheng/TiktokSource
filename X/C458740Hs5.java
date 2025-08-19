package X;

import com.bytedance.mira.Mira;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0Hs5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458740Hs5 {
    public static C458740Hs5 LIZLLL;
    public int LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public C458720Hs3 LIZJ = null;

    public static C458740Hs5 LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C458740Hs5.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C458740Hs5();
                }
            }
        }
        return LIZLLL;
    }

    public static void LIZ(String str) {
        KevaSpAopHook.getSharedPreferences(Mira.LIZ.getApplicationContext(), "plugin_oat_info", 0).edit().remove(str).apply();
    }
}
