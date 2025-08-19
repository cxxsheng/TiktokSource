package X;

import android.content.Context;
import android.os.Vibrator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19LX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19LX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator = (Vibrator) systemService;
        if (vibrator.hasVibrator()) {
            vibrator.cancel();
        }
    }

    public static void LIZIZ(Context context, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        Vibrator vibrator = (Vibrator) systemService;
        if (vibrator.hasVibrator()) {
            long[] jArr = {100, 100};
            if (z) {
                i = 0;
            } else {
                i = -1;
            }
            vibrator.vibrate(jArr, i);
        }
    }
}
