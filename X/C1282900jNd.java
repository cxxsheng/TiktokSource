package X;

import com.bytedance.apm6.cpu.collect.CpuCacheItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1282900jNd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CpuCacheItem.CpuDataType.values().length];
        LIZ = iArr;
        try {
            iArr[CpuCacheItem.CpuDataType.MIX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.cpu5.col.CpuDataAssembler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CpuCacheItem.CpuDataType.BACK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm6.cpu5.col.CpuDataAssembler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CpuCacheItem.CpuDataType.FRONT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.apm6.cpu5.col.CpuDataAssembler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
