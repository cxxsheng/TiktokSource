package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.float_view.FloatViewAdsorbState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774200UIl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FloatViewAdsorbState.values().length];
        try {
            iArr[FloatViewAdsorbState.ADSORB_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.h.CloudGameFloatViewHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatViewAdsorbState.ADSORB_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.h.CloudGameFloatViewHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
