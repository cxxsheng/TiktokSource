package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1GPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public /* synthetic */ class C2336141GPx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SharedPrefHelper.Type.values().length];
        LIZ = iArr;
        try {
            iArr[SharedPrefHelper.Type.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uti1.SharedPrefHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SharedPrefHelper.Type.INTEGER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.uti1.SharedPrefHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SharedPrefHelper.Type.BOOLEAN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.uti1.SharedPrefHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SharedPrefHelper.Type.FLOAT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.uti1.SharedPrefHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SharedPrefHelper.Type.LONG.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.uti1.SharedPrefHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SharedPrefHelper.Type.STRING_SET.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.ie.uti1.SharedPrefHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SharedPrefHelper.Type.ALL.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.ie.uti1.SharedPrefHelper$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
