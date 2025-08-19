package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;

/* renamed from: X.19LB, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class C19LB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BtnUnitType.values().length];
        try {
            iArr[BtnUnitType.SINGLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bot1.fra1.man.FeedBottomBtnManagerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BtnUnitType.LEFT_OF_DOUBLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.bot1.fra1.man.FeedBottomBtnManagerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BtnUnitType.RIGHT_OF_DOUBLE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.bot1.fra1.man.FeedBottomBtnManagerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BtnUnitType.CUSTOM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.bot1.fra1.man.FeedBottomBtnManagerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
