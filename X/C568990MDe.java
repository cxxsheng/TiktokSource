package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.LoadMoreStatus;

/* renamed from: X.0MDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public /* synthetic */ class C568990MDe {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadMoreStatus.values().length];
        try {
            iArr[LoadMoreStatus.LoadMoreSuccess.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.com3.C2FeedComponent$initFeed$11$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadMoreStatus.LoadMoreFailed.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2p.im.new8.com3.C2FeedComponent$initFeed$11$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
