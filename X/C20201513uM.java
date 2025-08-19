package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;

/* renamed from: X.13uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20201513uM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnchorAnimationType.values().length];
        try {
            iArr[AnchorAnimationType.Double.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.FeedAnchorFrameworkPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
