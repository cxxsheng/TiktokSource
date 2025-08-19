package X;

import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NGP, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NGP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECLynxCardErrorType.values().length];
        try {
            iArr[ECLynxCardErrorType.TIMEOUT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.pro14.pre.lynxCard.ECLynxCardPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECLynxCardErrorType.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.pro14.pre.lynxCard.ECLynxCardPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
