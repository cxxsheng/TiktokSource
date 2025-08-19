package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0mZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1405860mZx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DataNodeMutationType.values().length];
        try {
            iArr[DataNodeMutationType.CACHE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ezd.dat.DataOperatorCacheWrapper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataNodeMutationType.INNER_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ezd.dat.DataOperatorCacheWrapper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataNodeMutationType.REQUEST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.ezd.dat.DataOperatorCacheWrapper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataNodeMutationType.RESET.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.ezd.dat.DataOperatorCacheWrapper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
