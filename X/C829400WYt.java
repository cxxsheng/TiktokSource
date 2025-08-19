package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829400WYt {
    public static final C829400WYt LIZ = new C829400WYt();

    public static Drawable LIZJ(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, i);
        return drawableMutate;
    }

    public static void LIZ(View navBar, AppCompatImageView ivBack, AppCompatImageView ivSearch, AppCompatImageView ivShare) {
        Drawable drawable;
        Drawable drawableLIZJ;
        Drawable drawableLIZJ2;
        Resources resources;
        Intrinsics.checkNotNullParameter(navBar, "navBar");
        Intrinsics.checkNotNullParameter(ivBack, "ivBack");
        Intrinsics.checkNotNullParameter(ivSearch, "ivSearch");
        Intrinsics.checkNotNullParameter(ivShare, "ivShare");
        Context context = navBar.getContext();
        navBar.setAlpha(1.0f);
        Drawable drawableLIZJ3 = null;
        if (context != null && (resources = context.getResources()) != null) {
            drawable = resources.getDrawable(R.drawable.__res_0x7f081c6a);
        } else {
            drawable = null;
        }
        navBar.setBackground(drawable);
        Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0829f6);
        if (drawable2 != null) {
            drawableLIZJ = LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white), drawable2);
        } else {
            drawableLIZJ = null;
        }
        ivBack.setImageDrawable(drawableLIZJ);
        Drawable drawable3 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082d8b);
        if (drawable3 != null) {
            drawableLIZJ2 = LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white), drawable3);
        } else {
            drawableLIZJ2 = null;
        }
        ivSearch.setImageDrawable(drawableLIZJ2);
        Drawable drawable4 = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082b0a);
        if (drawable4 != null) {
            drawableLIZJ3 = LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white), drawable4);
        }
        ivShare.setImageDrawable(drawableLIZJ3);
    }

    public static void LIZIZ(View navBar, AppCompatImageView ivBack, AppCompatImageView ivSearch, AppCompatImageView ivShare, int i, int i2) {
        Intrinsics.checkNotNullParameter(navBar, "navBar");
        Intrinsics.checkNotNullParameter(ivBack, "ivBack");
        Intrinsics.checkNotNullParameter(ivSearch, "ivSearch");
        Intrinsics.checkNotNullParameter(ivShare, "ivShare");
        int i3 = i2 - C1329350kaY.LIZJ;
        if (i3 > 0) {
            navBar.setAlpha((float) ((((i3 - i) + r1) * 1.0d) / i3));
        } else {
            navBar.setAlpha(1.0f);
        }
        navBar.setBackground(new ColorDrawable(-1));
        ivBack.setImageResource(R.drawable.__res_0x7f0829f6);
        ivSearch.setImageResource(R.drawable.__res_0x7f082d8b);
        ivShare.setImageResource(R.drawable.__res_0x7f082b0a);
    }
}
