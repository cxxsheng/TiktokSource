package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_session_repeat_opt")
/* renamed from: X.01Dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C339801Dl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CU
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "applog_session_repeat_opt", "com/ss/android/ugc/aweme/experiment/AppLogRepeatOptExperiment", "default"));
        }
    });
}
