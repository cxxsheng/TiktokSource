package X;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17FL, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17FL {
    public static final int LIZIZ(int i) {
        return C1641050shI.LIZIZ(i);
    }

    public static final float LIZJ(int i) {
        DisplayMetrics displayMetrics = C1606010rmm.LIZ.getApplicationContext().getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return (i / displayMetrics.density) + 0.5f;
    }

    public static final int LIZ(Context context, boolean z, int i) {
        Intrinsics.checkNotNullParameter(C21034117Cu.LIZ, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJIL = C1621630sBy.LJIL();
        int iLIZ = C1503405np.LIZ(context);
        if (!C1503405np.LIZIZ) {
            return iLJIL - iLIZ;
        }
        Activity activityLIZ = C1295704vQ.LIZ(context);
        if (activityLIZ == null || (activityLIZ.getWindow().getAttributes().flags & 1024) != 0 || !z) {
            return iLJIL;
        }
        if (i == 0) {
            if (PadConfigUtils.LIZJ()) {
                return iLJIL - iLIZ;
            }
            return iLJIL;
        }
        return iLJIL - iLIZ;
    }
}
