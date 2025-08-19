package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0xRU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractViewOnClickListenerC1823450xRU implements View.OnClickListener {
    public final long a;
    public boolean b = true;
    public final RunnableC1823460xRV c = new Runnable() { // from class: X.0xRV
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.b = true;
        }
    };

    public abstract void LIZ();

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xRV] */
    public AbstractViewOnClickListenerC1823450xRU(long j) {
        this.a = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) {
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.b) {
            this.b = false;
            TimonTransmit.android_view_View_postDelayed(v, this.c, this.a);
            LIZ();
        }
    }
}
