package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.TTDelayStateManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zIT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1894740zIT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TTDelayStateManager.AppStartState.values().length];
        LIZ = iArr;
        try {
            iArr[TTDelayStateManager.AppStartState.ColdStart.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.TTDelayStateManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TTDelayStateManager.AppStartState.HotStart.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.TTDelayStateManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TTDelayStateManager.AppStartState.WarmStart.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.fr.bas.n.TTDelayStateManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
