package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.als.search.SearchPageStatus;

/* renamed from: X.0QUC, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0QUC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchPageStatus.values().length];
        try {
            iArr[SearchPageStatus.EMPTY_STATUS_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.als.sea.AlbumSearchScene$onActivityCreated$33$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchPageStatus.DEFAULT_STATUS_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.al.als.sea.AlbumSearchScene$onActivityCreated$33$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchPageStatus.SEARCH_RESULT_PAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.al.als.sea.AlbumSearchScene$onActivityCreated$33$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchPageStatus.SEARCH_TAG_RESULT_PAGE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.al.als.sea.AlbumSearchScene$onActivityCreated$33$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchPageStatus.SEARCH_EMPTY_PAGE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.al.als.sea.AlbumSearchScene$onActivityCreated$33$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
