package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.StickyBottomViewState;

/* renamed from: X.03k0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public /* synthetic */ class C970103k0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StickyBottomViewState.values().length];
        try {
            iArr[StickyBottomViewState.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.uim.pre.PlayletInnerStickyBottomPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StickyBottomViewState.CLOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.uim.pre.PlayletInnerStickyBottomPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
