package X;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Range;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.068X, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C068X {
    public static final C068W LIZ = new C068W(0);

    @JvmStatic
    public static final boolean LJ() {
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Integer num = (Integer) C289870BHq.LIZIZ(pluginProperty);
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Integer num = (Integer) C289870BHq.LIZIZ(pluginProperty);
        Intrinsics.checkNotNull(num);
        C068V c068vLIZLLL = LIZLLL(num.intValue());
        if (c068vLIZLLL != null && c068vLIZLLL.LIZ > 1.0f) {
            return true;
        }
        return false;
    }

    public static C068V LIZLLL(int i) {
        C068W c068w = LIZ;
        if (c068w.LIZ == null && c068w.LIZIZ == null) {
            LIZIZ(0);
            LIZIZ(1);
        }
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return c068w.LIZ;
        }
        return c068w.LIZIZ;
    }

    public static void LIZIZ(int i) throws CameraAccessException {
        float fFloatValue;
        float fFloatValue2;
        int i2 = Build.VERSION.SDK_INT;
        Object systemService = C442650HHg.LIZ().getApplicationContext().getSystemService("camera");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        try {
            CameraCharacteristics cameraCharacteristics = ((CameraManager) systemService).getCameraCharacteristics(String.valueOf(i));
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            C068W c068w = LIZ;
            if (i2 >= 30) {
                Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
                if (range == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isFront:");
                sb.append(num);
                sb.append(",range:");
                sb.append(range.getLower());
                sb.append("---");
                sb.append(range.getUpper());
                ALogger.i("CameraZoomManager", StringBuilderCache.release(sb));
                if (num != null && num.intValue() == 0) {
                    Object upper = range.getUpper();
                    Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
                    float fFloatValue3 = ((Number) upper).floatValue();
                    Object lower = range.getLower();
                    Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
                    c068w.LIZ = new C068V(fFloatValue3, ((Number) lower).floatValue());
                    return;
                }
                Object upper2 = range.getUpper();
                Intrinsics.checkNotNullExpressionValue(upper2, "getUpper(...)");
                float fFloatValue4 = ((Number) upper2).floatValue();
                Object lower2 = range.getLower();
                Intrinsics.checkNotNullExpressionValue(lower2, "getLower(...)");
                c068w.LIZIZ = new C068V(fFloatValue4, ((Number) lower2).floatValue());
                return;
            }
            Float f = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isFront:");
            sb2.append(num);
            sb2.append(",range:");
            sb2.append(f);
            ALogger.i("CameraZoomManager", StringBuilderCache.release(sb2));
            if (num != null && num.intValue() == 0) {
                if (f != null) {
                    fFloatValue2 = f.floatValue();
                } else {
                    fFloatValue2 = 1.0f;
                }
                c068w.LIZ = new C068V(fFloatValue2, 1.0f);
                return;
            }
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            c068w.LIZIZ = new C068V(fFloatValue, 1.0f);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.api.mo.cam44", "gcamzoran", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void LJFF(C062K currentRatioEntry, float f) {
        Intrinsics.checkNotNullParameter(currentRatioEntry, "currentRatioEntry");
        boolean zLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set ratio:");
        sb.append(f);
        ALogger.i("CameraZoomManager", StringBuilderCache.release(sb));
        if (zLJ) {
            currentRatioEntry.LIZ = f;
        } else {
            currentRatioEntry.LIZIZ = f;
        }
        currentRatioEntry.LIZJ = f;
    }

    @JvmStatic
    public static final void LIZJ(C062K currentRatioEntry, float f) {
        float f2;
        Intrinsics.checkNotNullParameter(currentRatioEntry, "currentRatioEntry");
        boolean zLJ = LJ();
        if (zLJ) {
            f2 = currentRatioEntry.LIZ;
        } else {
            f2 = currentRatioEntry.LIZIZ;
        }
        float f3 = f2 + f;
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Integer num = (Integer) C289870BHq.LIZIZ(pluginProperty);
        Intrinsics.checkNotNull(num);
        C068V c068vLIZLLL = LIZLLL(num.intValue());
        if (c068vLIZLLL != null) {
            float f4 = c068vLIZLLL.LIZ;
            if (f3 >= f4) {
                f3 = f4;
            } else {
                float f5 = c068vLIZLLL.LIZIZ;
                if (f3 <= f5) {
                    f3 = f5;
                }
            }
        } else {
            f3 = 1.0f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentRatio:");
        sb.append(f3);
        ALogger.i("CameraZoomManager", StringBuilderCache.release(sb));
        if (zLJ) {
            currentRatioEntry.LIZ = f3;
        } else {
            currentRatioEntry.LIZIZ = f3;
        }
        currentRatioEntry.LIZJ = f3;
    }
}
