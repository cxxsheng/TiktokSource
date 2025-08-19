package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.utils.CollectBubblePosition;

/* renamed from: X.10PE, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10PE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CollectBubblePosition.values().length];
        try {
            iArr[CollectBubblePosition.PROFILE_COLLECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.CollectBubbleUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CollectBubblePosition.PROFILE_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pan.ut.CollectBubbleUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CollectBubblePosition.ALL_FUNCTION_COLLECT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.pan.ut.CollectBubbleUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
