package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.experiment.AppLogDBExceptionOptConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("app_log_db_exception_opt")
/* renamed from: X.01Ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C352301Ig {

    @Group(isDefault = true, value = "default")
    public static final AppLogDBExceptionOptConfig LIZ = new AppLogDBExceptionOptConfig(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01If
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("applog_monitor_repo", 1);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: X.01Ih
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                AppLogDBExceptionOptConfig appLogDBExceptionOptConfig = C352301Ig.LIZ;
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                AppLogDBExceptionOptConfig appLogDBExceptionOptConfig2 = C352301Ig.LIZ;
                Object objLJII = c385001UvLJ.LJII("app_log_db_exception_opt", "com/ss/android/ugc/aweme/experiment/AppLogDBExceptionOpt", AppLogDBExceptionOptConfig.class, appLogDBExceptionOptConfig2, "ExpGroup2");
                T t2 = appLogDBExceptionOptConfig2;
                if (objLJII != null) {
                    t2 = objLJII;
                }
                callResult.value = t2;
            }
            return callScope.getCallResult().value;
        }
    });

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final void LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
