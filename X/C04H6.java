package X;

import android.content.Context;

/* renamed from: X.04H6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04H6 {
    public static int LIZ(double d) {
        Context context = C04H7.LIZ;
        if (context != null && context.getResources() != null && C04H7.LIZ.getResources().getDisplayMetrics() != null) {
            return (int) ((d * C04H7.LIZ.getResources().getDisplayMetrics().density) + 0.5d);
        }
        return 0;
    }
}
