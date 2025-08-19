package X;

import android.view.MotionEvent;
import com.ss.android.vesdk.VETouchPointer;

/* renamed from: X.0RiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC707570RiS extends AbstractC707580RiT implements Comparable<AbstractC707570RiS> {
    public boolean LIZLLL() {
        return false;
    }

    public void LJIIIZ(VETouchPointer vETouchPointer, int i, boolean z) {
    }

    public void LJIIJJI(VETouchPointer vETouchPointer, MotionEvent motionEvent, boolean z) {
    }

    @Override // X.C1FYZ
    public boolean onTouchEvent(MotionEvent motionEvent) {
        LJI(0, motionEvent);
        return false;
    }

    public boolean LJII(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2) {
            return true;
        }
        return false;
    }

    public int compareTo(Object obj) {
        return ((AbstractC707580RiT) obj).scene().LIZIZ - scene().LIZIZ;
    }

    public void LJIIIIZZ(MotionEvent motionEvent, int[] iArr) {
        LJFF(motionEvent, iArr);
    }

    @Override // X.C1FYZ
    public void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
        LJFF(motionEvent, iArr);
    }

    @Override // X.C1FYZ
    public void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
        LJFF(motionEvent, iArr);
    }

    @Override // X.C1FYZ
    public void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
        LJFF(motionEvent, iArr);
    }

    @Override // X.C1FYZ
    public void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
        LJFF(motionEvent, iArr);
    }

    public final void LJFF(MotionEvent motionEvent, int[] iArr) {
        if (!LIZLLL() || LJII(motionEvent)) {
            return;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setLocation(motionEvent.getX() + iArr[0], motionEvent.getY() + iArr[1]);
        LJI(1, motionEventObtain);
    }

    public final void LJI(int i, MotionEvent motionEvent) {
        boolean z;
        int i2;
        boolean z2;
        int action = motionEvent.getAction() & 255;
        int pointerCount = motionEvent.getPointerCount();
        if (pointerCount > i) {
            pointerCount -= i;
        }
        VETouchPointer vETouchPointer = new VETouchPointer();
        boolean z3 = true;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                vETouchPointer.setEvent(VETouchPointer.TouchEvent.ENDED);
                                LJ(vETouchPointer, motionEvent, (motionEvent.getAction() & 65280) >> 8);
                                if (i <= 0) {
                                    z3 = false;
                                }
                                LJIIJ(vETouchPointer, motionEvent, pointerCount, z3);
                                return;
                            }
                            return;
                        }
                        vETouchPointer.setEvent(VETouchPointer.TouchEvent.BEGAN);
                        LJ(vETouchPointer, motionEvent, (motionEvent.getAction() & 65280) >> 8);
                        if (i <= 0) {
                            z3 = false;
                        }
                        LJIIJ(vETouchPointer, motionEvent, pointerCount, z3);
                        return;
                    }
                    vETouchPointer.setEvent(VETouchPointer.TouchEvent.CANCELED);
                    LJ(vETouchPointer, motionEvent, 0);
                    if (i <= 0) {
                        z3 = false;
                    }
                    LJIIJ(vETouchPointer, motionEvent, pointerCount, z3);
                    return;
                }
                vETouchPointer.setEvent(VETouchPointer.TouchEvent.MOVED);
                if (LIZLLL()) {
                    if (i >= 0 && i < motionEvent.getPointerCount()) {
                        i2 = i;
                    } else {
                        i2 = 0;
                    }
                    while (i2 < motionEvent.getPointerCount()) {
                        LJ(vETouchPointer, motionEvent, i2);
                        if (i > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        LJIIIZ(vETouchPointer, pointerCount, z2);
                        i2++;
                    }
                    return;
                }
                for (int i3 = 0; i3 < pointerCount; i3++) {
                    LJ(vETouchPointer, motionEvent, i3);
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    LJIIJJI(vETouchPointer, motionEvent, z);
                }
                return;
            }
            vETouchPointer.setEvent(VETouchPointer.TouchEvent.ENDED);
            LJ(vETouchPointer, motionEvent, 0);
            if (i <= 0) {
                z3 = false;
            }
            LJIIJ(vETouchPointer, motionEvent, pointerCount, z3);
            return;
        }
        vETouchPointer.setEvent(VETouchPointer.TouchEvent.BEGAN);
        LJ(vETouchPointer, motionEvent, 0);
        if (i <= 0) {
            z3 = false;
        }
        LJIIJ(vETouchPointer, motionEvent, pointerCount, z3);
    }

    public final void LJ(VETouchPointer vETouchPointer, MotionEvent motionEvent, int i) {
        int pointerId = motionEvent.getPointerId(i);
        float x = motionEvent.getX(i);
        float y = motionEvent.getY(i);
        vETouchPointer.setForce(motionEvent.getPressure(i));
        vETouchPointer.setPointerId(pointerId);
        vETouchPointer.setX(x);
        vETouchPointer.setY(y);
        vETouchPointer.setMajorRadius(30.0f);
    }

    public final void LJIIJ(VETouchPointer vETouchPointer, MotionEvent motionEvent, int i, boolean z) {
        if (LIZLLL()) {
            LJIIIZ(vETouchPointer, i, z);
        } else {
            LJIIJJI(vETouchPointer, motionEvent, z);
        }
    }
}
