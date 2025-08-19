package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_max_request_times")
/* renamed from: X.01Dm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C339901Dm {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CV
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "applog_max_request_times", "com/ss/android/ugc/aweme/experiment/AppLogMaxRequestTimesOpt", "default"));
        }
    });
}
