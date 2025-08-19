package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.episode.IEpisodeProvider;

/* renamed from: X.0gzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1191060gzV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IEpisodeProvider.EpisodeType.values().length];
        LIZ = iArr;
        try {
            iArr[IEpisodeProvider.EpisodeType.Tv.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.SearchServiceImpl$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[IEpisodeProvider.EpisodeType.Movie.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.SearchServiceImpl$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
