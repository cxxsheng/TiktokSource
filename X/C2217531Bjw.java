package X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bjw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217531Bjw {
    public static final /* synthetic */ int LIZ = 0;

    public static ColorStateList LIZIZ(int i) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[]{-16842913}}, new int[]{C2217421Bjl.LIZ(1.0f, i, 1), C2217421Bjl.LIZ(1.0f, i, 3)});
    }

    public static Drawable LIZ(int i, Drawable drawable) {
        Drawable drawableNewDrawable;
        if (drawable == null) {
            return null;
        }
        int iLIZ = C2217421Bjl.LIZ(1.0f, i, 1);
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
            drawable = drawableNewDrawable;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        drawableMutate.setTint(iLIZ);
        return drawableMutate;
    }

    public static void LIZJ(int i, ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                LIZJ(i, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setTextColor(C2217421Bjl.LIZ(1.0f, i, 1));
            }
        }
    }
}
