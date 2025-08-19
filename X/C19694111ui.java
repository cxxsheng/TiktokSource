package X;

import com.bytedance.android.gamecp.host_api.cloudgame.TeamPlayJoinMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19694111ui {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TeamPlayJoinMode.values().length];
        try {
            iArr[TeamPlayJoinMode.NORMAL_JOIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.tr.TeamPlayTrackerProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TeamPlayJoinMode.PAY_JOIN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.tr.TeamPlayTrackerProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
