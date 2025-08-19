package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166390gLi {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Drawable LIZIZ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZJ(context, i, R.color.TextPrimary, i2);
    }

    @JvmStatic
    public static final Integer LIZ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i2 == 3) {
            return C1170870gSw.LIZJ(context, i);
        }
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
    }

    @JvmStatic
    public static final Drawable LIZLLL(Context context, int i, Drawable drawable) {
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (drawable == null || (numLIZ = LIZ(R.color.TextPrimary, i, context)) == null) {
            return null;
        }
        return C560250LrQ.LIZ(numLIZ.intValue(), drawable);
    }

    @JvmStatic
    public static final Drawable LIZJ(Context context, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numLIZ = LIZ(i2, i3, context);
        if (numLIZ == null) {
            return null;
        }
        int iIntValue = numLIZ.intValue();
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable == null) {
            return null;
        }
        return C560250LrQ.LIZ(iIntValue, drawable);
    }
}
