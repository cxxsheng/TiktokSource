package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_request_interval_minute")
/* renamed from: X.01Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C340701Du {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CZ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "applog_request_interval_minute", "com/ss/android/ugc/aweme/experiment/AppLogRequestIntervalMinuteOpt", "default"));
        }
    });
}
