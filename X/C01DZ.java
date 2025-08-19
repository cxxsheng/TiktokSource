package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_batch_interval")
/* renamed from: X.01DZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01DZ {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZJ(CameraPositionSearchWaitTime.DEFAULT, "applog_batch_interval", "com/ss/android/ugc/aweme/experiment/AppLogProcessInterval", "default"));
        }
    });
}
