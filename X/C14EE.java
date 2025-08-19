package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager;

/* renamed from: X.14EE, reason: invalid class name */
/* loaded from: classes36.dex */
public /* synthetic */ class C14EE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedTabGuideManager.GuideType.values().length];
        try {
            iArr[FeedTabGuideManager.GuideType.BUTTON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.fee177.FeedTabGuideManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedTabGuideManager.GuideType.LABEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.mai1.fee177.FeedTabGuideManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
