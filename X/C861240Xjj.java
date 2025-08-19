package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.viewmodel.AIIconType;

/* renamed from: X.0Xjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C861240Xjj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AIIconType.values().length];
        try {
            iArr[AIIconType.VIDEO_ABSTRACT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.des2.com3.ParagraphTextPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIIconType.VIDEO_SUMMARY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.mod.des2.com3.ParagraphTextPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIIconType.AI_DESC.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ba.mod.des2.com3.ParagraphTextPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AIIconType.SHORT_ANSWER.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ba.mod.des2.com3.ParagraphTextPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
