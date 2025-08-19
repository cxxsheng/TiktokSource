package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_size_pack_enable")
/* renamed from: X.01E9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01E9 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01DK
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("applog_size_pack_enable", "com/ss/android/ugc/aweme/experiment/AppLogSizePackEnable", "default", false));
        }
    });
}
