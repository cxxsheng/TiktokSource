package X;

import com.bytedance.android.live.ai.impl.recognition.vision.helper.VisionTraceHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Ovv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C639480Ovv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VisionTraceHelper.MemoryUnit.values().length];
        try {
            iArr[VisionTraceHelper.MemoryUnit.BYTE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.h.VisionTraceHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VisionTraceHelper.MemoryUnit.KB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.rec4.vis.h.VisionTraceHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VisionTraceHelper.MemoryUnit.MB.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.ai.im.rec4.vis.h.VisionTraceHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
