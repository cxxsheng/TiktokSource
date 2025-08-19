package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;

/* renamed from: X.0tNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1667490tNw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StoryListProgressBar.MaskState.values().length];
        try {
            iArr[StoryListProgressBar.MaskState.ONLY_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.f.api.ui.StoryListProgressBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StoryListProgressBar.MaskState.ONLY_LEFT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.f.api.ui.StoryListProgressBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StoryListProgressBar.MaskState.BOTH_SIDES.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fa.f.api.ui.StoryListProgressBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StoryListProgressBar.MaskState.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fa.f.api.ui.StoryListProgressBar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
