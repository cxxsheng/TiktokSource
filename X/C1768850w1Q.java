package X;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Range;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.vesdk.VEConfigCenter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0w1Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1768850w1Q {
    public final Context LIZ;

    public boolean LJIIIZ() {
        return !LJ().equals("0");
    }

    public String LJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CameraManager cameraManager = (CameraManager) this.LIZ.getSystemService("camera");
        try {
            String strLJFF = LJFF(cameraManager.getCameraIdList(), cameraManager);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getWideAngleID, wideAngleId = ");
            sb.append(strLJFF);
            sb.append(", cost time = ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1766350vxO.LIZLLL("TECameraHardware2Proxy", StringBuilderCache.release(sb));
            return strLJFF;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ttv2.har6.TECameraHardware2Proxy", "getWideAngleID", "java/lang/Throwable", ProfileManager.VERSION);
            C1766350vxO.LIZJ("TECameraHardware2Proxy", "exception occurs when getWideAngleID", th);
            return "0";
        }
    }

    public C1768850w1Q(Context context) {
        this.LIZ = context;
    }

    public static Range LJI(CameraCharacteristics cameraCharacteristics) {
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
                if (range != null) {
                    return range;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.har6.TECameraHardware2Proxy", "getZoomValueRange", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LJFF("TECameraHardware2Proxy", "getZoomValueRange catch exception: ", e);
        }
        return new Range(Float.valueOf(0.0f), (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM));
    }

    public static boolean LJIIIIZZ(CameraCharacteristics cameraCharacteristics) {
        int i;
        int[] iArr;
        if (cameraCharacteristics != null && (iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) != null && iArr.length > 0) {
            i = 1;
        } else {
            i = 0;
        }
        int[] iArr2 = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
        if (iArr2 != null) {
            int length = iArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (iArr2[i2] == 1) {
                    i |= 2;
                    break;
                }
                i2++;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Stabilization type: ");
        sb.append(Integer.toBinaryString(i));
        C1766350vxO.LIZLLL("TECameraHardware2Proxy", StringBuilderCache.release(sb));
        C1767520vzH.LIZ(i, "te_record_camera_stabilization");
        if (i <= 0) {
            return false;
        }
        return true;
    }

    public static float LIZLLL(CameraCharacteristics cameraCharacteristics, float f) {
        Float f2 = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f2 == null) {
            return 0.0f;
        }
        float fFloatValue = f2.floatValue();
        if (f == -1.0f) {
            if (Build.VERSION.SDK_INT < 30) {
                return fFloatValue / 2.0f;
            }
            return fFloatValue;
        }
        return fFloatValue * f;
    }

    public static String LJFF(String[] strArr, CameraManager cameraManager) {
        float[] fArr;
        String str = "0";
        try {
            float f = Float.MAX_VALUE;
            for (String str2 : strArr) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str2);
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                if ((num == null || num.intValue() != 0) && (fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS)) != null && fArr.length > 0) {
                    float f2 = fArr[0];
                    if (f2 != -1.0f && f2 <= f) {
                        str = str2;
                        f = f2;
                    }
                }
            }
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ttv2.har6.TECameraHardware2Proxy", "getWideAngleID", "java/lang/Throwable", ProfileManager.VERSION);
            C1766350vxO.LIZJ("TECameraHardware2Proxy", "exception occurs when getWideAngleID: ", th);
            return str;
        }
    }

    public static boolean LJII(CameraCharacteristics cameraCharacteristics, int i) {
        int iIntValue;
        if (cameraCharacteristics == null) {
            return false;
        }
        Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue >= 0 && iIntValue <= 4) {
            int i2 = C1769380w2H.LIZ[iIntValue];
            C1767520vzH.LIZ(i2, "te_record_camera_hardware_level");
            if (i2 >= i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Camera hardware level supported, deviceLevel = ");
                sb.append(i2);
                sb.append(", require = ");
                sb.append(i);
                C1766350vxO.LIZLLL("TECameraHardware2Proxy", StringBuilderCache.release(sb));
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Camera hardware level not supported, deviceLevel = ");
            sb2.append(i2);
            sb2.append(", require = ");
            sb2.append(i);
            C1766350vxO.LIZIZ("TECameraHardware2Proxy", StringBuilderCache.release(sb2));
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Invalid hardware level = ");
        sb3.append(iIntValue);
        C1766350vxO.LIZIZ("TECameraHardware2Proxy", StringBuilderCache.release(sb3));
        return false;
    }

    public static C1768850w1Q LIZIZ(int i, final Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDeviceProxy, cameraType: ");
        sb.append(i);
        C1766350vxO.LIZLLL("TECameraHardware2Proxy", StringBuilderCache.release(sb));
        String str = Build.BRAND;
        if (str.toLowerCase().equals("samsung")) {
            return new C1769250w24(context);
        }
        String str2 = Build.HARDWARE;
        String lowerCase = str2.toLowerCase();
        if (!lowerCase.equals("qcom") && !lowerCase.matches("msm[0-9]*")) {
            if (str2.toLowerCase().matches("mt[0-9]*")) {
                C1766350vxO.LIZ("TECameraHardware2", "MTK Platform.");
                return new C1768850w1Q(context) { // from class: X.1ImF
                    public static final List<String> LIZIZ;

                    static {
                        ArrayList arrayList = new ArrayList();
                        LIZIZ = arrayList;
                        C02UH.LIZIZ(new String[]{"ro.mediatek.platform"});
                        Collections.addAll(arrayList, "MT6571", "MT6595", "MT6795", "MT6572", "MT6752", "MT6582", "MT6735", "MT6592", "MT6753", "MT6589", "MT6755", "MT6735m", "MT6737T", "MT6580", "MT6750", "MT6750S", "MT6737", "MT6739", "MT6570", "MT6761");
                    }
                };
            }
            String lowerCase2 = str.toLowerCase();
            if (!lowerCase2.equals("huawei") && !lowerCase2.equals("honor")) {
                C1766350vxO.LIZIZ("TECameraHardware2Proxy", "Unknown platform");
                return new C1768850w1Q(context);
            }
            return new C1768850w1Q(context) { // from class: X.0w21
                @Override // X.C1768850w1Q
                public final String LJ() {
                    if (LJIIJ()) {
                        return "3";
                    }
                    return super.LJ();
                }

                @Override // X.C1768850w1Q
                public final boolean LJIIIZ() {
                    if ("0".equals(LJ()) && !LJIIJ()) {
                        return false;
                    }
                    return true;
                }

                public static boolean LJIIJ() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("YAL-AL00");
                    arrayList.add("YAL-AL10");
                    arrayList.add("YAL-TL00");
                    arrayList.add("YAL-TL10");
                    arrayList.add("YAL-L21");
                    arrayList.add("YAL-L41");
                    arrayList.add("YAL-AL50");
                    arrayList.add("YAL-TL50");
                    arrayList.add("YAL-L51");
                    arrayList.add("SEA-AL00");
                    arrayList.add("SEA-TL00");
                    arrayList.add("SEA-AL10");
                    arrayList.add("SEA-TL10");
                    return arrayList.contains(Build.MODEL);
                }
            };
        }
        C1766350vxO.LIZ("TECameraHardware2", "QCOM Platform.");
        return new C1768850w1Q(context) { // from class: X.0w2E
        };
    }

    public static int LIZ(CameraCharacteristics cameraCharacteristics, CaptureRequest.Builder builder, boolean z, int i) {
        if (cameraCharacteristics != null && builder != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("toggle is ");
            sb.append(z);
            sb.append(" , mode is ");
            sb.append(i);
            C1766350vxO.LIZLLL("TECameraHardware2Proxy", StringBuilderCache.release(sb));
            if (!z) {
                C1766350vxO.LIZLLL("TECameraHardware2Proxy", "configStabilization not toggle");
                builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                return 0;
            }
            int i2 = 1;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
                        if (iArr != null) {
                            for (int i3 : iArr) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("OIS mode: ");
                                sb2.append(i3);
                                C1766350vxO.LIZLLL("TECameraHardware2Proxy", StringBuilderCache.release(sb2));
                                if (i3 == 1) {
                                    builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                                    if (!VEConfigCenter.getInstance().getValue("ve_enable_eis_ois_hw", false).booleanValue()) {
                                        builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                                        C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Enable OIS,Disable EIS");
                                        return 0;
                                    }
                                    C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Enable OIS");
                                    return 0;
                                }
                            }
                            return -200;
                        }
                        C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Don't supported OIS");
                        return -200;
                    }
                    return -200;
                }
                int[] iArr2 = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
                if (iArr2 != null) {
                    for (int i4 : iArr2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("EIS mode: ");
                        sb3.append(i4);
                        C1766350vxO.LIZLLL("TECameraHardware2Proxy", StringBuilderCache.release(sb3));
                        if (i4 == 1) {
                            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
                            builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                            C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Enable EIS");
                            if (!VEConfigCenter.getInstance().getValue("ve_enable_eis_ois_hw", false).booleanValue()) {
                                return 0;
                            }
                        }
                    }
                    return -200;
                }
                C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Don't supported EIS");
                return -200;
            }
            int[] iArr3 = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
            if (iArr3 != null) {
                int length = iArr3.length;
                int i5 = 0;
                while (i5 < length) {
                    int i6 = iArr3[i5];
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("EIS mode: ");
                    sb4.append(i6);
                    C1766350vxO.LIZLLL("TECameraHardware2Proxy", StringBuilderCache.release(sb4));
                    if (i6 == i2) {
                        builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(i2));
                        builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                        C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Enable EIS");
                        if (!VEConfigCenter.getInstance().getValue("ve_enable_eis_ois_hw", false).booleanValue()) {
                            return 0;
                        }
                    }
                    i5++;
                    i2 = 1;
                }
            } else {
                C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Don't supported EIS");
            }
            int[] iArr4 = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
            if (iArr4 != null) {
                for (int i7 : iArr4) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("OIS mode: ");
                    sb5.append(i7);
                    C1766350vxO.LIZLLL("TECameraHardware2Proxy", StringBuilderCache.release(sb5));
                    if (i7 == 1) {
                        builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                        if (!VEConfigCenter.getInstance().getValue("ve_enable_eis_ois_hw", false).booleanValue()) {
                            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                            C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Enable OIS,Disable EIS");
                            return 0;
                        }
                        C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Enable OIS");
                        return 0;
                    }
                }
                return -200;
            }
            C1766350vxO.LIZLLL("TECameraHardware2Proxy", "Don't supported OIS");
            return -200;
        }
        return -100;
    }

    public static TEFrameRateRange LIZJ(CameraCharacteristics cameraCharacteristics, int i, int i2, int i3, int i4) {
        Range[] rangeArr;
        TEFrameRateRange tEFrameRateRange = new TEFrameRateRange(i, i2);
        if (cameraCharacteristics == null || (rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) == null) {
            return tEFrameRateRange;
        }
        ArrayList arrayList = new ArrayList(rangeArr.length);
        int i5 = tEFrameRateRange.c;
        int i6 = 0;
        for (Range range : rangeArr) {
            int[] iArr = {((Integer) range.getLower()).intValue() * i5, ((Integer) range.getUpper()).intValue() * i5};
            arrayList.add(iArr);
            int i7 = iArr[1];
            if (i6 < i7) {
                i6 = i7;
            }
        }
        C1767520vzH.LIZ(i6, "te_record_camera_max_fps");
        int i8 = tEFrameRateRange.a;
        int i9 = tEFrameRateRange.c;
        int[] iArrLJIILIIL = C1766340vxN.LJIILIIL(arrayList, new int[]{i8 / i9, tEFrameRateRange.b / i9}, i3, i4);
        tEFrameRateRange.a = iArrLJIILIIL[0];
        tEFrameRateRange.b = iArrLJIILIIL[1];
        return tEFrameRateRange;
    }
}
