package X;

import com.bytedance.android.livesdkapi.distribution.config.ShieldMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UNX, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UNX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShieldMode.values().length];
        try {
            iArr[ShieldMode.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.dis10.con1.BaseCommonConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShieldMode.BLACK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.liv4.dis10.con1.BaseCommonConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShieldMode.WHITE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.liv4.dis10.con1.BaseCommonConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
