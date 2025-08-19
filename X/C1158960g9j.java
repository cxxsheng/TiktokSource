package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.container.model.MoneyType;

/* renamed from: X.0g9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1158960g9j {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MoneyType.values().length];
        LIZ = iArr;
        try {
            iArr[MoneyType.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc38.api.dep.dogimpl.LuckyUIConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MoneyType.RMB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc38.api.dep.dogimpl.LuckyUIConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MoneyType.GOLD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ug.sd.luc38.api.dep.dogimpl.LuckyUIConfig$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
