package X;

import com.bytedance.android.livesdk.urge.UrgeSendGiftEventCode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C647420PKv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UrgeSendGiftEventCode.values().length];
        try {
            iArr[UrgeSendGiftEventCode.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.urg3.LynxUrgeGiftPanel$onStart$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UrgeSendGiftEventCode.INSUFFICIENTFUND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.urg3.LynxUrgeGiftPanel$onStart$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UrgeSendGiftEventCode.CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.urg3.LynxUrgeGiftPanel$onStart$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
