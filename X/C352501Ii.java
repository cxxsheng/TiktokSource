package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.experiment.AppLogMonitorConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("AppLogMonitorConfig")
/* renamed from: X.01Ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C352501Ii {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Ie
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("applog_monitor_repo", 1);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: X.01Ij
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                Lazy lazy = C352501Ii.LIZ;
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                AppLogMonitorConfig appLogMonitorConfig = C352501Ii.LIZJ;
                Object objLJII = c385001UvLJ.LJII("AppLogMonitorConfig", "com/ss/android/ugc/aweme/experiment/AppLogMonitorConfigExp", AppLogMonitorConfig.class, appLogMonitorConfig, "ExpGroup2");
                T t2 = appLogMonitorConfig;
                if (objLJII != null) {
                    t2 = objLJII;
                }
                callResult.value = t2;
            }
            return callScope.getCallResult().value;
        }
    });

    @Group(isDefault = true, value = "默认")
    public static final AppLogMonitorConfig LIZJ = new AppLogMonitorConfig();

    public static AppLogMonitorConfig LIZ() {
        return (AppLogMonitorConfig) LIZIZ.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final void LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
