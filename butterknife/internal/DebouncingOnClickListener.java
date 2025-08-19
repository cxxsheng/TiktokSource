package butterknife.internal;

import android.view.View;
import butterknife.internal.DebouncingOnClickListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public abstract class DebouncingOnClickListener implements View.OnClickListener {
    public static final Runnable ENABLE_AGAIN = new Runnable() { // from class: X.108A
        @Override // java.lang.Runnable
        public final void run() {
            DebouncingOnClickListener.enabled = true;
        }
    };
    public static boolean enabled = true;

    public abstract void doClick(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (enabled) {
            enabled = false;
            TimonTransmit.android_view_View_post(view, ENABLE_AGAIN);
            doClick(view);
        }
    }
}
