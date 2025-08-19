package X;

import com.bytedance.android.ec.model.response.BenefitLabelElementType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0OPZ, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0OPZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BenefitLabelElementType.values().length];
        try {
            iArr[BenefitLabelElementType.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECBenefitLabelView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BenefitLabelElementType.IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.pro17.car6.inf7.w.ECBenefitLabelView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BenefitLabelElementType.COUNT_DOWN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.liv.pro17.car6.inf7.w.ECBenefitLabelView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
