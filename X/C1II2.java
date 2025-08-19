package X;

import android.content.Context;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1II2, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1II2 extends C1II1 {
    public final C1II8 LJIILIIL;
    public boolean LJIILJJIL;

    @Override // X.C1II3
    public final void LIZ() {
        super.LIZ();
        this.LJIILJJIL = false;
    }

    @Override // X.C1II1, X.C1II3
    public final void LIZIZ(MotionEvent curr) {
        int actionIndex;
        Intrinsics.checkNotNullParameter(curr, "curr");
        super.LIZIZ(curr);
        int pointerCount = curr.getPointerCount();
        if ((curr.getAction() & 255) == 6) {
            actionIndex = curr.getActionIndex();
        } else {
            actionIndex = -1;
        }
        for (int i = 0; i < pointerCount; i++) {
            if (actionIndex != i) {
                curr.getX(i);
                curr.getY(i);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1II2(Context context, C1II4 mListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LJIILIIL = mListener;
    }

    public final void LJ(int i, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 2) {
            if (i == 5) {
                LIZ();
                this.LIZLLL = MotionEvent.obtain(event);
                LIZIZ(event);
                boolean zLIZJ = LIZJ(event);
                this.LJIILJJIL = zLIZJ;
                if (!zLIZJ) {
                    this.LIZIZ = this.LJIILIIL.LIZIZ(this);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.LJIILJJIL) {
            return;
        }
        boolean zLIZJ2 = LIZJ(event);
        this.LJIILJJIL = zLIZJ2;
        if (zLIZJ2) {
            return;
        }
        this.LIZIZ = this.LJIILIIL.LIZIZ(this);
    }

    public final void LIZLLL(int i, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 2) {
            if (i != 3) {
                if (i == 6) {
                    LIZIZ(event);
                    if (!this.LJIILJJIL) {
                        this.LJIILIIL.LIZJ(this);
                    }
                    LIZ();
                    return;
                }
                return;
            }
            if (!this.LJIILJJIL) {
                this.LJIILIIL.LIZJ(this);
            }
            LIZ();
            return;
        }
        LIZIZ(event);
        if (this.LJFF / this.LJI <= 0.67f || !this.LJIILIIL.LIZ(this)) {
            return;
        }
        MotionEvent motionEvent = this.LIZLLL;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.LIZLLL = MotionEvent.obtain(event);
    }
}
