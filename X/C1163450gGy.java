package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.halfscreen.ViewStatus;

/* renamed from: X.0gGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1163450gGy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ViewStatus.values().length];
        try {
            iArr[ViewStatus.EXPANDED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.halfscreen.SearchResultCommodityFragmentForDialog$onViewCreated$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ViewStatus.COLLAPSED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.halfscreen.SearchResultCommodityFragmentForDialog$onViewCreated$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
