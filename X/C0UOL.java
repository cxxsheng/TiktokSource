package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.GuideTrackParamBlackListConfig;

/* renamed from: X.0UOL, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UOL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GuideTrackParamBlackListConfig.FilterType.values().length];
        try {
            iArr[GuideTrackParamBlackListConfig.FilterType.FEED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.ex.GuideTrackParamBlackListConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GuideTrackParamBlackListConfig.FilterType.DIAMOND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bas1.ex.GuideTrackParamBlackListConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
