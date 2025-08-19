package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bdtracker_max_request_once_report")
/* renamed from: X.01Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C340801Dv {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Ca
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "bdtracker_max_request_once_report", "com/ss/android/ugc/aweme/experiment/BdtrackerMaxRequestOnceReport", "default"));
        }
    });
}
