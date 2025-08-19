package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcAction;

/* renamed from: X.0LQS, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0LQS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NfcAction.values().length];
        try {
            iArr[NfcAction.PAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.pre1.nfc.pro13.NfcPreloadProcessorFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NfcAction.RDT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cjp.pre1.nfc.pro13.NfcPreloadProcessorFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
