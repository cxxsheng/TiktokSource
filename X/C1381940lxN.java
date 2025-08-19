package X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

/* renamed from: X.0lxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381940lxN {
    public static void LIZ(Context context) {
        Object systemService;
        Vibrator vibrator = null;
        if (context != null) {
            systemService = context.getSystemService("vibrator");
        } else {
            systemService = null;
        }
        if (systemService instanceof Vibrator) {
            vibrator = (Vibrator) systemService;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (vibrator != null) {
                vibrator.vibrate(VibrationEffect.createOneShot(35L, 255));
            }
        } else {
            if (vibrator == null) {
                return;
            }
            vibrator.vibrate(35L);
        }
    }
}
