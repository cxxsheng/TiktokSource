package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.list.RVListDataSourceType;

/* renamed from: X.093G, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C093G {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RVListDataSourceType.values().length];
        try {
            iArr[RVListDataSourceType.AUTHOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new5.mvi2.mod1.rel3.MVideoRelatedListFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RVListDataSourceType.SEARCH_WORD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.new5.mvi2.mod1.rel3.MVideoRelatedListFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RVListDataSourceType.RECOMMEND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.new5.mvi2.mod1.rel3.MVideoRelatedListFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
