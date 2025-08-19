package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bdtracker_report_drop_timeout")
/* renamed from: X.01Ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C342101Ei {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Eb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZLLL(5L, "bdtracker_report_drop_timeout", "com/ss/android/ugc/aweme/experiment/BdtrackerReportDropTimeout", "default"));
        }
    });
}
