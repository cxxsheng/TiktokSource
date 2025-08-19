package X;

import android.content.Context;

/* renamed from: X.0yfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870770yfo {
    public static int LIZ(Context context, double d) {
        if (context != null) {
            return (int) ((d / context.getResources().getDisplayMetrics().density) + 0.5d);
        }
        return 0;
    }

    public static int LIZIZ(Context context, float f) {
        if (context != null) {
            return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
        }
        return 0;
    }
}
