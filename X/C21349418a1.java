package X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18a1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21349418a1 {
    public static final /* synthetic */ int LIZIZ = 0;
    public Vibrator LIZ;

    public final void LIZ(Context context) {
        if (context != null) {
            if (this.LIZ == null) {
                Object systemService = context.getSystemService("vibrator");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                this.LIZ = (Vibrator) systemService;
            }
            Vibrator vibrator = this.LIZ;
            if (vibrator != null) {
                vibrator.cancel();
            }
            if (Build.VERSION.SDK_INT < 26) {
                Vibrator vibrator2 = this.LIZ;
                if (vibrator2 != null) {
                    vibrator2.vibrate(40L);
                    return;
                }
                return;
            }
            VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(40L, 10);
            Vibrator vibrator3 = this.LIZ;
            if (vibrator3 == null) {
                return;
            }
            vibrator3.vibrate(vibrationEffectCreateOneShot);
        }
    }
}
