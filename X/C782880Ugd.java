package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyUserStateName;

/* renamed from: X.0Ugd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C782880Ugd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LuckyUserStateName.values().length];
        try {
            iArr[LuckyUserStateName.LOGIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luckybird.inc4.taskservice.mo.TaskDataModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
