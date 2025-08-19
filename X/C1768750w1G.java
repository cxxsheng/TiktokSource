package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.cameracapabilitycollector.TECameraCapabilityCollector;

/* renamed from: X.0w1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1768750w1G {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[TECameraCapabilityCollector.Capability.values().length];
        LIZIZ = iArr;
        try {
            iArr[TECameraCapabilityCollector.Capability.DEPTH_OUTPUT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TECameraCapabilityCollector.Capability.PREVIEW_SIZE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TECameraCapabilityCollector.Capability.PICTURE_SIZE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TECameraCapabilityCollector.Capability.FPS_RANGE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TECameraCapabilityCollector.Capability.MANUAL_3A.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TECameraCapabilityCollector.Capability.HIGH_SPEED_VIDEO_FPS_RANGE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TECameraCapabilityCollector.Capability.SUPPORT_APERTURES.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TECameraCapabilityCollector.Capability.LOGICAL_MULTI_CAMERA.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TECameraCapabilityCollector.Capability.SUPPORT_EXTENSIONS.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TECameraCapabilityCollector.Capability.FRONT_BACK_MULTICAM_COMBOS.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr2 = new int[TECameraCapabilityCollector.DataType.values().length];
        LIZ = iArr2;
        try {
            iArr2[TECameraCapabilityCollector.DataType.INTEGER.ordinal()] = 1;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraCapabilityCollector.DataType.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraCapabilityCollector.DataType.FLOAT.ordinal()] = 3;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraCapabilityCollector.DataType.BOOLEAN.ordinal()] = 4;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TECameraCapabilityCollector.DataType.STRING.ordinal()] = 5;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.ttv2.cameracapabilitycollector.TECameraCapabilityKBUpload$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
