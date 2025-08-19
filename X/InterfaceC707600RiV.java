package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import kotlin.Deprecated;

@Deprecated(message = "will be delete, use GestureApiComponent.setDelegateGestureListener(GestureDelegateListener, int)\nthe advantage is support dynamic config priority and gesture")
/* renamed from: X.0RiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC707600RiV {
    boolean LIZIZ();

    void LIZJ();

    boolean LJ();

    boolean LJFF(MotionEvent motionEvent);

    boolean LJI(float f);

    boolean S0(float f, float f2);

    boolean onScale(ScaleGestureDetector scaleGestureDetector);

    boolean setExposureSeekBarProgress(float f);

    boolean switchFrontRearCamera();
}
