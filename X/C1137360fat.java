package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;

/* renamed from: X.0fat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1137360fat {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IBaseTask.STATUS.values().length];
        try {
            iArr[IBaseTask.STATUS.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luckybird.inc4.com3.pen1.LuckyPendantComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IBaseTask.STATUS.RUNNING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luckybird.inc4.com3.pen1.LuckyPendantComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IBaseTask.STATUS.IDLE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ug.sd.luckybird.inc4.com3.pen1.LuckyPendantComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
