package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;

/* renamed from: X.1Al9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2192801Al9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedMusicPlaylistDetailFragment.ClickArea.values().length];
        try {
            iArr[FeedMusicPlaylistDetailFragment.ClickArea.SONG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailFragment$setupDownloadViews$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedMusicPlaylistDetailFragment.ClickArea.FAVOURITE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailFragment$setupDownloadViews$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedMusicPlaylistDetailFragment.ClickArea.TOAST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailFragment$setupDownloadViews$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
