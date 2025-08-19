package X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381930lxM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(FragmentActivity context) {
        Vibrator vibrator;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("vibrator");
        if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(100L, -1));
            } else {
                vibrator.vibrate(100L);
            }
        }
    }

    public static void LIZ(Context context, long j) {
        Vibrator vibrator;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("vibrator");
        if (!(systemService instanceof Vibrator) || (vibrator = (Vibrator) systemService) == null || j <= 0) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(VibrationEffect.createOneShot(j, 50));
        } else {
            vibrator.vibrate(j);
        }
    }
}
