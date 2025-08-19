package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0Lwu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563650Lwu {
    public static void LIZ(final View view, final float f, final float f2, final int i, final int i2) {
        if (view != null && view.getParent() != null) {
            TimonTransmit.android_view_View_post((View) view.getParent(), new Runnable() { // from class: X.0Lwt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    view.setEnabled(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                    rect.top -= i;
                    rect.bottom += i2;
                    rect.left = (int) (rect.left - f);
                    rect.right = (int) (rect.right + f2);
                    TouchDelegate touchDelegate = new TouchDelegate(rect, view);
                    if (View.class.isInstance(view.getParent())) {
                        ((View) view.getParent()).setTouchDelegate(touchDelegate);
                    }
                }
            });
        }
    }
}
