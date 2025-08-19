package X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.BDASplashBlingRoundLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.18aH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21351018aH extends AbstractViewOnTouchListenerC21351118aI {
    public final /* synthetic */ C21388618gL c;
    public final /* synthetic */ InterfaceC21350518aC d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21351018aH(final BDASplashBlingRoundLayout bDASplashBlingRoundLayout, final Rect rect, C21388618gL c21388618gL, C21350418aB c21350418aB) {
        new View.OnTouchListener(bDASplashBlingRoundLayout, rect) { // from class: X.18aI
            public final View a;
            public final Rect b;

            {
                Intrinsics.checkNotNullParameter(bDASplashBlingRoundLayout, "baseView");
                Intrinsics.checkNotNullParameter(rect, "scaleArea");
                this.a = bDASplashBlingRoundLayout;
                this.b = rect;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View v, MotionEvent event) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                View view = this.a;
                Rect rect2 = this.b;
                if (view == null || rect2 == null) {
                    return false;
                }
                Context context = view.getContext();
                Rect rect3 = new Rect();
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                int i = iArr[0];
                rect3.left = i;
                rect3.top = iArr[1];
                rect3.right = i + view.getWidth();
                rect3.bottom = rect3.top + view.getHeight();
                Intrinsics.checkNotNull(context);
                Point point = new Point(rect3.centerX(), rect3.centerY());
                if (point.x >= 0 && point.y >= 0) {
                    rect3.left = RangesKt___RangesKt.coerceIn(rect3.left - ((int) C2198208cb.LIZIZ(context, rect2.left)), 0, point.x);
                    rect3.top = RangesKt___RangesKt.coerceIn(rect3.top - ((int) C2198208cb.LIZIZ(context, rect2.top)), 0, point.y);
                    rect3.right = RangesKt___RangesKt.coerceAtLeast(rect3.right + ((int) C2198208cb.LIZIZ(context, rect2.right)), point.x);
                    rect3.bottom = RangesKt___RangesKt.coerceAtLeast(rect3.bottom + ((int) C2198208cb.LIZIZ(context, rect2.bottom)), point.y);
                }
                if (event.getAction() == 0 && rect3.contains((int) event.getRawX(), (int) event.getRawY())) {
                    return true;
                }
                if (event.getAction() != 1) {
                    return false;
                }
                float rawX = event.getRawX();
                float rawY = event.getRawY();
                C21351018aH c21351018aH = (C21351018aH) this;
                if (c21351018aH.c.getVisibility() == 0 && c21351018aH.c.LIZ(rawX, rawY)) {
                    c21351018aH.d.LIZ();
                }
                c21351018aH.d.LIZJ(rawX, rawY, null, null);
                return true;
            }
        };
        this.c = c21388618gL;
        this.d = c21350418aB;
    }
}
