package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantReceiveStyle;

/* renamed from: X.0fZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1136380fZJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoPendantReceiveStyle.values().length];
        try {
            iArr[VideoPendantReceiveStyle.AUTO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.enhance_pendant.EnhanceViewBlock$updatePendantReceiveStyle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoPendantReceiveStyle.HAND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pen.enhance_pendant.EnhanceViewBlock$updatePendantReceiveStyle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoPendantReceiveStyle.FULL_ENHANCE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.pen.enhance_pendant.EnhanceViewBlock$updatePendantReceiveStyle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoPendantReceiveStyle.NORMAL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.pen.enhance_pendant.EnhanceViewBlock$updatePendantReceiveStyle$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
