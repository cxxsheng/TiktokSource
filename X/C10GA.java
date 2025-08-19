package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;

/* renamed from: X.10GA, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10GA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ActionsOnFavoritesVideos.values().length];
        try {
            iArr[ActionsOnFavoritesVideos.ACTION_ADD_VIDEOS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.vi.sub.FavoritesSubFragmentVideoList$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsOnFavoritesVideos.ACTION_MANAGE_IN_BATCH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fav1.ui.vi.sub.FavoritesSubFragmentVideoList$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ActionsOnFavoritesVideos.ACTION_VIEW_ALL_FAVORITES_VIDEOS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fav1.ui.vi.sub.FavoritesSubFragmentVideoList$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
