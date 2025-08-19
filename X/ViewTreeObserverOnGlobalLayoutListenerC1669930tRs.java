package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1669930tRs implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
    public static final /* synthetic */ int e = 0;
    public final View a;
    public final Runnable b;
    public ViewTreeObserver c;
    public boolean d;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Runnable runnable;
        if (!this.d && (runnable = this.b) != null) {
            runnable.run();
        }
    }

    public final void LIZ() {
        if (this.d) {
            return;
        }
        this.d = true;
        if (this.c.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.c, this);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
        }
        this.a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ViewTreeObserver viewTreeObserver = v.getViewTreeObserver();
        Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
        this.c = viewTreeObserver;
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1669930tRs(View view, Runnable runnable) {
        this.a = view;
        this.b = runnable;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
        this.c = viewTreeObserver;
    }
}
