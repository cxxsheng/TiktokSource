package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;

/* renamed from: X.01SO, reason: invalid class name */
/* loaded from: classes.dex */
public /* synthetic */ class C01SO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MsgReachTabType.values().length];
        try {
            iArr[MsgReachTabType.BOTTOM_TAB.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.rec.HandlerRecordsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MsgReachTabType.TOP_TAB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.tou.rec.HandlerRecordsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MsgReachTabType.UNKNOWN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ho.tou.rec.HandlerRecordsManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
