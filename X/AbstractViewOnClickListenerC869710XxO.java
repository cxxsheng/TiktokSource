package X;

import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.0XxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractViewOnClickListenerC869710XxO implements View.OnClickListener {
    public long a;

    public abstract void LIZ(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > this.a + 500) {
            LIZ(view);
            this.a = jCurrentTimeMillis;
        }
    }
}
