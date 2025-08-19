package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;

/* renamed from: X.0PoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C660260PoL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IPlayer.PlayerStatus.values().length];
        try {
            iArr[IPlayer.PlayerStatus.FINISHED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.tem.lyr1.StyleTwoRowsWithAlphaRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IPlayer.PlayerStatus.STOPPED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.sol.tem.lyr1.StyleTwoRowsWithAlphaRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IPlayer.PlayerStatus.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.sol.tem.lyr1.StyleTwoRowsWithAlphaRender$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
