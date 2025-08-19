package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYV, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MYV {
    public static final Drawable LIZIZ(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, i);
        return drawableMutate;
    }

    public static final void LIZJ(View view, Function1<? super ViewGroup.MarginLayoutParams, Unit> block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null) {
            block.invoke(layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static final void LIZ(int i, int i2, SmartImageView smartImageView) {
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        Drawable drawable = ContextCompat.getDrawable(smartImageView.getContext(), i);
        if (drawable != null) {
            smartImageView.setImageDrawable(LIZIZ(i2, drawable));
        }
    }
}
