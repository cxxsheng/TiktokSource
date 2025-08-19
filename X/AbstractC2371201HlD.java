package X;

import com.bytedance.android.livesdkapi.performance.IPerformanceCacheData;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2371201HlD {
    public volatile boolean LIZ;
    public final IPerformanceCacheData LIZIZ;
    public final HashMap<String, String> LIZJ;

    public abstract boolean LIZ();

    public static boolean LIZIZ(AbstractC2371201HlD abstractC2371201HlD) {
        IPerformanceCacheData prefData = abstractC2371201HlD.LIZIZ;
        abstractC2371201HlD.getClass();
        Intrinsics.checkNotNullParameter(prefData, "prefData");
        return prefData.isDataValid();
    }

    public AbstractC2371201HlD(IPerformanceManager livePerformanceManager) {
        Intrinsics.checkNotNullParameter(livePerformanceManager, "livePerformanceManager");
        IPerformanceCacheData iPerformanceCacheDataCreatePerformanceCacheData = livePerformanceManager.createPerformanceCacheData();
        Intrinsics.checkNotNullExpressionValue(iPerformanceCacheDataCreatePerformanceCacheData, "createPerformanceCacheData(...)");
        this.LIZIZ = iPerformanceCacheDataCreatePerformanceCacheData;
        this.LIZJ = new HashMap<>();
    }

    public final boolean LIZJ(long j) {
        if (LIZ() && this.LIZ && j == this.LIZIZ.getRoomId()) {
            return false;
        }
        return true;
    }
}
