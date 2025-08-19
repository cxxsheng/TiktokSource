package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.EnumTypeAdapterFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1291730jbs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EnumTypeAdapterFactory.BasicType.values().length];
        LIZ = iArr;
        try {
            iArr[EnumTypeAdapterFactory.BasicType.INT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.EnumTypeAdapterFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EnumTypeAdapterFactory.BasicType.STRING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.ut.EnumTypeAdapterFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EnumTypeAdapterFactory.BasicType.LONG.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.i.co.in.ut.EnumTypeAdapterFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EnumTypeAdapterFactory.BasicType.DOUBLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.i.co.in.ut.EnumTypeAdapterFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[EnumTypeAdapterFactory.BasicType.BOOLEAN.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.i.co.in.ut.EnumTypeAdapterFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
