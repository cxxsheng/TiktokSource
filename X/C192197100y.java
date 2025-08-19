package X;

import com.bytedance.android.gamecp.business.instantplay.PlayType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.100y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C192197100y {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayType.values().length];
        try {
            iArr[PlayType.TEAM_PLAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.ins2.GameCpInstantPlayService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayType.INTERACTION_PLAY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.ins2.GameCpInstantPlayService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
