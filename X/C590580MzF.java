package X;

import com.bytedance.android.ec.hybrid.card.impl.ECLynxLoadType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0MzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C590580MzF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECLynxLoadType.values().length];
        try {
            iArr[ECLynxLoadType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.ECLynxCardMonitorHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECLynxLoadType.PRE_CREATE_VIEW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.ma.ho.car.com.ECLynxCardMonitorHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECLynxLoadType.PRE_LOAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sh.ma.ho.car.com.ECLynxCardMonitorHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
