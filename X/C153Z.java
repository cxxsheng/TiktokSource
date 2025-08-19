package X;

import android.os.SystemClock;
import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.153Z, reason: invalid class name */
/* loaded from: classes37.dex */
public abstract class C153Z implements View.OnClickListener {
    public long a;

    public abstract void LIZ();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.a > 500) {
            this.a = jElapsedRealtime;
            LIZ();
        }
    }
}
