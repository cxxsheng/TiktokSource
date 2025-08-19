package X;

import android.content.Context;
import android.graphics.Point;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WQY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WQY {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Point point = new Point();
        Object systemService = context.getSystemService("window");
        if (systemService != null) {
            ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
            return point.x;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
    }
}
