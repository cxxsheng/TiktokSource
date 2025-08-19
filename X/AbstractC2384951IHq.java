package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2384951IHq {
    public final Context LIZ;
    public boolean LIZIZ;
    public MotionEvent LIZJ;
    public MotionEvent LIZLLL;
    public MotionEvent LJ;
    public float LJFF;
    public float LJI;
    public final int LJII;

    public void LIZ() {
        MotionEvent motionEvent = this.LIZJ;
        if (motionEvent != null) {
            Intrinsics.checkNotNull(motionEvent);
            motionEvent.recycle();
            this.LIZJ = null;
        }
        MotionEvent motionEvent2 = this.LIZLLL;
        if (motionEvent2 != null) {
            Intrinsics.checkNotNull(motionEvent2);
            motionEvent2.recycle();
            this.LIZLLL = null;
        }
        MotionEvent motionEvent3 = this.LJ;
        if (motionEvent3 != null) {
            Intrinsics.checkNotNull(motionEvent3);
            motionEvent3.recycle();
            this.LJ = null;
        }
        this.LIZIZ = false;
    }

    public AbstractC2384951IHq(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mContext;
        this.LJII = ViewConfiguration.get(mContext).getScaledTouchSlop();
    }

    public void LIZIZ(MotionEvent curr) {
        Intrinsics.checkNotNullParameter(curr, "curr");
        MotionEvent motionEvent = this.LIZLLL;
        MotionEvent motionEvent2 = this.LJ;
        if (motionEvent2 != null) {
            Intrinsics.checkNotNull(motionEvent2);
            motionEvent2.recycle();
            this.LJ = null;
        }
        this.LJ = MotionEvent.obtain(curr);
        curr.getEventTime();
        Intrinsics.checkNotNull(motionEvent);
        motionEvent.getEventTime();
        this.LJFF = curr.getPressure(curr.getActionIndex());
        this.LJI = motionEvent.getPressure(motionEvent.getActionIndex());
    }
}
