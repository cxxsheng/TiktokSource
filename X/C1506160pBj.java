package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.BridgeDataConverterHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1506160pBj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BridgeDataConverterHolder.Strategy.values().length];
        try {
            iArr[BridgeDataConverterHolder.Strategy.REPLACE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.BridgeDataConverterHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BridgeDataConverterHolder.Strategy.IGNORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.BridgeDataConverterHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
