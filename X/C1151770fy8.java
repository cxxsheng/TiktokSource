package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.storage.ContainerLocalStorage;

/* renamed from: X.0fy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1151770fy8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ContainerLocalStorage.XReadableType.values().length];
        LIZ = iArr;
        try {
            iArr[ContainerLocalStorage.XReadableType.TYPE_BOOLEAN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.sto1.ContainerLocalStorage$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ContainerLocalStorage.XReadableType.TYPE_INT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.sto1.ContainerLocalStorage$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ContainerLocalStorage.XReadableType.TYPE_DOUBLE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ug.sd.lu.im.sto1.ContainerLocalStorage$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ContainerLocalStorage.XReadableType.TYPE_ARRAY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ug.sd.lu.im.sto1.ContainerLocalStorage$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ContainerLocalStorage.XReadableType.TYPE_MAP.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ug.sd.lu.im.sto1.ContainerLocalStorage$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ContainerLocalStorage.XReadableType.TYPE_STRING.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.ug.sd.lu.im.sto1.ContainerLocalStorage$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
