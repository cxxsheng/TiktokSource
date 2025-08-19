package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel;

/* renamed from: X.1A9X, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1A9X {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MusicPlaylistAddSongViewModel.Companion.AddPageStates.values().length];
        try {
            iArr[MusicPlaylistAddSongViewModel.Companion.AddPageStates.Init.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.add29.PlaylistAddSongFragment$observeSearchLiveData$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
