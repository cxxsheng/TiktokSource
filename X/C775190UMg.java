package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.pullstream.LivePreviewPrePullStrategy;

/* renamed from: X.0UMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775190UMg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePreviewPrePullStrategy.values().length];
        try {
            iArr[LivePreviewPrePullStrategy.PREVIEW_COLD_PRE_PULL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre94.PreviewColdPrePullStreamManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePreviewPrePullStrategy.PREVIEW_LIVE_TAB_FIRST_PRE_PULL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pre94.PreviewColdPrePullStreamManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
