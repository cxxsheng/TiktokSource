package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("fix_applog_custom_header_empty")
/* renamed from: X.01Dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C339401Dh {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01D0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("fix_applog_custom_header_empty", "com/ss/android/ugc/aweme/experiment/FixAppLogCustomHeaderEmpty", "default", false));
        }
    });
}
