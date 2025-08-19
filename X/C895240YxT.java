package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.ThreadStrategyForRendering;

/* renamed from: X.0YxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final /* synthetic */ class C895240YxT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ThreadStrategyForRendering.values().length];
        try {
            iArr[ThreadStrategyForRendering.MULTI_THREADS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.t.LynxViewExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ThreadStrategyForRendering.MOST_ON_TASM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.dy.t.LynxViewExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
