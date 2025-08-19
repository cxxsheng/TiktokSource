package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037620d01 {
    public static final /* synthetic */ int LIZ = 0;

    public static Drawable LIZJ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            if (drawableMutate != null) {
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
            }
        }
        return drawable;
    }

    @JvmStatic
    public static final Drawable LIZIZ(boolean z, CommentColorMode colorMode, Context context) {
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            return LIZJ(R.drawable.__res_0x7f082cfd, R.color.__res_0x7f06001c, context);
        }
        if (C1041280d5v.LJFF(colorMode)) {
            return LIZJ(R.drawable.__res_0x7f082d02, R.color.__res_0x7f060198, context);
        }
        if (C1041280d5v.LIZLLL(colorMode)) {
            return LIZJ(R.drawable.__res_0x7f082d02, R.color.__res_0x7f060097, context);
        }
        return LIZJ(R.drawable.__res_0x7f082d02, R.color.TextReverse3, context);
    }

    @JvmStatic
    public static final Drawable LIZ(boolean z, CommentColorMode colorMode, Context context) {
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            if (C1041280d5v.LJFF(colorMode)) {
                return LIZJ(R.drawable.__res_0x7f082d0a, R.color.__res_0x7f060198, context);
            }
            if (C1041280d5v.LIZLLL(colorMode)) {
                return LIZJ(R.drawable.__res_0x7f082d0a, R.color.__res_0x7f060097, context);
            }
            return LIZJ(R.drawable.__res_0x7f082d0a, R.color.TextReverse3, context);
        }
        if (C1041280d5v.LJFF(colorMode)) {
            return LIZJ(R.drawable.__res_0x7f082d10, R.color.__res_0x7f060198, context);
        }
        if (C1041280d5v.LIZLLL(colorMode)) {
            return LIZJ(R.drawable.__res_0x7f082d10, R.color.__res_0x7f060097, context);
        }
        return LIZJ(R.drawable.__res_0x7f082d10, R.color.TextReverse3, context);
    }
}
