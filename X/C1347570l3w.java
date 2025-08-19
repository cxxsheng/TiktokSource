package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason;

/* renamed from: X.0l3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1347570l3w {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MusicCoverUnavailableReason.values().length];
        try {
            iArr[MusicCoverUnavailableReason.CREATION_MUSIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.SERVER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.SERVER_POLITICAL_REVIEW_OFFLINE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.SERVER_MUSIC_OFFLINE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.SERVER_ACCOUNT_BAN.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.ADVER_NON_NATIVE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.NOT_AGREE.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.ADVER_OFFLINE.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.LIVE_PLAYBACK.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.OTHERS_NO_SOUND.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.PUMPING_FAILED_NO_MUSIC.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.NO_SOUND.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.PUMPING_FAILED.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.OTHERS_NOT_ALLOW_MUSIC.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.ADVER.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.ADVER_VIDEO.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.AUTHORITY_REASON_NO_COPYRIGHT.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.ADVER_COMPETITION.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.AUTHORITY_REASON_FRIEND_VISIBLE.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.OTHERS_VIDEO_CANNOT_PLAY.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.ADVER_FAKE_ACCOUNT.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.ADVER_FAKE_ACCOUNT_SPECIAL_AD.ordinal()] = 22;
        } catch (NoSuchFieldError e22) {
            CatcherTrace.reportThrowable(e22, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.MUSIC_CARD_NOT_ALLOW_MUSIC.ordinal()] = 23;
        } catch (NoSuchFieldError e23) {
            CatcherTrace.reportThrowable(e23, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MusicCoverUnavailableReason.OTHERS.ordinal()] = 24;
        } catch (NoSuchFieldError e24) {
            CatcherTrace.reportThrowable(e24, "c.s.a.u.aw.uti.CheckMusicUnavailableTool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
