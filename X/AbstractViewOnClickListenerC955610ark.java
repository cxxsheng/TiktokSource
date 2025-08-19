package X;

import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import t.TimonTransmit;

/* renamed from: X.0ark, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractViewOnClickListenerC955610ark implements View.OnClickListener {
    public static boolean b = true;
    public static final RunnableC955620arl c = new Runnable() { // from class: X.0arl
        @Override // java.lang.Runnable
        public final void run() {
            AbstractViewOnClickListenerC955610ark.b = true;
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
