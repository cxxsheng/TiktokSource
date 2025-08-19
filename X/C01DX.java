package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_batch_event_count")
/* renamed from: X.01DX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01DX {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(5, "applog_batch_event_count", "com/ss/android/ugc/aweme/experiment/AppLogProcessEventCount", "default"));
        }
    });
}
