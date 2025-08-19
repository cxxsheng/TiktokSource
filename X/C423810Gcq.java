package X;

import android.content.Context;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Gcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423810Gcq {
    @JvmStatic
    public static final int LIZ(double d) {
        return LIZIZ(C2268221DjV.LIZIZ(), d);
    }

    @JvmStatic
    public static final int LIZIZ(Context context, double d) {
        if (context != null && context.getResources() != null && context.getResources().getDisplayMetrics() != null) {
            return (int) ((d * context.getResources().getDisplayMetrics().density) + 0.5f);
        }
        return 0;
    }
}
