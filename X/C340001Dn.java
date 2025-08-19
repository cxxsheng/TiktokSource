package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fix_applog_session_lost")
/* renamed from: X.01Dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C340001Dn {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01D6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("fix_applog_session_lost", "com/ss/android/ugc/aweme/experiment/FixAppLogSessionLost", "default", false));
        }
    });
}
