package X;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0mIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractViewOnClickListenerC1395280mIt implements View.OnClickListener {
    public static boolean e = true;
    public final int a;
    public final boolean b;
    public boolean c;
    public final RunnableC1395290mIu d;

    public AbstractViewOnClickListenerC1395280mIt() {
        this(0, 3);
    }

    public AbstractViewOnClickListenerC1395280mIt(int i) {
        this(600, 2);
    }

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

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AbstractViewOnClickListenerC1395280mIt(int i, int i2) {
        boolean z;
        i = (i2 & 1) != 0 ? 300 : i;
        if ((i2 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(i, z);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0mIu] */
    public AbstractViewOnClickListenerC1395280mIt(int i, boolean z) {
        this.c = true;
        this.d = new Runnable() { // from class: X.0mIu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractViewOnClickListenerC1395280mIt abstractViewOnClickListenerC1395280mIt = this.a;
                if (abstractViewOnClickListenerC1395280mIt.b) {
                    AbstractViewOnClickListenerC1395280mIt.e = true;
                } else {
                    abstractViewOnClickListenerC1395280mIt.c = true;
                }
            }
        };
        this.a = i;
        this.b = z;
    }
}
