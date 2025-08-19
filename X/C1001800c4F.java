package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.HalfDismissAnimType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0c4F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1001800c4F {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HalfDismissAnimType.values().length];
        try {
            iArr[HalfDismissAnimType.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.hal.dis17.NearbyHalfDismissAnimationHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HalfDismissAnimType.TO_ENTRANCE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.bi.hal.dis17.NearbyHalfDismissAnimationHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HalfDismissAnimType.TO_ENTRANCE_WITH_MASK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.aw.groupon.bi.hal.dis17.NearbyHalfDismissAnimationHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
