package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractViewOnClickListenerC1378590lry implements View.OnClickListener {
    public static boolean e = true;
    public boolean c = true;
    public final RunnableC1378600lrz d = new Runnable() { // from class: X.0lrz
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            AbstractViewOnClickListenerC1378590lry abstractViewOnClickListenerC1378590lry = this.a;
            if (abstractViewOnClickListenerC1378590lry.b) {
                AbstractViewOnClickListenerC1378590lry.e = true;
            } else {
                abstractViewOnClickListenerC1378590lry.c = true;
            }
        }
    };
    public final int a = 300;
    public final boolean b = true;

    public abstract void LIZ(View view);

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
            LIZ(v);
        }
    }
}
