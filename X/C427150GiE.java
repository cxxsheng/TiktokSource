package X;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.0GiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427150GiE {
    public static int LIZ(double d) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        if (applicationLIZIZ != null && applicationLIZIZ.getResources() != null && applicationLIZIZ.getResources().getDisplayMetrics() != null) {
            return (int) ((d * applicationLIZIZ.getResources().getDisplayMetrics().density) + 0.5d);
        }
        return 0;
    }

    public static int LIZJ(FragmentActivity fragmentActivity, double d) {
        return (int) ((d / fragmentActivity.getResources().getDisplayMetrics().density) + 0.5d);
    }

    public static int LIZIZ(Context context, double d) {
        if (context != null && context.getResources() != null && context.getResources().getDisplayMetrics() != null) {
            return (int) ((d * context.getResources().getDisplayMetrics().density) + 0.5d);
        }
        return 0;
    }
}
