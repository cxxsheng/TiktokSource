package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_event_index")
/* renamed from: X.01Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C338801Db {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Cv
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("live_event_index", "com/ss/android/ugc/aweme/experiment/LiveEventIndexExperiment", "default", false));
        }
    });
}
