package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1828830xaA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayMode.values().length];
        try {
            iArr[PlayMode.PERSONAL_PK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.di.lin15.MultiAnchorTeamPkLaunchFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayMode.TEAM_PK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.mul1.di.lin15.MultiAnchorTeamPkLaunchFragmentNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
