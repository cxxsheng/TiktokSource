package X;

import Y.ARunnableS39S0201000_24;
import Y.ARunnableS3S0202000_24;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065250dia {
    public static final int LIZ = UnitUtils.dp2px(48.0d);

    @JvmStatic
    public static final void LIZJ(View view) {
        int i = LIZ;
        LIZIZ(i, i, view);
    }

    @JvmStatic
    public static final void LJ(View view) {
        LIZLLL(LIZ, view);
    }

    @JvmStatic
    public static final void LIZLLL(int i, View view) {
        ViewParent parent;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return;
        }
        Object parent2 = view.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent2;
        TimonTransmit.android_view_View_post(view2, new ARunnableS39S0201000_24(i, view, view2, 1));
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2, View view) {
        ViewParent parent;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return;
        }
        Object parent2 = view.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent2;
        TimonTransmit.android_view_View_post(view2, new ARunnableS3S0202000_24(i2, i, view, view2, 0));
    }

    public static void LJFF(final Rect bounds, final View child, final View parent) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(parent, "parent");
        TouchDelegate touchDelegate = new TouchDelegate(bounds, child, parent) { // from class: X.0WlW
            public final /* synthetic */ View LIZ;
            public final /* synthetic */ View LIZIZ;

            @Override // android.view.TouchDelegate
            public final boolean onTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.LIZ.getVisibility() == 0 && this.LIZIZ.getVisibility() == 0) {
                    return super.onTouchEvent(event);
                }
                return false;
            }

            {
                this.LIZ = child;
                this.LIZIZ = parent;
            }
        };
        TouchDelegate touchDelegate2 = parent.getTouchDelegate();
        if (touchDelegate2 instanceof C05SQ) {
            C05SQ c05sq = (C05SQ) touchDelegate2;
            c05sq.getClass();
            c05sq.LIZIZ.put(child, touchDelegate);
        } else {
            C05SQ c05sq2 = new C05SQ(parent);
            c05sq2.LIZIZ.put(child, touchDelegate);
            parent.setTouchDelegate(c05sq2);
        }
    }

    @JvmStatic
    public static final void LIZ(final View view, final int i, final int i2, final int i3, final int i4) {
        ViewParent parent;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return;
        }
        Object parent2 = view.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
        final View view2 = (View) parent2;
        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0diZ
            @Override // java.lang.Runnable
            public final void run() {
                View view3 = view;
                int i5 = i3;
                int i6 = i4;
                int i7 = i;
                int i8 = i2;
                View view4 = view2;
                Rect rect = new Rect();
                view3.setEnabled(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view3, rect);
                rect.top -= i5;
                rect.bottom += i6;
                rect.left -= i7;
                rect.right += i8;
                C1065250dia.LJFF(rect, view3, view4);
            }
        });
    }
}
