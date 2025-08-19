package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853980XVh implements C10GZ {
    public static final C853980XVh LIZ = new C853980XVh();

    @Override // X.C10GZ
    public final Drawable LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f3), context);
    }

    @Override // X.C10GZ
    public final Drawable LIZIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082c68);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, i);
            return drawableMutate;
        }
        return null;
    }
}
