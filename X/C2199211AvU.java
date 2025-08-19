package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;

/* renamed from: X.1AvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2199211AvU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlaybackStatus.values().length];
        try {
            iArr[PlaybackStatus.PREPARE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie5.TrendsDetailMusicPlayerViewModel$initPlayer$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaybackStatus.PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tre.vie5.TrendsDetailMusicPlayerViewModel$initPlayer$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaybackStatus.PAUSE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.tre.vie5.TrendsDetailMusicPlayerViewModel$initPlayer$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlaybackStatus.STOPPED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.tre.vie5.TrendsDetailMusicPlayerViewModel$initPlayer$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
