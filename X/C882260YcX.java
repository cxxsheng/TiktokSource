package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882260YcX {
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        FixedRatioFrameLayout fixedRatioFrameLayout = new FixedRatioFrameLayout(context, null);
        fixedRatioFrameLayout.setMode(1);
        fixedRatioFrameLayout.setWhRatio(0.625f);
        fixedRatioFrameLayout.measure(View.MeasureSpec.makeMeasureSpec((int) (C14HI.LIZIZ(context, null, null) * 0.5f), 1073741824), 0);
        int measuredHeight = fixedRatioFrameLayout.getMeasuredHeight();
        float fLIZ = C938603ev.LIZ(20);
        float fLIZ2 = C938603ev.LIZ(12);
        C938603ev.LIZ(36);
        float fLIZ3 = ((measuredHeight - C938603ev.LIZ(4)) - fLIZ) + C938603ev.LIZ(12);
        LIZ = 1;
        while (true) {
            float fLIZ4 = C938603ev.LIZ(48);
            int i2 = LIZ;
            int i3 = (int) ((fLIZ3 - (fLIZ4 * i2)) / 3);
            if (i3 < fLIZ2) {
                int i4 = i2 - 1;
                LIZ = i4;
                return i4;
            }
            LIZ = i2 + 1;
            LIZIZ = i3;
        }
    }
}
