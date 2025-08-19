package X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1ErA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2298451ErA implements Drawable.Callback {
    public final TextView a;
    public final InterfaceC2298481ErD b;
    public Rect c;

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(final Drawable drawable) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.1ErC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.invalidateDrawable(drawable);
                }
            });
            return;
        }
        Rect bounds = drawable.getBounds();
        if (!this.c.equals(bounds)) {
            RunnableC2298441Er9 runnableC2298441Er9 = (RunnableC2298441Er9) this.b;
            TimonTransmit.android_view_View_removeCallbacks(runnableC2298441Er9.a, runnableC2298441Er9);
            TimonTransmit.android_view_View_post(runnableC2298441Er9.a, runnableC2298441Er9);
            this.c = new Rect(bounds);
            return;
        }
        this.a.invalidate();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        TimonTransmit.android_view_View_removeCallbacks(this.a, runnable);
    }

    public C2298451ErA(TextView textView, RunnableC2298441Er9 runnableC2298441Er9, Rect rect) {
        this.a = textView;
        this.b = runnableC2298441Er9;
        this.c = new Rect(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        TimonTransmit.android_view_View_postDelayed(this.a, runnable, j - SystemClock.uptimeMillis());
    }
}
