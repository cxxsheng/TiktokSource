package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("app_log_sqlite_synchronous_ab")
/* renamed from: X.01Da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C338701Da {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Cu
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("app_log_sqlite_synchronous_ab", "com/ss/android/ugc/aweme/experiment/AppLogSqliteSynchronousAB", "default", false));
        }
    });
}
