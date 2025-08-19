package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.BaseShareContext;

/* renamed from: X.0LH5, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0LH5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BaseShareContext.EnterIntoType.values().length];
        try {
            iArr[BaseShareContext.EnterIntoType.ENTER_INTO_RECORD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ShareCallbackMob$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseShareContext.EnterIntoType.ENTER_INTO_PUBLISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.sha.ShareCallbackMob$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
