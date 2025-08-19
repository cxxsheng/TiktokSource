package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzeContainerBottomFragment;

/* renamed from: X.1Dcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2264161Dcx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoAnalyzeContainerBottomFragment.TabType.values().length];
        try {
            iArr[VideoAnalyzeContainerBottomFragment.TabType.BROWSE_RECORD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid28.VideoAnalyzeContainerBottomFragment$initPager$pagerAdapter$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoAnalyzeContainerBottomFragment.TabType.POST_DIAGNOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid28.VideoAnalyzeContainerBottomFragment$initPager$pagerAdapter$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
