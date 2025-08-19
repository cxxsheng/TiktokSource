package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830920xdX {
    @JvmStatic
    public static final float LIZ(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    @JvmStatic
    public static final C1830930xdY LIZIZ(Context context, int i, TextView titleView, TextView subTitleView) {
        float fLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        Intrinsics.checkNotNullParameter(subTitleView, "subTitleView");
        if (i == 1) {
            fLIZ = LIZ(context, 52.0f);
        } else {
            fLIZ = LIZ(context, 51.0f);
        }
        int i2 = (int) fLIZ;
        int iLIZ = (int) LIZ(context, 6.0f);
        int iLIZ2 = (int) LIZ(context, 76.0f);
        int iLIZ3 = (int) LIZ(context, 8.0f);
        int iLIZ4 = (int) LIZ(context, 18.0f);
        int i3 = iLIZ2 + iLIZ + iLIZ3;
        int screenWidth = ((ScreenUtils.getScreenWidth(context) - ((int) LIZ(context, 110.0f))) - i3) - i2;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(screenWidth, Integer.MIN_VALUE);
        titleView.measure(iMakeMeasureSpec, 0);
        int measuredWidth = titleView.getMeasuredWidth();
        subTitleView.measure(iMakeMeasureSpec, 0);
        int iMax = Math.max(measuredWidth, subTitleView.getMeasuredWidth());
        int i4 = screenWidth - iMax;
        if (i4 < iLIZ4) {
            iLIZ4 = i4;
        }
        int i5 = i2 + iMax + iLIZ4;
        return new C1830930xdY(i3 + i5, iMax, i5 + iLIZ);
    }
}
