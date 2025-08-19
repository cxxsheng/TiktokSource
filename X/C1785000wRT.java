package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus;

/* renamed from: X.0wRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1785000wRT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LeftSlideStatus.values().length];
        try {
            iArr[LeftSlideStatus.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.pre.C2RecommendEntryDragMaskPresenter$observeVM$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LeftSlideStatus.START_LEFT_SLIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2r.pre.C2RecommendEntryDragMaskPresenter$observeVM$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LeftSlideStatus.REAL_LEFT_SLIDE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.c2r.pre.C2RecommendEntryDragMaskPresenter$observeVM$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
