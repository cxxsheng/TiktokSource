package X;

import android.graphics.Bitmap;
import com.bytedance.bpea.basics.Cert;
import io.reactivex.Observable;

/* renamed from: X.0Rd6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC704250Rd6 {
    int LIZJ(boolean z);

    void attachFirstOpenCameraListeners(boolean z);

    void cameraScaleEnd();

    void clearZoom();

    void closeCamera(Cert cert, boolean z);

    InterfaceC704500RdV generateFirstOpenCameraListener();

    int getCameraType();

    boolean isCameraFacingFront();

    void openCamera(Cert cert, boolean z);

    void releaseCamera(Cert cert, boolean z, boolean z2);

    boolean scaleCamera(float f, float f2);

    void scaleCameraByRatio(float f);

    void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS);

    void setDragEnable(boolean z);

    Observable<Bitmap> shotScreenAndBlur(int i, int i2);

    int switchCamera(Cert cert, String str, boolean z);

    void switchCameraFacing();

    void switchCameraOnlyStoreFacing();

    void switchWideMode(Cert cert, boolean z);
}
