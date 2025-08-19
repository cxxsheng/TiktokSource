package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;

/* renamed from: X.0MDY, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0MDY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshStatus.values().length];
        try {
            iArr[RefreshStatus.RefreshSuccess.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.com3.C2FeedComponent$initFeed$12$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshStatus.RefreshFailed.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2p.im.new8.com3.C2FeedComponent$initFeed$12$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshStatus.Refreshing.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.c2p.im.new8.com3.C2FeedComponent$initFeed$12$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
