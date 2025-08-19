package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.AnchorStyleBusinessSenseAdaptation;

/* renamed from: X.0UHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C773900UHh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnchorStyleBusinessSenseAdaptation.ColorStyle.values().length];
        try {
            iArr[AnchorStyleBusinessSenseAdaptation.ColorStyle.LIGHT_OR_DARK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.AnchorStyleBusinessSenseAdaptation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AnchorStyleBusinessSenseAdaptation.ColorStyle.DARK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.AnchorStyleBusinessSenseAdaptation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AnchorStyleBusinessSenseAdaptation.ColorStyle.LIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ba.ui.AnchorStyleBusinessSenseAdaptation$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
