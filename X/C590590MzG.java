package X;

import com.bytedance.android.ec.hybrid.card.impl.ECLynxLoadType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0MzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C590590MzG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECLynxLoadType.values().length];
        try {
            iArr[ECLynxLoadType.PRE_CREATE_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.car.im.ECLynxCard$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECLynxLoadType.PRE_LOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.hy.car.im.ECLynxCard$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
