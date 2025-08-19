package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.story.StoryFlowPageState;

/* renamed from: X.0cgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1025440cgN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StoryFlowPageState.values().length];
        try {
            iArr[StoryFlowPageState.CONTENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.ui.StoryFlowFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StoryFlowPageState.LOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.fri2.ui.StoryFlowFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StoryFlowPageState.EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fa.fri2.ui.StoryFlowFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StoryFlowPageState.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fa.fri2.ui.StoryFlowFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StoryFlowPageState.UNKNOWN.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.fa.fri2.ui.StoryFlowFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
