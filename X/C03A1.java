package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;

/* renamed from: X.03A1, reason: invalid class name */
/* loaded from: classes12.dex */
public /* synthetic */ class C03A1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BusinessIdModel.values().length];
        try {
            iArr[BusinessIdModel.CREATION_ANNIVERSARY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.car.cre2.mig.generalpost.GeneralPostFeedCardComponent$reportCardShow$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BusinessIdModel.CREATION_MILESTONE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.st.car.cre2.mig.generalpost.GeneralPostFeedCardComponent$reportCardShow$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BusinessIdModel.CREATION_THEME_STORY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fa.st.car.cre2.mig.generalpost.GeneralPostFeedCardComponent$reportCardShow$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
