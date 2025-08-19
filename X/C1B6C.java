package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;

/* renamed from: X.1B6C, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1B6C {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2FeedState.values().length];
        try {
            iArr[C2FeedState.INITIAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.v.C2FeedStateMachine$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2FeedState.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.c2.v.C2FeedStateMachine$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
