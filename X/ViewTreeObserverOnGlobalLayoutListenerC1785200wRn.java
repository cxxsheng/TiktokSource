package X;

import android.view.ViewTreeObserver;
import androidx.arch.core.util.Function;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* renamed from: X.0wRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1785200wRn implements ViewTreeObserver.OnGlobalLayoutListener {
    public WeakReference<Function<Unit, Unit>> a;

    public ViewTreeObserverOnGlobalLayoutListenerC1785200wRn() {
        this(null);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Function<Unit, Unit> function;
        WeakReference<Function<Unit, Unit>> weakReference = this.a;
        if (weakReference != null && (function = weakReference.get()) != null) {
            function.apply(Unit.INSTANCE);
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1785200wRn(Object obj) {
        this.a = null;
    }
}
