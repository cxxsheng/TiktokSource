package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.player.PlaybackState;

/* renamed from: X.0heX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1216500heX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlaybackState.values().length];
        try {
            iArr[PlaybackState.PLAYBACK_STATE_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla12.con2.plu.videoevent.VideoEventLoggerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaybackState.PLAYBACK_STATE_PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pla12.con2.plu.videoevent.VideoEventLoggerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaybackState.PLAYBACK_STATE_PAUSED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.pla12.con2.plu.videoevent.VideoEventLoggerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaybackState.PLAYBACK_STATE_STOPPED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ds.pla12.con2.plu.videoevent.VideoEventLoggerService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
