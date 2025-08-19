package X;

import android.hardware.Camera;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.push.BuildConfig;

/* renamed from: X.0w1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769020w1h {
    public static void LIZ(Object obj, final Camera camera) {
        C1766350vxO.LIZLLL("TECamera1PolicyAdapter", "check privacy, Camera close");
        C1764250vu0.LIZ().getClass();
        try {
            VEPrivacyCertCheckEntry.Camera.close((Cert) obj, new VEPrivacyCertCheckEntry.ApiInvoker() { // from class: X.0OdY
                @Override // com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry.ApiInvoker
                public final Object invoke() {
                    Camera camera2 = camera;
                    if (!HeliosOptimize.shouldSkip(100101, camera2)) {
                        Object[] objArr = new Object[0];
                        if (!HeliosOptimize.shouldSkip(100101, camera2, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                            extraInfo.setHashTokenValue(1522283514);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera2, objArr, "void", extraInfo);
                            if (resultPreInvoke.isIntercept()) {
                                heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                return null;
                            }
                            camera2.release();
                            heliosApiHook.postInvoke(100101, "android/hardware/Camera", BuildConfig.BUILD_TYPE, camera2, objArr, null, extraInfo, true);
                            return null;
                        }
                    }
                    camera2.release();
                    return null;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.tec4", "clocam", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static Camera LIZIZ(final int i, Object obj) {
        C1766350vxO.LIZLLL("TECamera1PolicyAdapter", "check privacy, Camera open");
        C1764250vu0.LIZ().getClass();
        try {
            return (Camera) VEPrivacyCertCheckEntry.Camera.open((Cert) obj, new VEPrivacyCertCheckEntry.ApiInvoker<Camera>() { // from class: X.0Wm6
                /* JADX WARN: Type inference failed for: r10v4, types: [android.hardware.Camera, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r10v9, types: [android.hardware.Camera, java.lang.Object] */
                @Override // com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry.ApiInvoker
                public final Camera invoke() {
                    int i2 = i;
                    if (i2 >= 0) {
                        if (!HeliosOptimize.shouldSkip(100100, Camera.class)) {
                            Object[] objArr = {Integer.valueOf(i2)};
                            if (!HeliosOptimize.shouldSkip(100100, Camera.class, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/hardware/Camera;");
                                extraInfo.setHashTokenValue(1427731611);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, "android.hardware.Camera", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    return resultPreInvoke.getReturnValue();
                                }
                                Camera cameraOpen = Camera.open(i2);
                                heliosApiHook.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr, cameraOpen, extraInfo, true);
                                return cameraOpen;
                            }
                        }
                        return Camera.open(i2);
                    }
                    if (!HeliosOptimize.shouldSkip(100100, Camera.class)) {
                        Object[] objArr2 = new Object[0];
                        if (!HeliosOptimize.shouldSkip(100100, Camera.class, objArr2)) {
                            HeliosApiHook heliosApiHook2 = new HeliosApiHook();
                            ExtraInfo extraInfo2 = new ExtraInfo(false, "()Landroid/hardware/Camera;");
                            extraInfo2.setHashTokenValue(1427731611);
                            extraInfo2.psm = 0;
                            Result resultPreInvoke2 = heliosApiHook2.preInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr2, "android.hardware.Camera", extraInfo2);
                            if (resultPreInvoke2.isIntercept()) {
                                heliosApiHook2.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr2, resultPreInvoke2.getReturnValue(), extraInfo2, false);
                                return resultPreInvoke2.getReturnValue();
                            }
                            Camera cameraOpen2 = Camera.open();
                            heliosApiHook2.postInvoke(100100, "android/hardware/Camera", "open", Camera.class, objArr2, cameraOpen2, extraInfo2, true);
                            return cameraOpen2;
                        }
                    }
                    return Camera.open();
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.tec4", "opcam", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LIZJ("TECamera1PolicyAdapter", "Exception occur:", e);
            return null;
        }
    }
}
