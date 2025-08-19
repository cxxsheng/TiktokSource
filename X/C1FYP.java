package X;

import android.content.Context;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYP, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FYP extends C1FYQ {
    public final C1FYR LJIIL;
    public boolean LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;

    @Override // X.C1FYL
    public final void LIZLLL() {
        super.LIZLLL();
        this.LJIILIIL = false;
    }

    public final float LJI() {
        return (float) (Math.atan2(this.LJIIIIZZ, this.LJII) - Math.atan2(this.LJIIJ, this.LJIIIZ));
    }

    @Override // X.C1FYQ, X.C1FYL
    public final void LJ(MotionEvent curr) {
        int actionIndex;
        Intrinsics.checkNotNullParameter(curr, "curr");
        super.LJ(curr);
        int pointerCount = curr.getPointerCount();
        if ((curr.getAction() & 255) == 6) {
            actionIndex = curr.getActionIndex();
        } else {
            actionIndex = -1;
        }
        float x = 0.0f;
        float y = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            if (actionIndex != i) {
                x += curr.getX(i);
                y += curr.getY(i);
            }
        }
        float f = pointerCount;
        this.LJIILJJIL = x / f;
        this.LJIILL = y / f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FYP(Context context, C1FYS mListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LJIIL = mListener;
    }

    @Override // X.C1FYL
    public final void LIZIZ(int i, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 2) {
            if (i == 5) {
                LIZLLL();
                this.LIZIZ = MotionEvent.obtain(event);
                LJ(event);
                boolean zLJFF = LJFF(event);
                this.LJIILIIL = zLJFF;
                if (!zLJFF) {
                    this.LJIIL.LIZJ(this);
                    this.LJFF = true;
                    return;
                }
                return;
            }
            return;
        }
        if (!this.LJIILIIL) {
            return;
        }
        boolean zLJFF2 = LJFF(event);
        this.LJIILIIL = zLJFF2;
        if (zLJFF2) {
            return;
        }
        this.LJIIL.LIZJ(this);
        this.LJFF = true;
    }

    @Override // X.C1FYL
    public final void LIZ(int i, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 2) {
            if (i != 3) {
                if (i == 6) {
                    LJ(event);
                    if (!this.LJIILIIL) {
                        this.LJIIL.LIZ(this);
                    }
                    LIZLLL();
                    return;
                }
                return;
            }
            if (!this.LJIILIIL) {
                this.LJIIL.LIZ(this);
            }
            LIZLLL();
            return;
        }
        LJ(event);
        if (this.LIZLLL / this.LJ <= 0.67f || !this.LJIIL.LIZIZ(this)) {
            return;
        }
        MotionEvent motionEvent = this.LIZIZ;
        Intrinsics.checkNotNull(motionEvent);
        motionEvent.recycle();
        this.LIZIZ = MotionEvent.obtain(event);
    }
}
