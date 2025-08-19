package X;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.Window;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O55, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O55 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static void LIZIZ(Window window, int i) {
        Intrinsics.checkNotNullParameter(window, "window");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 134217728);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, Color.argb(255, Color.red(i), Color.green(i), Color.blue(i)));
    }
}
