package X;

import android.os.Vibrator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559490LqC {
    public static final C559490LqC LIZ = new C559490LqC();
    public static Vibrator LIZIZ;

    public static Vibrator LIZ() {
        if (LIZIZ == null) {
            Object systemService = C840820Wrt.LIZJ().getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            LIZIZ = (Vibrator) systemService;
        }
        return LIZIZ;
    }

    public static void LIZIZ(long j) {
        Vibrator vibratorLIZ = LIZ();
        if (vibratorLIZ == null) {
            return;
        }
        vibratorLIZ.vibrate(j);
    }
}
