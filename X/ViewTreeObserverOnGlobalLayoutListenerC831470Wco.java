package X;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.0Wco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class ViewTreeObserverOnGlobalLayoutListenerC831470Wco implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
    public final WeakHashMap<View, Boolean> a = new WeakHashMap<>();

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean z;
        int i;
        if (Build.VERSION.SDK_INT < 28) {
            for (Map.Entry<View, Boolean> entry : this.a.entrySet()) {
                View key = entry.getKey();
                boolean zBooleanValue = entry.getValue().booleanValue();
                if (key.isShown() && key.getWindowVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (zBooleanValue != z) {
                    if (z) {
                        i = 16;
                    } else {
                        i = 32;
                    }
                    ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(key, i);
                    this.a.put(key, Boolean.valueOf(z));
                }
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this);
    }
}
