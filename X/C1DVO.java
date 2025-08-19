package X;

import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1DVO, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1DVO implements View.OnClickListener {
    public static boolean c = true;
    public final long a = 300;
    public final C1DVP b = C1DVP.a;

    public abstract void LIZ(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) {
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        if (c) {
            c = false;
            TimonTransmit.android_view_View_postDelayed(v, this.b, this.a);
            LIZ(v);
        }
    }
}
