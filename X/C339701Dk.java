package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_enable_offset_install_info")
/* renamed from: X.01Dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C339701Dk {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01D3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("applog_enable_offset_install_info", "com/ss/android/ugc/aweme/experiment/AppLogEnableOffsetInstallInfo", "default", true));
        }
    });
}
