package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackFrameMode;

/* renamed from: X.0TM3, reason: invalid class name */
/* loaded from: classes11.dex */
public final /* synthetic */ class C0TM3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniPackFrameMode.values().length];
        try {
            iArr[InfiniPackFrameMode.FIT_WIDTH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.biz.ren.InfiniResourceModeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniPackFrameMode.FIT_HEIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.biz.ren.InfiniResourceModeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
