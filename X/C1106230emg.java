package X;

import android.content.Context;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0emg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106230emg {
    public static int LIZ = -1;
    public static float LIZIZ = -1.0f;

    @JvmStatic
    public static final int LIZ(int i, Context context) {
        if (context == null) {
            return 0;
        }
        if (LIZIZ < 0.0f) {
            LIZIZ = context.getResources().getDisplayMetrics().density;
        }
        return (int) ((i / LIZIZ) + 0.5f);
    }
}
