package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;

/* renamed from: X.0PoM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C660270PoM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IPlayer.PlayerStatus.values().length];
        try {
            iArr[IPlayer.PlayerStatus.STOPPED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.tem.lay1.MidiLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IPlayer.PlayerStatus.FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.sol.tem.lay1.MidiLayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
