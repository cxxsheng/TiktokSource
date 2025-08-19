package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.experiment.AppLogEventForwardConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_event_forward")
/* renamed from: X.01CO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01CO {

    @Group(isDefault = true, value = "default")
    public static final AppLogEventForwardConfig LIZ = new AppLogEventForwardConfig(false, 100, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01CN
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            AppLogEventForwardConfig appLogEventForwardConfig = C01CO.LIZ;
            Object objLJII = c385001UvLJ.LJII("applog_event_forward", "com/ss/android/ugc/aweme/experiment/AppLogEventForwardAB", AppLogEventForwardConfig.class, appLogEventForwardConfig, "default");
            if (objLJII != null) {
                return objLJII;
            }
            return appLogEventForwardConfig;
        }
    });
}
