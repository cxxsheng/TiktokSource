package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("device_manager_finger")
/* renamed from: X.01Dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C340901Dw {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01DB
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("device_manager_finger", "com/ss/android/ugc/aweme/experiment/DeviceManagerFinger", "default", false));
        }
    });
}
