package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774640wAl {
    @JvmStatic
    public static void LIZ(final View view, final Function0 onUIFirstFrameListener) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onUIFirstFrameListener, "onUIFirstFrameListener");
        if (view.getViewTreeObserver().isAlive() && view.isAttachedToWindow()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(view.getViewTreeObserver(), new ViewTreeObserverOnDrawListenerC1774620wAj(view, onUIFirstFrameListener));
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0wAm
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    View view2 = view;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(view2.getViewTreeObserver(), new ViewTreeObserverOnDrawListenerC1774620wAj(view2, onUIFirstFrameListener));
                    view.removeOnAttachStateChangeListener(this);
                }
            });
        }
    }
}
