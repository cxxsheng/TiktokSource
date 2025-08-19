package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.experiment.AppLogCommonParamsConfig;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("applog_common_params_ab")
/* renamed from: X.01RI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RI {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;

    @Group(isDefault = true, value = "默认")
    public static final AppLogCommonParamsConfig LIZJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: X.01RG
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CallScope callScope = new CallScope();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    Lazy lazy = C01RI.LIZ;
                    C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                    AppLogCommonParamsConfig appLogCommonParamsConfig = C01RI.LIZJ;
                    AppLogCommonParamsConfig appLogCommonParamsConfig2 = (AppLogCommonParamsConfig) c385001UvLJ.LJII("applog_common_params_ab", "com/ss/android/ugc/aweme/experiment/AppLogCommonParamsAB", AppLogCommonParamsConfig.class, appLogCommonParamsConfig, "ExpGroup2");
                    if (appLogCommonParamsConfig2 != null) {
                        appLogCommonParamsConfig = appLogCommonParamsConfig2;
                    }
                    callResult.value = Boolean.valueOf(appLogCommonParamsConfig.getEnabled());
                }
                return Boolean.valueOf(((Boolean) callScope.getCallResult().value).booleanValue());
            }
        });
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: X.01RH
            /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CallScope callScope = new CallScope();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    Lazy lazy = C01RI.LIZ;
                    C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                    AppLogCommonParamsConfig appLogCommonParamsConfig = C01RI.LIZJ;
                    AppLogCommonParamsConfig appLogCommonParamsConfig2 = (AppLogCommonParamsConfig) c385001UvLJ.LJII("applog_common_params_ab", "com/ss/android/ugc/aweme/experiment/AppLogCommonParamsAB", AppLogCommonParamsConfig.class, appLogCommonParamsConfig, "ExpGroup2");
                    if (appLogCommonParamsConfig2 != null) {
                        appLogCommonParamsConfig = appLogCommonParamsConfig2;
                    }
                    callResult.value = appLogCommonParamsConfig.getConfigJson();
                }
                return callScope.getCallResult().value;
            }
        });
        LIZJ = new AppLogCommonParamsConfig();
    }
}
