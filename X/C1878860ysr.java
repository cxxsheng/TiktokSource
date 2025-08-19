package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ysr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1878860ysr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DispatchStrategy.DispatchStrategyType.values().length];
        LIZ = iArr;
        try {
            iArr[DispatchStrategy.DispatchStrategyType.STATIC_DISPATCH_STRATEGY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.urldispatcher.DispatchStrategy$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DispatchStrategy.DispatchStrategyType.REQUEST_HEADER_DISPATCH_STRATEGY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.ok3.im.urldispatcher.DispatchStrategy$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
