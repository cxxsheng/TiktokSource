package X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09IT, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09IT {
    @JvmStatic
    public static int[] LIZIZ(View view) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        int measuredHeight = view.getMeasuredHeight();
        int measuredWidth = view.getMeasuredWidth();
        if ((measuredHeight <= 0 || measuredWidth <= 0) && (layoutParams = view.getLayoutParams()) != null) {
            measuredWidth = layoutParams.width;
            measuredHeight = layoutParams.height;
        }
        return new int[]{(int) LIZ(view.getContext(), measuredWidth, 0), (int) LIZ(view.getContext(), measuredHeight, 0)};
    }

    @JvmStatic
    public static float LIZ(Context context, float f, int i) {
        if (context == null) {
            return f;
        }
        if (C09IS.LIZ == null) {
            C09IS.LIZ = context.getResources().getDisplayMetrics();
        }
        DisplayMetrics displayMetrics = C09IS.LIZ;
        if (i != 0) {
            if (i != 1) {
                f = 0.0f;
            }
        } else {
            Intrinsics.checkNotNull(displayMetrics);
            f /= displayMetrics.density;
        }
        DisplayMetrics displayMetrics2 = C09IS.LIZ;
        Intrinsics.checkNotNull(displayMetrics2);
        float f2 = 3.0f;
        if (displayMetrics2.density < 3.0f) {
            f2 = 2.0f;
        }
        return (f * f2) + 0.5f;
    }
}
