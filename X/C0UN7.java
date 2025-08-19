package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.detail.ViewType;

/* renamed from: X.0UN7, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UN7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ViewType.values().length];
        try {
            iArr[ViewType.Collect.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ViewType.LeftButton.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
