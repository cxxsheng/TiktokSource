package X;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.TopTabLongClickDurationExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BPV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BPV implements InterfaceC1313410kAq {
    public C1BPY LIZ;
    public float LIZIZ;
    public float LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final C1BPW LJII;

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1BPW] */
    public C1BPV(FragmentActivity context) {
        int longPressTimeout;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJFF = ViewConfiguration.get(context).getScaledTouchSlop();
        Lazy lazy = TopTabLongClickDurationExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            longPressTimeout = ((Number) lazy.getValue()).intValue();
        } else {
            longPressTimeout = ViewConfiguration.getLongPressTimeout();
        }
        this.LJI = longPressTimeout;
        this.LJII = new Runnable() { // from class: X.1BPW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1BPV c1bpv = this.a;
                if (!c1bpv.LJ) {
                    c1bpv.LIZLLL = true;
                    c1bpv.LJ = true;
                    C1BPY c1bpy = c1bpv.LIZ;
                    if (c1bpy != null) {
                        c1bpy.LJJIZ();
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1313410kAq
    public final boolean LIZIZ(MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.LIZIZ = motionEvent.getX();
                this.LIZJ = motionEvent.getY();
                this.LJ = false;
                this.LIZLLL = false;
                ThreadUtils.LIZJ(this.LJI, this.LJII);
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    if (!this.LJ) {
                        if (Math.abs(motionEvent.getX() - this.LIZIZ) > this.LJFF || Math.abs(motionEvent.getY() - this.LIZJ) > this.LJFF) {
                            this.LIZLLL = false;
                            this.LJ = true;
                            return false;
                        }
                    } else if (this.LIZLLL) {
                        return true;
                    }
                } else if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                    this.LJ = true;
                    if (this.LIZLLL) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1313410kAq
    public final void LIZ(MotionEvent motionEvent, boolean z) {
        if (motionEvent != null && motionEvent.getAction() == 0 && !z) {
            this.LJ = true;
            this.LIZLLL = false;
        }
    }
}
