package X;

import Y.ARunnableS145S0000000_3;
import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import t.TimonTransmit;

/* renamed from: X.07HT, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C07HT implements View.OnClickListener {
    public static boolean b = true;
    public static final ARunnableS145S0000000_3 c = new ARunnableS145S0000000_3(2);
    public final long a = 500;

    public abstract void LIZ();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (b) {
            b = false;
            TimonTransmit.android_view_View_postDelayed(view, c, this.a);
            LIZ();
        }
    }
}
