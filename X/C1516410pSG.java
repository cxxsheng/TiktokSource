package X;

import android.content.Context;
import android.util.TypedValue;

/* renamed from: X.0pSG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516410pSG {
    public static float LIZ(Context context, float f) {
        if (context != null) {
            return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
        }
        return 0.0f;
    }

    public static int LIZIZ(Context context, double d) {
        if (context != null) {
            return (int) ((d / context.getResources().getDisplayMetrics().density) + 0.5d);
        }
        return 0;
    }

    public static int LIZJ(Context context, float f) {
        if (context != null) {
            return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
        }
        return 0;
    }

    public static float LIZLLL(Context context, float f) {
        if (context != null) {
            return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }
}
