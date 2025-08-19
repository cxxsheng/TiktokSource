package X;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0w20, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public interface InterfaceC1769210w20 {
    public static final MeteringRectangle[] LIZ = {new MeteringRectangle(0, 0, 0, 0, 0)};

    void LIZ(CaptureRequest.Builder builder);

    CameraCaptureSession.CaptureCallback LIZIZ(boolean z);

    CameraCaptureSession.CaptureCallback LIZJ(CaptureRequest.Builder builder, AtomicBoolean atomicBoolean, boolean z);

    int LJIIIIZZ();
}
