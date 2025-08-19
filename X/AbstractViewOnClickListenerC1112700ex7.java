package X;

import Y.ARunnableS361S0100000_25;
import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ex7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractViewOnClickListenerC1112700ex7 implements View.OnClickListener {
    public static boolean e = true;
    public boolean c = true;
    public final ARunnableS361S0100000_25 d = new ARunnableS361S0100000_25(this, 24);
    public final int a = 300;
    public final boolean b = true;

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) {
        boolean z;
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        boolean z2 = this.b;
        if (z2) {
            z = e;
        } else {
            z = this.c;
        }
        if (z) {
            if (z2) {
                e = false;
            } else {
                this.c = false;
            }
            TimonTransmit.android_view_View_postDelayed(v, this.d, this.a);
            ((C1112690ex6) this).f.invoke();
        }
    }
}
