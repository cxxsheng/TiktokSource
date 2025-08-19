package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ReU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705110ReU implements InterfaceC704510RdW {
    public static final C705110ReU LIZ = new C705110ReU();

    @JvmStatic
    public static final boolean LIZIZ(ICameraController cameraService) {
        Intrinsics.checkNotNullParameter(cameraService, "cameraService");
        int i = cameraService.LJIIIIZZ().getInt("device_support_wide_angle_mode", -1);
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraDeviceAbility isSupportWideAngle:");
        sb.append(i);
        c705580RfF.logD(StringBuilderCache.release(sb));
        if (i == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(ICameraController iCameraController) {
        Bundle bundleLJIIIIZZ;
        if (iCameraController == null || (bundleLJIIIIZZ = iCameraController.LJIIIIZZ()) == null) {
            return false;
        }
        boolean z = bundleLJIIIIZZ.getBoolean("device_should_use_shader_zoom", false);
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraDeviceAbility shouldUseShaderZoom:");
        sb.append(z);
        c705580RfF.logD(StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.InterfaceC704510RdW
    public final boolean LIZ(Context context, ICameraController cameraService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraService, "cameraService");
        int i = cameraService.LJIIIIZZ().getInt("device_support_antishake_mode", -1);
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraDeviceAbility isSupportAntiShake:");
        sb.append(i);
        c705580RfF.logD(StringBuilderCache.release(sb));
        if (i == 1) {
            return true;
        }
        return false;
    }
}
