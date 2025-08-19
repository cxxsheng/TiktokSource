package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.C2MonitorAction;

/* renamed from: X.0MEB, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0MEB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2MonitorAction.values().length];
        try {
            iArr[C2MonitorAction.ON_VIEW_CREATED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.mon.C2FeedMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
