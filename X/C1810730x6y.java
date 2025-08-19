package X;

import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0x6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1810730x6y {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IGameTTLivePlayer.PlayerState.values().length];
        try {
            iArr[IGameTTLivePlayer.PlayerState.PLAYING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.liv16.ttl3.BDPGameLivePlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IGameTTLivePlayer.PlayerState.FETCHING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.se.plu1.liv16.ttl3.BDPGameLivePlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IGameTTLivePlayer.PlayerState.PREPARED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.se.plu1.liv16.ttl3.BDPGameLivePlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IGameTTLivePlayer.PlayerState.STALLING.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.se.plu1.liv16.ttl3.BDPGameLivePlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
