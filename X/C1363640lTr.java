package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.musiccard.basedialog.ItemUpdatePayLoad;
import com.ss.android.ugc.aweme.player.player.PlaybackState;

/* renamed from: X.0lTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1363640lTr {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[ItemUpdatePayLoad.values().length];
        try {
            iArr[ItemUpdatePayLoad.PlayingStatus.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.dai2.vie.MusicCardDailyPlaylistSongHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[PlaybackState.values().length];
        try {
            iArr2[PlaybackState.PLAYBACK_STATE_START.ordinal()] = 1;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mus4.dai2.vie.MusicCardDailyPlaylistSongHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PlaybackState.PLAYBACK_STATE_PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mus4.dai2.vie.MusicCardDailyPlaylistSongHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PlaybackState.PLAYBACK_STATE_PAUSED.ordinal()] = 3;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.mus4.dai2.vie.MusicCardDailyPlaylistSongHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PlaybackState.PLAYBACK_STATE_STOPPED.ordinal()] = 4;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.mus4.dai2.vie.MusicCardDailyPlaylistSongHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
