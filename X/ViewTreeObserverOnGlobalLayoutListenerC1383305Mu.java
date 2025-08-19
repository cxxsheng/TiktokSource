package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1383305Mu implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
    public static final C1383005Mr d = new Object() { // from class: X.05Mr
    };
    public ViewTreeObserver a;
    public final View b;
    public final Function0<Unit> c;

    public ViewTreeObserverOnGlobalLayoutListenerC1383305Mu() {
        throw null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        LIZ();
        this.c.invoke();
    }

    public final void LIZ() {
        if (this.a.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a, this);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
        }
        this.b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        LIZ();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        Intrinsics.checkExpressionValueIsNotNull(viewTreeObserver, "v.viewTreeObserver");
        this.a = viewTreeObserver;
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1383305Mu(View view, Function0 function0) {
        this.b = view;
        this.c = function0;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        Intrinsics.checkExpressionValueIsNotNull(viewTreeObserver, "view.viewTreeObserver");
        this.a = viewTreeObserver;
    }
}
