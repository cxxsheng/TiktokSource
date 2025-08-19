package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.commerce.base.util.ScreenUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612510NtW {
    public static final int LIZ = ScreenUtil.INSTANCE.getScreenWidth();

    public static final float[] LIZIZ(float f, float f2, float f3, float f4) {
        return new float[]{f, f, f2, f2, f3, f3, f4, f4};
    }

    public static final int LIZJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(PluginResourcesKt.pluginContext(context, true), i);
    }

    public static final void LIZLLL(View view, Drawable drawable) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setBackground(drawable);
    }

    public static final void LJ(GradientDrawable gradientDrawable, int[] colors) {
        Intrinsics.checkNotNullParameter(gradientDrawable, "<this>");
        Intrinsics.checkNotNullParameter(colors, "colors");
        gradientDrawable.setColors(colors);
    }

    public static final void LJFF(GradientDrawable gradientDrawable, GradientDrawable.Orientation orientation) {
        Intrinsics.checkNotNullParameter(gradientDrawable, "<this>");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        gradientDrawable.setOrientation(orientation);
    }

    public static final View LIZ(View view, Function1<? super View, Boolean> condition) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (condition.invoke(view).booleanValue()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (condition.invoke(childAt).booleanValue() && childAt != null) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (viewLIZ = LIZ(childAt, condition)) != null) {
                return viewLIZ;
            }
        }
        return null;
    }
}
