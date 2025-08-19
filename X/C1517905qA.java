package X;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1517905qA {
    static {
        new C1517905qA();
    }

    @JvmStatic
    public static final void LIZ(final View view, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (runnable != null && ViewCompat.isAttachedToWindow(view)) {
            Rect rect = new Rect();
            if (view.getVisibility() == 0 && view.getGlobalVisibleRect(rect) && !rect.isEmpty() && !AppMonitor.INSTANCE.isAppBackground()) {
                runnable.run();
            } else {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.05qB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1517905qA.LIZ(view, runnable);
                    }
                }, 100L);
            }
        }
    }
}
