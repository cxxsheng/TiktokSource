package X;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEConfigCenter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0w1U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768890w1U {
    public static final Map<String, Object> LIZ = new HashMap();
    public static boolean LIZIZ = false;
    public static boolean LIZJ = false;
    public static boolean LIZLLL = false;
    public static CameraManager LJ = null;

    public static synchronized void LJFF(Context context) {
        if (!LIZJ) {
            LIZJ = true;
        }
    }

    public static synchronized String[] LIZIZ(CameraManager cameraManager) {
        String[] cameraIdList;
        Map<String, Object> map = LIZ;
        if (((HashMap) map).containsKey("CAMERA_2_LIST")) {
            cameraIdList = (String[]) ((HashMap) map).get("CAMERA_2_LIST");
        } else {
            cameraIdList = cameraManager.getCameraIdList();
            if (cameraIdList != null) {
                ((HashMap) map).put("CAMERA_2_LIST", cameraIdList);
            }
        }
        return cameraIdList;
    }

    public static synchronized void LJI(Context context) {
        CameraManager cameraManager;
        if (!LIZIZ) {
            try {
                if (VEConfigCenter.getInstance().getValue("veabtest_cache_camera_manager", false).booleanValue()) {
                    if (LJ == null) {
                        LJ = (CameraManager) context.getSystemService("camera");
                    }
                    cameraManager = LJ;
                } else {
                    cameraManager = (CameraManager) context.getSystemService("camera");
                }
                String[] strArrLIZIZ = LIZIZ(cameraManager);
                if (strArrLIZIZ != null) {
                    for (String str : strArrLIZIZ) {
                        LIZJ(LIZ(cameraManager, str), str);
                    }
                    LIZLLL(strArrLIZIZ, cameraManager);
                }
                LIZIZ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraProp", "preloadCamera2", "java/lang/Exception", ProfileManager.VERSION);
                C1766350vxO.LIZJ("TECameraProb", "preloadCamera2 failed.", e);
            }
        }
    }

    public static synchronized CameraCharacteristics LIZ(CameraManager cameraManager, String str) {
        CameraCharacteristics cameraCharacteristics;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CAMERA_2_CHARACTERISTICS");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, Object> map = LIZ;
        if (((HashMap) map).containsKey(strRelease)) {
            cameraCharacteristics = (CameraCharacteristics) ((HashMap) map).get(strRelease);
        } else {
            cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
            ((HashMap) map).put(strRelease, cameraCharacteristics);
        }
        return cameraCharacteristics;
    }

    public static synchronized String LIZLLL(String[] strArr, CameraManager cameraManager) {
        String strLJ;
        Map<String, Object> map = LIZ;
        if (((HashMap) map).containsKey("CAMERA_2_WIDE_ID")) {
            strLJ = (String) ((HashMap) map).get("CAMERA_2_WIDE_ID");
        } else {
            strLJ = LJ(strArr, cameraManager);
            ((HashMap) map).put("CAMERA_2_WIDE_ID", strLJ);
        }
        return strLJ;
    }

    public static synchronized StreamConfigurationMap LIZJ(CameraCharacteristics cameraCharacteristics, String str) {
        StreamConfigurationMap streamConfigurationMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CAMERA_2_STREAM_CONFIGURATION_MAP");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, Object> map = LIZ;
        if (((HashMap) map).containsKey(strRelease)) {
            streamConfigurationMap = (StreamConfigurationMap) ((HashMap) map).get(strRelease);
        } else {
            try {
                streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                try {
                    ((HashMap) map).put(strRelease, streamConfigurationMap);
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.s.a.ttv2.TECameraProp", "getStreamConfigurationMap", "java/lang/Throwable", ProfileManager.VERSION);
                    C1766350vxO.LIZJ("TECameraProb", "getStreamConfigurationMap wrror: ", th);
                    return streamConfigurationMap;
                }
            } catch (Throwable th2) {
                th = th2;
                streamConfigurationMap = null;
            }
        }
        return streamConfigurationMap;
    }

    public static String LJ(String[] strArr, CameraManager cameraManager) {
        float[] fArr;
        String str = "0";
        try {
            float f = Float.MAX_VALUE;
            for (String str2 : strArr) {
                CameraCharacteristics cameraCharacteristicsLIZ = LIZ(cameraManager, str2);
                Integer num = (Integer) cameraCharacteristicsLIZ.get(CameraCharacteristics.LENS_FACING);
                if ((num == null || num.intValue() != 0) && (fArr = (float[]) cameraCharacteristicsLIZ.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS)) != null && fArr.length > 0) {
                    float f2 = fArr[0];
                    if (f2 != -1.0f && f2 <= f) {
                        str = str2;
                        f = f2;
                    }
                }
            }
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ttv2.TECameraProp", "getWideAngleIDInternal", "java/lang/Throwable", ProfileManager.VERSION);
            C1766350vxO.LIZJ("TECameraProb", "exception occurs when getWideAngleID: ", th);
            return str;
        }
    }

    public static synchronized void LJII(int i, Context context) {
        if (!LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadVendorCamera, cameraType = ");
            sb.append(i);
            C1766350vxO.LIZLLL("TECameraProb", StringBuilderCache.release(sb));
            if (i == 8 && Build.VERSION.SDK_INT >= 28) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ttvecamera.xmv2.MiSDKSingleton").getMethod("getInstance", Context.class), null, new Object[]{context});
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraProp", "preloadVendorCamera", "java/lang/Exception", ProfileManager.VERSION);
                    C1766350vxO.LJFF("TECameraProb", "preloadXiaomiCamera failed.", e);
                }
                LIZLLL = true;
                return;
            }
            LIZLLL = true;
            return;
        }
    }
}
