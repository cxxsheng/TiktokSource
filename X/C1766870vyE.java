package X;

import android.os.Bundle;
import com.bytedance.creativex.litecam.camera.LiteCamVECameraController;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766870vyE {
    @JvmStatic
    public static final boolean LIZ(LiteCamVECameraController cameraService) {
        Intrinsics.checkNotNullParameter(cameraService, "cameraService");
        int i = cameraService.LJIIIIZZ().getInt("device_support_wide_angle_mode", -1);
        C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraDeviceAbility isSupportWideAngle:");
        sb.append(i);
        c1761800vq3.logD(StringBuilderCache.release(sb));
        if (i == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(InterfaceC1765840vwZ interfaceC1765840vwZ) {
        Bundle bundleLJIIIIZZ;
        if (interfaceC1765840vwZ == null || (bundleLJIIIIZZ = interfaceC1765840vwZ.LJIIIIZZ()) == null) {
            return false;
        }
        boolean z = bundleLJIIIIZZ.getBoolean("device_should_use_shader_zoom", false);
        C1761800vq3 c1761800vq3 = C1761800vq3.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraDeviceAbility shouldUseShaderZoom:");
        sb.append(z);
        c1761800vq3.logD(StringBuilderCache.release(sb));
        return z;
    }
}
