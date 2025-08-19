package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import t.TimonTransmit;

/* renamed from: X.1Gx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractViewOnClickListenerC2353101Gx7 implements View.OnClickListener {
    public static boolean b = true;
    public static final RunnableC2353131GxA c = new Runnable() { // from class: X.1GxA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            AbstractViewOnClickListenerC2353101Gx7.b = true;
        }
    };
    public final long a = 500;

    public abstract void LIZ(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (b) {
            b = false;
            TimonTransmit.android_view_View_postDelayed(view, c, this.a);
            LIZ(view);
        }
    }
}
