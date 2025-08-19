package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2312421FWr {
    public MotionEvent LIZ;
    public MotionEvent LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public boolean LJ;

    public final void LIZIZ() {
        MotionEvent motionEvent = this.LIZ;
        if (motionEvent != null) {
            Intrinsics.checkNotNull(motionEvent);
            motionEvent.recycle();
            this.LIZ = null;
        }
        MotionEvent motionEvent2 = this.LIZIZ;
        if (motionEvent2 != null) {
            Intrinsics.checkNotNull(motionEvent2);
            motionEvent2.recycle();
            this.LIZIZ = null;
        }
        this.LJ = false;
    }

    public AbstractC2312421FWr(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
    }

    public final void LIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction() & 255;
        if (!this.LJ) {
            C2312411FWq c2312411FWq = (C2312411FWq) this;
            if (action != 0) {
                if (action == 2) {
                    InterfaceC2312431FWs interfaceC2312431FWs = c2312411FWq.LJFF;
                    MotionEvent motionEvent = c2312411FWq.LIZ;
                    if (motionEvent != null) {
                        motionEvent.getX();
                    }
                    MotionEvent motionEvent2 = c2312411FWq.LIZ;
                    if (motionEvent2 != null) {
                        motionEvent2.getY();
                    }
                    interfaceC2312431FWs.LIZJ(c2312411FWq);
                    c2312411FWq.LJ = true;
                    return;
                }
                return;
            }
            c2312411FWq.LIZIZ();
            PointF pointF = c2312411FWq.LJIIIIZZ;
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            c2312411FWq.LIZ = MotionEvent.obtain(event);
            c2312411FWq.LIZLLL(event);
            return;
        }
        C2312411FWq c2312411FWq2 = (C2312411FWq) this;
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return;
                }
            } else {
                if (c2312411FWq2.LIZ == null) {
                    c2312411FWq2.LIZ = MotionEvent.obtain(event);
                }
                c2312411FWq2.LIZLLL(event);
                if (c2312411FWq2.LIZJ / c2312411FWq2.LIZLLL <= 0.67f) {
                    return;
                }
                event.getPointerCount();
                c2312411FWq2.LJFF.LIZIZ(c2312411FWq2);
                MotionEvent motionEvent3 = c2312411FWq2.LIZ;
                Intrinsics.checkNotNull(motionEvent3);
                motionEvent3.recycle();
                c2312411FWq2.LIZ = MotionEvent.obtain(event);
                return;
            }
        }
        c2312411FWq2.LJFF.LIZ(c2312411FWq2);
        c2312411FWq2.LIZIZ();
    }
}
