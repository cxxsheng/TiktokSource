package X;

import Y.ARunnableS352S0100000_16;
import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import t.TimonTransmit;

/* renamed from: X.0R0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractViewOnClickListenerC693200R0x implements View.OnClickListener {
    public final long a;
    public boolean b;
    public final ARunnableS352S0100000_16 c;

    public abstract void LIZ(View view);

    public boolean LIZIZ() {
        return this instanceof C0R0V;
    }

    public AbstractViewOnClickListenerC693200R0x() {
        this(300L);
    }

    public AbstractViewOnClickListenerC693200R0x(long j) {
        this.b = true;
        this.c = new ARunnableS352S0100000_16(this, 23);
        this.a = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (this.b) {
            this.b = false;
            TimonTransmit.android_view_View_postDelayed(view, this.c, this.a);
            LIZ(view);
        } else {
            if (!LIZIZ()) {
                return;
            }
            TimonTransmit.android_view_View_removeCallbacks(view, this.c);
            TimonTransmit.android_view_View_postDelayed(view, this.c, this.a);
        }
    }
}
