package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0DU9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DU9 {
    public static final int[] LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return iArr;
    }

    public static final void LIZ(View view) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    public static final float LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getHeight() == 0 || view.getWidth() == 0) {
            return 0.0f;
        }
        int[] iArrLIZJ = LIZJ(view);
        int[] screenSize = ScreenUtils.getScreenSize();
        int i = iArrLIZJ[0];
        int i2 = iArrLIZJ[1];
        int i3 = screenSize[0];
        int i4 = screenSize[1];
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i, 0), i3);
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i + view.getWidth(), 0), i3);
        return RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast((((RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i2 + view.getHeight(), 0), i4) - RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i2, 0), i4)) * 1.0f) * (iCoerceAtMost2 - iCoerceAtMost)) / RangesKt___RangesKt.coerceAtLeast(view.getHeight() * view.getWidth(), 1), 0.0f), 1.0f);
    }

    public static final void LJI(int i, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(1, i);
    }

    public static final void LJII(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final void LIZLLL(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static final void LJIIIIZZ(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static final void LJ(View view, boolean z, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(i, i2, i3, i4);
            if (z) {
                marginLayoutParams.setMarginEnd(i3);
                marginLayoutParams.setMarginStart(i);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }
}
