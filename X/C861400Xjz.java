package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.SearchCardParams;

/* renamed from: X.0Xjz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C861400Xjz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchCardParams.EnterDetailMethod.values().length];
        try {
            iArr[SearchCardParams.EnterDetailMethod.TEXT_INFO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.pl.PressPresenter$expandVideoObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchCardParams.EnterDetailMethod.VIDEO_INFO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.mod.pl.PressPresenter$expandVideoObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchCardParams.EnterDetailMethod.SINGLE_COMMENT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ba.mod.pl.PressPresenter$expandVideoObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchCardParams.EnterDetailMethod.VIDEO_AI_BOT_ABSTRACT_TAG.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ba.mod.pl.PressPresenter$expandVideoObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
