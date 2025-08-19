package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_gdid_retry_interval_old")
/* renamed from: X.01DW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01DW {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CP
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(10000, "applog_gdid_retry_interval_old", "com/ss/android/ugc/aweme/experiment/AppLogGdidRetryIntervalOld", "default"));
        }
    });
}
