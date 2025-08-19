package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.ss.android.ugc.aweme.im.picker.params.PickerTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841910xvG {
    public static final /* synthetic */ int LIZ = 0;

    public static Drawable LIZ(Context context, int i, PickerTheme theme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(theme, "theme");
        int i2 = C1837980xov.LIZ[theme.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return ContextCompat.getDrawable(context, i);
            }
            return ThemeHelperKt.getNightDrawable(context, i);
        }
        return ThemeHelperKt.getLightDrawable(context, i);
    }

    public static int LIZIZ(Context context, int i, PickerTheme theme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(theme, "theme");
        int i2 = C1837980xov.LIZ[theme.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
            }
            return C847820X7p.LIZJ(i, context);
        }
        return C847820X7p.LIZ(i, context);
    }
}
