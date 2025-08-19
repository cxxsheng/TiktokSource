package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05Vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1406205Vp {
    public static final /* synthetic */ int LIZ = 0;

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
        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.05Vo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final Rect rect = new Rect();
                view.setEnabled(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                rect.top -= (int) UIUtils.dip2Px(view.getContext(), i3);
                rect.bottom += (int) UIUtils.dip2Px(view.getContext(), i4);
                rect.left -= (int) UIUtils.dip2Px(view.getContext(), i);
                rect.right += (int) UIUtils.dip2Px(view.getContext(), i2);
                final View child = view;
                final View parent3 = view2;
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(parent3, "parent");
                C836760WlL c836760WlL = new C836760WlL(rect, child, parent3) { // from class: X.05Vr
                    public final /* synthetic */ View LJFF;
                    public final /* synthetic */ View LJI;

                    @Override // X.C836760WlL, android.view.TouchDelegate
                    public final boolean onTouchEvent(MotionEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!this.LJFF.isAttachedToWindow() || !this.LJI.isAttachedToWindow() || this.LJFF.getVisibility() != 0 || this.LJI.getVisibility() != 0 || this.LJFF.getAlpha() == 0.0f || this.LJI.getAlpha() == 0.0f) {
                            return false;
                        }
                        return super.onTouchEvent(event);
                    }

                    {
                        this.LJFF = child;
                        this.LJI = parent3;
                    }
                };
                TouchDelegate touchDelegate = parent3.getTouchDelegate();
                if (touchDelegate instanceof C1399905Te) {
                    C1399905Te c1399905Te = (C1399905Te) touchDelegate;
                    c1399905Te.getClass();
                    c1399905Te.LIZIZ.put(child, c836760WlL);
                } else {
                    C1399905Te c1399905Te2 = new C1399905Te(parent3);
                    c1399905Te2.LIZIZ.put(child, c836760WlL);
                    parent3.setTouchDelegate(c1399905Te2);
                }
                child.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.05Vq
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        C1399905Te c1399905Te3;
                        Intrinsics.checkNotNullParameter(v, "v");
                        TouchDelegate touchDelegate2 = parent3.getTouchDelegate();
                        if ((touchDelegate2 instanceof C1399905Te) && (c1399905Te3 = (C1399905Te) touchDelegate2) != null) {
                            c1399905Te3.LIZIZ.remove(v);
                        }
                    }
                });
            }
        });
    }
}
