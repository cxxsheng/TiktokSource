package X;

import android.os.SystemClock;
import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.04DP, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C04DP implements View.OnClickListener {
    public final long a = 1500;
    public long b;

    public abstract void LIZ(View view);

    public C04DP(int i) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (view != null && SystemClock.uptimeMillis() - this.b > this.a) {
            this.b = SystemClock.uptimeMillis();
            LIZ(view);
        }
    }
}
