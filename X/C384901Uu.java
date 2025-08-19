package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab_launch_snapshot.core.ABLSController;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_size_pack_length_limit")
/* renamed from: X.01Uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C384901Uu {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Ut
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            double dDoubleValue;
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            if (!ABLSController.LIZ("default")) {
                dDoubleValue = C02EL.LJFF().LIZLLL("applog_size_pack_length_limit", 1572864.0d, !c385001UvLJ.LIZIZ);
            } else if (c385001UvLJ.LIZIZ) {
                dDoubleValue = c385001UvLJ.LIZ.getDouble("com/ss/android/ugc/aweme/experiment/AppLogSizePackLengthLimit", 1572864.0d);
            } else {
                Map<String, Double> map = C385001Uv.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c385001UvLJ.LIZJ);
                sb.append("com/ss/android/ugc/aweme/experiment/AppLogSizePackLengthLimit");
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                if (concurrentHashMap.get(StringBuilderCache.release(sb)) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c385001UvLJ.LIZJ);
                    sb2.append("com/ss/android/ugc/aweme/experiment/AppLogSizePackLengthLimit");
                    dDoubleValue = ((Double) concurrentHashMap.get(StringBuilderCache.release(sb2))).doubleValue();
                } else {
                    dDoubleValue = c385001UvLJ.LIZ.getDouble("com/ss/android/ugc/aweme/experiment/AppLogSizePackLengthLimit", 1572864.0d);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c385001UvLJ.LIZJ);
                    sb3.append("com/ss/android/ugc/aweme/experiment/AppLogSizePackLengthLimit");
                    concurrentHashMap.put(StringBuilderCache.release(sb3), Double.valueOf(dDoubleValue));
                }
            }
            return Double.valueOf(dDoubleValue);
        }
    });
}
