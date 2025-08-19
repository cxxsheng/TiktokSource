package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SaveConfigType$ConfigType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.01SK, reason: invalid class name */
/* loaded from: classes.dex */
public /* synthetic */ class C01SK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SaveConfigType$ConfigType.values().length];
        LIZ = iArr;
        try {
            iArr[SaveConfigType$ConfigType.BOOLEAN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SaveConfigType$ConfigType.INT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SaveConfigType$ConfigType.LONG.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SaveConfigType$ConfigType.DOUBLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SaveConfigType$ConfigType.FLOAT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SaveConfigType$ConfigType.STRING.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SaveConfigType$ConfigType.STRING_ARRAY.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SaveConfigType$ConfigType.OBJECT.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.ie.abm.datacenter.sto1.SaveConfigValueV2$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
