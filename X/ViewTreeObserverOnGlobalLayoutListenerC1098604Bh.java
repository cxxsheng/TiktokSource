package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1098604Bh implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
    public final View a;
    public final Function0<Unit> b;
    public boolean c;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (!this.c && LIZ(this.a)) {
            this.c = true;
            this.b.invoke();
        } else if (this.c && !LIZ(this.a)) {
            this.c = false;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
    }

    public static boolean LIZ(View view) {
        if (!view.isShown()) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int width = view.getWidth() + i;
        int height = view.getHeight() + i2;
        int i3 = view.getContext().getResources().getDisplayMetrics().widthPixels;
        int i4 = view.getContext().getResources().getDisplayMetrics().heightPixels;
        if (i >= i3 || width <= 0 || i2 >= i4 || height <= 0) {
            return false;
        }
        return true;
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1098604Bh(View view, Function0<Unit> onShown) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onShown, "onShown");
        this.a = view;
        this.b = onShown;
        view.addOnAttachStateChangeListener(this);
    }
}
