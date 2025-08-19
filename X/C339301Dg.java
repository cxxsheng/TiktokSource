package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_max_event_with_terminate")
/* renamed from: X.01Dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C339301Dg {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CT
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "applog_max_event_with_terminate", "com/ss/android/ugc/aweme/experiment/AppLogMaxEventWithTerminate", "default"));
        }
    });
}
