package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.OutAnimation;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1C95, reason: invalid class name */
/* loaded from: classes43.dex */
public /* synthetic */ class C1C95 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OutAnimation.values().length];
        try {
            iArr[OutAnimation.BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.fullpage.HunterContainerActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OutAnimation.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hu.fullpage.HunterContainerActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OutAnimation.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.hu.fullpage.HunterContainerActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OutAnimation.IN_NONE_OUT_AUTO.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.hu.fullpage.HunterContainerActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
