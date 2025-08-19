package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;

/* renamed from: X.0QrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C687650QrQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CameraShootMode.values().length];
        try {
            iArr[CameraShootMode.SHOOT_MODE_COMBINE_15_SECOND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.to.opt.con1.SplitShootDurationConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CameraShootMode.SHOOT_MODE_COMBINE_60_SECOND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.to.opt.con1.SplitShootDurationConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CameraShootMode.SHOOT_MODE_COMBINE_180_SECOND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.to.opt.con1.SplitShootDurationConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
