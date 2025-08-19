package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_scan_log_max_times")
/* renamed from: X.01Eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C341901Eg {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01EZ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZLLL(0L, "applog_scan_log_max_times", "com/ss/android/ugc/aweme/experiment/AppLogScanLogMaxTimes", "default"));
        }
    });
}
