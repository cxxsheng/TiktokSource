package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wGT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778180wGT {
    public static final C1778180wGT LIZ = new C1778180wGT();

    @JvmStatic
    public static final Drawable LIZ(Context context, float f, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (str == null) {
            str = "#FFFFFF";
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        gradientDrawable.setCornerRadius(C1781270wLS.LIZ(Math.max(0.0f, f)));
        return gradientDrawable;
    }
}
