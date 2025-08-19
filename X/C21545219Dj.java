package X;

import android.content.Context;

/* renamed from: X.19Dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21545219Dj extends AbstractC21544919Dg {
    public final int LIZIZ(Context context, double d) {
        return (int) ((d / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int LIZ(Context context, Context context2) {
        boolean z;
        if (context == null) {
            context = context2;
        }
        if (context.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        int iLIZIZ = LIZIZ(context, C0BT3.LIZIZ(context));
        int iLIZIZ2 = LIZIZ(context, C0BT3.LIZ(context));
        if (z) {
            return Math.min(iLIZIZ, iLIZIZ2);
        }
        return Math.max(iLIZIZ, iLIZIZ2);
    }
}
