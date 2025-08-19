package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher;

/* renamed from: X.0mJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1395720mJb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EcAlbumModelFetcher.LoadStatus.values().length];
        try {
            iArr[EcAlbumModelFetcher.LoadStatus.LOADING_MORE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.med6.ui.EcAlbumChoosePanel$initContentRecyclerView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EcAlbumModelFetcher.LoadStatus.LOAD_MORE_FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem1.clo2.med6.ui.EcAlbumChoosePanel$initContentRecyclerView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EcAlbumModelFetcher.LoadStatus.LOAD_FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mem1.clo2.med6.ui.EcAlbumChoosePanel$initContentRecyclerView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
