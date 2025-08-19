package X;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.commerce.base.view.ViewKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359520DwR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(MotionEvent ev, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            return;
        }
        View viewLIZ = LIZ(1, new Point((int) ev.getRawX(), (int) ev.getRawY()), view);
        View viewLIZ2 = LIZ(-1, new Point((int) ev.getRawX(), (int) ev.getRawY()), view);
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("CheckViewHelper", new ALambdaS529S0200000_4(viewLIZ, viewLIZ2, 8));
    }

    public static View LIZ(int i, Point point, View view) {
        int i2;
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        for (View view2 : ViewKt.getChildren(view)) {
            if (view2 instanceof ViewGroup) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                int width = view2.getWidth() + i3;
                int height = view2.getHeight() + i4;
                int i5 = point.x;
                if (i3 <= i5 && i5 <= width && i4 <= (i2 = point.y) && i2 <= height) {
                    if (view2.canScrollHorizontally(i)) {
                        return view2;
                    }
                    View viewLIZ = LIZ(i, point, view2);
                    if (viewLIZ != null) {
                        return viewLIZ;
                    }
                }
            }
        }
        return null;
    }
}
