package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04z0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1317904z0 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final View LIZ;
    public final Context LIZIZ;
    public final GradientDrawable LIZJ;

    public final void LIZJ() {
        this.LIZ.setBackground(this.LIZJ);
    }

    public final void LIZ(int i) {
        this.LIZJ.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZIZ, i));
    }

    public C1317904z0(View view) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZIZ = context;
        if (view.getBackground() instanceof GradientDrawable) {
            Drawable background = view.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            gradientDrawable = (GradientDrawable) background;
        } else {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.mutate();
        this.LIZJ = gradientDrawable;
    }

    public final void LIZIZ(float f, float f2, float f3, float f4) {
        this.LIZJ.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
    }
}
