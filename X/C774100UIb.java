package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantCircleStyle;

/* renamed from: X.0UIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774100UIb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoPendantCircleStyle.values().length];
        try {
            iArr[VideoPendantCircleStyle.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.enhance_pendant.EnhanceViewBlock$updateFullEnhanceAwardUI$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoPendantCircleStyle.ENHANCE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pen.enhance_pendant.EnhanceViewBlock$updateFullEnhanceAwardUI$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
