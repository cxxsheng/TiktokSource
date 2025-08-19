package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEABSetType;
import com.ss.android.vesdk.VEConfigCenter;

/* renamed from: X.0vuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1764660vuf {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[VEConfigCenter.DataType.values().length];
        LIZIZ = iArr;
        try {
            iArr[VEConfigCenter.DataType.BOOLEAN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[VEConfigCenter.DataType.STRING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[VEConfigCenter.DataType.FLOAT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[VEConfigCenter.DataType.LONG.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[VEConfigCenter.DataType.INTEGER.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr2 = new int[VEABSetType.values().length];
        LIZ = iArr2;
        try {
            iArr2[VEABSetType.VEABSetType_MobileUGCv2.ordinal()] = 1;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEABSetType.VEABSetType_MobileUGC.ordinal()] = 2;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEABSetType.VEABSetType_MobileEditor.ordinal()] = 3;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEABSetType.VEABSetType_MobileEditorv2.ordinal()] = 4;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[VEABSetType.VEABSetType_MobileQingYan.ordinal()] = 5;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.ve.VEConfigCenter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
