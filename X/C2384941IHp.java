package X;

import android.content.Context;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384941IHp extends AbstractC2384891IHk {
    public final InterfaceC2385011IHw LJIILIIL;
    public boolean LJIILJJIL;

    @Override // X.AbstractC2384951IHq
    public final void LIZ() {
        super.LIZ();
        this.LJIILJJIL = false;
    }

    @Override // X.AbstractC2384891IHk, X.AbstractC2384951IHq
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
        int i = 0;
        while (i < pointerCount) {
            int i2 = i + 1;
            if (actionIndex != i) {
                curr.getX(i);
                curr.getY(i);
            }
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2384941IHp(Context context, C2384921IHn mListener) {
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
        Intrinsics.checkNotNull(motionEvent);
        motionEvent.recycle();
        this.LIZLLL = MotionEvent.obtain(event);
    }
}
