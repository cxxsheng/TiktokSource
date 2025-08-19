package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.expression.CheckFailStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C781520UeR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CheckFailStrategy.values().length];
        try {
            iArr[CheckFailStrategy.DISCARD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas2.ta.AtomicDispatcher$dispatchTask$runnable$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CheckFailStrategy.SKIP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.bas2.ta.AtomicDispatcher$dispatchTask$runnable$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
