package X;

import android.content.Context;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYL, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FYL {
    public final Context LIZ;
    public MotionEvent LIZIZ;
    public MotionEvent LIZJ;
    public float LIZLLL;
    public float LJ;
    public boolean LJFF;

    public abstract void LIZ(int i, MotionEvent motionEvent);

    public abstract void LIZIZ(int i, MotionEvent motionEvent);

    public void LIZLLL() {
        MotionEvent motionEvent = this.LIZIZ;
        if (motionEvent != null) {
            Intrinsics.checkNotNull(motionEvent);
            motionEvent.recycle();
            this.LIZIZ = null;
        }
        MotionEvent motionEvent2 = this.LIZJ;
        if (motionEvent2 != null) {
            Intrinsics.checkNotNull(motionEvent2);
            motionEvent2.recycle();
            this.LIZJ = null;
        }
        this.LJFF = false;
    }

    public C1FYL(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mContext;
    }

    public final void LIZJ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction() & 255;
        if (!this.LJFF) {
            LIZIZ(action, event);
        } else {
            LIZ(action, event);
        }
    }

    public void LJ(MotionEvent curr) {
        Intrinsics.checkNotNullParameter(curr, "curr");
        MotionEvent motionEvent = this.LIZIZ;
        MotionEvent motionEvent2 = this.LIZJ;
        if (motionEvent2 != null) {
            Intrinsics.checkNotNull(motionEvent2);
            motionEvent2.recycle();
            this.LIZJ = null;
        }
        this.LIZJ = MotionEvent.obtain(curr);
        curr.getEventTime();
        Intrinsics.checkNotNull(motionEvent);
        motionEvent.getEventTime();
        this.LIZLLL = curr.getPressure(curr.getActionIndex());
        this.LJ = motionEvent.getPressure(motionEvent.getActionIndex());
    }
}
