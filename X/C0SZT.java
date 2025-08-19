package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLECanvasType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0SZT, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0SZT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NLECanvasType.values().length];
        try {
            iArr[NLECanvasType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ba.sce5.dec9.can1.CanvasBackgroundFetcher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLECanvasType.COLOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ba.sce5.dec9.can1.CanvasBackgroundFetcher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NLECanvasType.GRADIENT_COLOR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ba.sce5.dec9.can1.CanvasBackgroundFetcher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
