package X;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607550rpG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(GradientDrawable gradientDrawable, float f) {
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
    }

    public static GradientDrawable LIZ(int i, int i2, GradientDrawable.Orientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{i, i2});
        gradientDrawable.setOrientation(orientation);
        return gradientDrawable;
    }
}
