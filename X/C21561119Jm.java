package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21561119Jm {
    public static final /* synthetic */ int LIZJ = 0;
    public final View LIZ;
    public final GradientDrawable LIZIZ;

    public C21561119Jm(View view) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        Intrinsics.checkNotNullExpressionValue(view.getContext(), "view.context");
        if (view.getBackground() instanceof GradientDrawable) {
            Drawable background = view.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            gradientDrawable = (GradientDrawable) background;
        } else {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.mutate();
        this.LIZIZ = gradientDrawable;
    }
}
