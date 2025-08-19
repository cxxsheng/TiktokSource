package X;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.commerce.base.util.ScreenUtil;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363000E4x {
    public static final int LIZ = ScreenUtil.INSTANCE.getScreenWidth();

    public static final int LIZLLL(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor1(context, i);
    }

    public static final void LJ(View view, Drawable drawable) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setBackground(drawable);
    }

    public static final void LJFF(GradientDrawable gradientDrawable, int[] colors) {
        Intrinsics.checkNotNullParameter(gradientDrawable, "<this>");
        Intrinsics.checkNotNullParameter(colors, "colors");
        gradientDrawable.setColors(colors);
    }

    public static final void LJI(GradientDrawable gradientDrawable, GradientDrawable.Orientation orientation) {
        Intrinsics.checkNotNullParameter(gradientDrawable, "<this>");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        gradientDrawable.setOrientation(orientation);
    }

    public static final View LIZJ(int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (viewGroup.getChildCount() < i + 1) {
            return null;
        }
        return viewGroup.getChildAt(i);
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

    public static float[] LIZIZ(float f, float f2, float f3, float f4) {
        float dpFloat = DimensUtilKt.getDpFloat(Float.valueOf(f));
        float dpFloat2 = DimensUtilKt.getDpFloat(Float.valueOf(f2));
        float dpFloat3 = DimensUtilKt.getDpFloat(Float.valueOf(f3));
        float dpFloat4 = DimensUtilKt.getDpFloat(Float.valueOf(f4));
        return new float[]{dpFloat, dpFloat, dpFloat2, dpFloat2, dpFloat3, dpFloat3, dpFloat4, dpFloat4};
    }

    public static final void LJII(View view, boolean z, float f, float f2, float f3, float f4) {
        final float dpFloat = f4;
        final float dpFloat2 = f3;
        final float dpFloat3 = f2;
        final float dpFloat4 = f;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            dpFloat4 = DimensUtilKt.getDpFloat(Float.valueOf(dpFloat4));
        }
        if (z) {
            dpFloat3 = DimensUtilKt.getDpFloat(Float.valueOf(dpFloat3));
        }
        if (z) {
            dpFloat2 = DimensUtilKt.getDpFloat(Float.valueOf(dpFloat2));
        }
        if (z) {
            dpFloat = DimensUtilKt.getDpFloat(Float.valueOf(dpFloat));
        }
        Float fMaxOrNull = ArraysKt___ArraysKt.maxOrNull(new float[]{dpFloat4, dpFloat3, dpFloat2, dpFloat});
        if (fMaxOrNull != null) {
            final float fFloatValue = fMaxOrNull.floatValue();
            if (fFloatValue > 0.0f) {
                view.setClipToOutline(true);
                view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0469
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view2, Outline outline) {
                        int i;
                        int i2;
                        int width;
                        int height;
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        float fMin = Math.min(Math.min(view2.getWidth(), view2.getHeight()) / 2, fFloatValue);
                        float f5 = dpFloat4;
                        if (f5 <= 0.0f && dpFloat <= 0.0f) {
                            i = -((int) fMin);
                        } else {
                            i = 0;
                        }
                        if (f5 <= 0.0f && dpFloat3 <= 0.0f) {
                            i2 = -((int) fMin);
                        } else {
                            i2 = 0;
                        }
                        if (dpFloat3 <= 0.0f && dpFloat2 <= 0.0f) {
                            width = view2.getWidth() + ((int) fMin);
                        } else {
                            width = view2.getWidth();
                        }
                        if (dpFloat <= 0.0f && dpFloat2 <= 0.0f) {
                            height = view2.getHeight() + ((int) fMin);
                        } else {
                            height = view2.getHeight();
                        }
                        outline.setRoundRect(i, i2, width, height, fMin);
                    }
                });
                return;
            }
        }
        view.setClipToOutline(false);
        view.setOutlineProvider(null);
    }
}
