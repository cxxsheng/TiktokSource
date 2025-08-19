package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.interaction.comment.mutual.widget.FoldableArrowVH;

/* renamed from: X.08Oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2151708Oi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FoldableArrowVH.State.values().length];
        try {
            iArr[FoldableArrowVH.State.UP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.com4.mutual.w.FoldableArrowVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FoldableArrowVH.State.DOWN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.int1.com4.mutual.w.FoldableArrowVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FoldableArrowVH.State.LOADING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.int1.com4.mutual.w.FoldableArrowVH$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
