package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.ThreadMode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ULm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774990ULm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ThreadMode.values().length];
        try {
            iArr[ThreadMode.BACKGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas2.ta.AtomicDispatcher$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
