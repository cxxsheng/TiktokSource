package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.rank.impl.feed.handler.FeedAsyncFetchAdInsertHandler;

/* renamed from: X.13Fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20022113Fo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedAsyncFetchAdInsertHandler.CheckStatus.values().length];
        try {
            iArr[FeedAsyncFetchAdInsertHandler.CheckStatus.CAN_INSERT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.f.ha.FeedAsyncFetchAdInsertHandler$handle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedAsyncFetchAdInsertHandler.CheckStatus.DATA_INVALID.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ra.im.f.ha.FeedAsyncFetchAdInsertHandler$handle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedAsyncFetchAdInsertHandler.CheckStatus.DUPLICATION_AD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ra.im.f.ha.FeedAsyncFetchAdInsertHandler$handle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedAsyncFetchAdInsertHandler.CheckStatus.INDEX_CHANGED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ra.im.f.ha.FeedAsyncFetchAdInsertHandler$handle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
