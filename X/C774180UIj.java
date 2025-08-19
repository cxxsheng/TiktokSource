package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.float_view.FloatViewAdsorbState;
import com.bytedance.gamecp.cloudgame_impl.float_view.LynxFloatContainerAniType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774180UIj {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[LynxFloatContainerAniType.values().length];
        try {
            iArr[LynxFloatContainerAniType.HALF_COLLAPSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.CloudGameFloatLynxContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxFloatContainerAniType.EXPAND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.flo9.CloudGameFloatLynxContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[FloatViewAdsorbState.values().length];
        try {
            iArr2[FloatViewAdsorbState.ADSORB_LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.g.cl.flo9.CloudGameFloatLynxContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[FloatViewAdsorbState.ADSORB_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.g.cl.flo9.CloudGameFloatLynxContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
