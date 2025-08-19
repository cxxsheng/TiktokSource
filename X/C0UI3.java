package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.MorePlayletButtonActionType;

/* renamed from: X.0UI3, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MorePlayletButtonActionType.values().length];
        try {
            iArr[MorePlayletButtonActionType.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.uim.pre.PlayletInnerRightBottomRecommendPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MorePlayletButtonActionType.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.uim.pre.PlayletInnerRightBottomRecommendPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
