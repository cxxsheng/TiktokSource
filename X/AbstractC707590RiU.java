package X;

import android.view.MotionEvent;
import com.ss.android.vesdk.VETouchPointer;

/* renamed from: X.0RiU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC707590RiU extends AbstractC732600Shj {
    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public void onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        int pointerCount = motionEvent.getPointerCount();
        VETouchPointer vETouchPointer = new VETouchPointer();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                vETouchPointer.setEvent(VETouchPointer.TouchEvent.ENDED);
                                LIZ(vETouchPointer, motionEvent, (motionEvent.getAction() & 65280) >> 8);
                                return;
                            }
                            return;
                        }
                        vETouchPointer.setEvent(VETouchPointer.TouchEvent.BEGAN);
                        LIZ(vETouchPointer, motionEvent, (motionEvent.getAction() & 65280) >> 8);
                        return;
                    }
                    vETouchPointer.setEvent(VETouchPointer.TouchEvent.CANCELED);
                    LIZ(vETouchPointer, motionEvent, 0);
                    return;
                }
                vETouchPointer.setEvent(VETouchPointer.TouchEvent.MOVED);
                for (int i = 0; i < pointerCount; i++) {
                    LIZ(vETouchPointer, motionEvent, i);
                }
                return;
            }
            vETouchPointer.setEvent(VETouchPointer.TouchEvent.ENDED);
            LIZ(vETouchPointer, motionEvent, 0);
            return;
        }
        vETouchPointer.setEvent(VETouchPointer.TouchEvent.BEGAN);
        LIZ(vETouchPointer, motionEvent, 0);
    }

    public final void LIZ(VETouchPointer vETouchPointer, MotionEvent motionEvent, int i) {
        int pointerId = motionEvent.getPointerId(i);
        float x = motionEvent.getX(i);
        float y = motionEvent.getY(i);
        vETouchPointer.setForce(motionEvent.getPressure(i));
        vETouchPointer.setPointerId(pointerId);
        vETouchPointer.setX(x);
        vETouchPointer.setY(y);
        vETouchPointer.setMajorRadius(30.0f);
    }
}
