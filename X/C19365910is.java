package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.userview.mate.AddMateStateType;

/* renamed from: X.10is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C19365910is {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AddMateStateType.values().length];
        try {
            iArr[AddMateStateType.IS_MATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.rel1.ut.AddMateUtils$createAddMateComponentForHomepage$1$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AddMateStateType.IS_FORWARD_CF.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.rel1.ut.AddMateUtils$createAddMateComponentForHomepage$1$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AddMateStateType.FORWARD_APPLIED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.so.rel1.ut.AddMateUtils$createAddMateComponentForHomepage$1$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
