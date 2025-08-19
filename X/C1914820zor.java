package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.poi.newdetail.task.TaskStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1914820zor {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TaskStatus.values().length];
        try {
            iArr[TaskStatus.FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.ta.TaskStatusKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TaskStatus.NOT_KNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.p.new1.ta.TaskStatusKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TaskStatus.SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.p.new1.ta.TaskStatusKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
