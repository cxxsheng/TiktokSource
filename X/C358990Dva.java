package X;

import com.bytedance.android.ec.model.response.StepperActionType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Dva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public /* synthetic */ class C358990Dva {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StepperActionType.values().length];
        try {
            iArr[StepperActionType.STEPPER_ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.h.PromotionJumpDispatcher$clickStepperCart$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[StepperActionType.STEPPER_SUB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ir.h.PromotionJumpDispatcher$clickStepperCart$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
