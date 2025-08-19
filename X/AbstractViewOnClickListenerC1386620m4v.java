package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0m4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractViewOnClickListenerC1386620m4v implements View.OnClickListener {
    public final long a;
    public boolean b;
    public boolean c;
    public final RunnableC1386630m4w d;

    public abstract void LIZ();

    public boolean LIZIZ() {
        return this instanceof C1386610m4u;
    }

    public AbstractViewOnClickListenerC1386620m4v() {
        this(300L);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0m4w] */
    public AbstractViewOnClickListenerC1386620m4v(long j) {
        this.a = j;
        this.b = true;
        this.d = new Runnable() { // from class: X.0m4w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b = true;
            }
        };
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) {
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.b) {
            this.b = false;
            this.c = false;
            TimonTransmit.android_view_View_postDelayed(v, this.d, this.a);
            LIZ();
            return;
        }
        if (this.c) {
            this.c = false;
            TimonTransmit.android_view_View_removeCallbacks(v, this.d);
            TimonTransmit.android_view_View_postDelayed(v, this.d, this.a);
            LIZ();
            return;
        }
        if (!LIZIZ()) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(v, this.d);
        TimonTransmit.android_view_View_postDelayed(v, this.d, this.a);
    }
}
