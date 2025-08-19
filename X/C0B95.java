package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionExtraViewCallbackType;

/* renamed from: X.0B95, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0B95 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AntiAddictionExtraViewCallbackType.values().length];
        try {
            iArr[AntiAddictionExtraViewCallbackType.IGNORE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.ant.AntiAddictionPresenter$extraViewCallback$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AntiAddictionExtraViewCallbackType.COUNTDOWN_FINISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.con6.ant.AntiAddictionPresenter$extraViewCallback$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AntiAddictionExtraViewCallbackType.MANAGER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.pla1.bu.con6.ant.AntiAddictionPresenter$extraViewCallback$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AntiAddictionExtraViewCallbackType.FEEDBACK.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.pla1.bu.con6.ant.AntiAddictionPresenter$extraViewCallback$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
