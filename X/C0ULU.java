package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RemoveScene;

/* renamed from: X.0ULU, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RemoveScene.values().length];
        try {
            iArr[RemoveScene.FOLLOW_THIS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec18.sin.SingleRecUserPagerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RemoveScene.SWAP_TO_NEXT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.rec18.sin.SingleRecUserPagerView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
