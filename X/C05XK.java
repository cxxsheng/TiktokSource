package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05XK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05XK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final Rect rect, final View childView, final View view) {
        TouchDelegate touchDelegate = new TouchDelegate(rect, childView, view) { // from class: X.05XN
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
                this.LIZ = childView;
                this.LIZIZ = view;
            }
        };
        TouchDelegate touchDelegate2 = view.getTouchDelegate();
        if (touchDelegate2 instanceof C05XJ) {
            C05XJ c05xj = (C05XJ) touchDelegate2;
            c05xj.getClass();
            Intrinsics.checkNotNullParameter(childView, "childView");
            c05xj.LIZ.put(childView, touchDelegate);
            return;
        }
        C05XJ c05xj2 = new C05XJ(view);
        Intrinsics.checkNotNullParameter(childView, "childView");
        c05xj2.LIZ.put(childView, touchDelegate);
        view.setTouchDelegate(c05xj2);
    }

    public static void LIZ(final View view, final int i, final int i2, final int i3, final int i4) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getVisibility() != 0) {
            return;
        }
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final View view2 = (View) parent;
        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.05XL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                view.setEnabled(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                rect.top -= i;
                rect.bottom += i2;
                rect.left -= i3;
                rect.right += i4;
                C05XK.LIZIZ(rect, view, view2);
            }
        });
    }
}
