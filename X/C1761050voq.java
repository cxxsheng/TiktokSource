package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.helper.RightSlideStatus;

/* renamed from: X.0voq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1761050voq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RightSlideStatus.values().length];
        try {
            iArr[RightSlideStatus.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.pre.C2RecommendEntryDragMaskPresenter$observeVM$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
