package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.customer_box.notify.handler.ResultCase;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14s9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20442614s9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ResultCase.values().length];
        try {
            iArr[ResultCase.DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.customer_box.not2.BoxBaseNotifyUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultCase.UPDATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.customer_box.not2.BoxBaseNotifyUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultCase.MISS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.i.co.customer_box.not2.BoxBaseNotifyUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultCase.DISCARD.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.i.co.customer_box.not2.BoxBaseNotifyUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
