package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AntiAddictionMask;

/* renamed from: X.0BN6, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0BN6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AntiAddictionMask.AntiAddictionMaskType.values().length];
        try {
            iArr[AntiAddictionMask.AntiAddictionMaskType.REMIND_STYLE_1.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.ant.ui.AntiAddictionExtraViewInflateKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AntiAddictionMask.AntiAddictionMaskType.REMIND_STYLE_2.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.con6.ant.ui.AntiAddictionExtraViewInflateKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AntiAddictionMask.AntiAddictionMaskType.REMIND_BLOCK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.pla1.bu.con6.ant.ui.AntiAddictionExtraViewInflateKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
