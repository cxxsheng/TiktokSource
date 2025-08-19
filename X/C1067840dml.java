package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter;

/* renamed from: X.0dml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1067840dml {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedActivityButtonResourcePresenter.ButtonLayoutType.values().length];
        try {
            iArr[FeedActivityButtonResourcePresenter.ButtonLayoutType.BUTTON_TYPE_SINGLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.bo.pre.FeedActivityButtonResourcePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedActivityButtonResourcePresenter.ButtonLayoutType.BUTTON_TYPE_DOUBLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.con6.bo.pre.FeedActivityButtonResourcePresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
