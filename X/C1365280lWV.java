package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.gamegift.FloatBallLayout;

/* renamed from: X.0lWV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1365280lWV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FloatBallLayout.FloatBallStatus.values().length];
        try {
            iArr[FloatBallLayout.FloatBallStatus.RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.gam26.FloatBallLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatBallLayout.FloatBallStatus.LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.gam26.FloatBallLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
