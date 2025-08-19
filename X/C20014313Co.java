package X;

import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import java.util.HashMap;

/* renamed from: X.13Co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20014313Co {
    public static C20014313Co LIZIZ;
    public static boolean LIZJ;
    public final HashMap<String, Float> LIZ = new HashMap<>();

    public static C20014313Co LIZ() {
        if (LIZIZ == null) {
            synchronized (PowerSavingMode.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C20014313Co();
                }
            }
        }
        return LIZIZ;
    }
}
