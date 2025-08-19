package X;

import android.hardware.Camera;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.camera.Camera1Entry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.push.BuildConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837240Wm7 {
    public static void LIZ(Camera camera) {
        if (HeliosOptimize.shouldSkip(100101, camera)) {
            camera.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100101, camera, objArr)) {
            camera.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(14363647);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, "void", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
        } else {
            camera.release();
            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera, objArr, null, extraInfo, true);
        }
    }

    @JvmStatic
    public static final void LIZJ(Camera camera, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(camera, "camera");
        try {
            if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
                Camera1Entry.Companion.release(camera, tokenCert);
            } else {
                LIZ(camera);
            }
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.bp.cam38", "rel", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            ALogger.e("CameraUtils", e);
        }
    }

    @JvmStatic
    public static final Camera LIZIZ(int i, TokenCert tokenCert) {
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            return Camera1Entry.Companion.open(i, tokenCert);
        }
        if (!HeliosOptimize.shouldSkip(100100, Camera.class)) {
            Object[] objArr = {Integer.valueOf(i)};
            if (!HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/hardware/Camera;");
                extraInfo.setHashTokenValue(2047201973);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, "android.hardware.Camera", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (Camera) resultPreInvoke.getReturnValue();
                }
                Camera cameraOpen = Camera.open(i);
                heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, cameraOpen, extraInfo, true);
                return cameraOpen;
            }
        }
        return Camera.open(i);
    }
}
