package X;

import android.graphics.Bitmap;
import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* renamed from: X.09Ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2382209Ez {
    public static volatile Bitmap LIZ;

    public static Bitmap LIZ() {
        Bitmap bitmap = LIZ;
        if (bitmap != null && bitmap.isRecycled()) {
            return null;
        }
        return LIZ;
    }

    public static void LIZIZ(View view) {
        LIZ = null;
        C0ODC.LIZIZ(view, new ALambdaS888S0100000_4((Function1) null, 532));
    }
}
