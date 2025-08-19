package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.memorydegradation.MemoryDegradationType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1275660jBx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MemoryDegradationType.values().length];
        LIZ = iArr;
        try {
            iArr[MemoryDegradationType.JAVA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.mt.memorydegradation.MemoryDegradation$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MemoryDegradationType.NATIVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mt.memorydegradation.MemoryDegradation$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MemoryDegradationType.GL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.mt.memorydegradation.MemoryDegradation$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MemoryDegradationType.PSS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.mt.memorydegradation.MemoryDegradation$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
