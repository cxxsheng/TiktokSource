package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_size_pack_event_count")
/* renamed from: X.01EB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01EB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Ch
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, "applog_size_pack_event_count", "com/ss/android/ugc/aweme/experiment/AppLogSizePackEventCount", "default"));
        }
    });
}
