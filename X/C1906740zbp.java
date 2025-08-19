package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1906740zbp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FmpCallback.Type.values().length];
        try {
            iArr[FmpCallback.Type.Normal.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.biz.plu.AbsDitoFmpPlugin$initFmp$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FmpCallback.Type.Timeout.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.biz.plu.AbsDitoFmpPlugin$initFmp$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FmpCallback.Type.Touch.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.biz.plu.AbsDitoFmpPlugin$initFmp$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
