package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState;

/* renamed from: X.1Cte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2249031Cte {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedImQuickShareBtnShowState.values().length];
        try {
            iArr[FeedImQuickShareBtnShowState.DISMISS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fee40.FeedImQuickShareBtnShowState$UNBIND$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedImQuickShareBtnShowState.SHOWN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.fee40.FeedImQuickShareBtnShowState$UNBIND$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
