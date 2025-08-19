package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.jsb.utils.JsbRegisterRecordType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C786310UmA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JsbRegisterRecordType.values().length];
        try {
            iArr[JsbRegisterRecordType.ACTIVITY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.js.ut.CloudGameJsbRegisterManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[JsbRegisterRecordType.RUNTIME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.js.ut.CloudGameJsbRegisterManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
