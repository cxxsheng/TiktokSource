package com.bytedance.android.ec.core.clientai.feature.cloud;

import X.C346930Dc8;
import Y.ACallableS9S1000000_23;
import Y.AConsumerS124S0100000_37;
import Y.AFunctionS469S0100000_37;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CloudFeatureCenterManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(6));

    public static void LIZ(String features) {
        Intrinsics.checkNotNullParameter(features, "features");
        if (((C346930Dc8) LIZ.getValue()).LIZIZ() != 1) {
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ecom_feature_infra_CloudFeatureCenterManager"), "upload features[APPLOG] but config is not enabled", null, 2, null);
            return;
        }
        Disposable disposableSubscribe = Observable.fromCallable(new ACallableS9S1000000_23(features, 0)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS124S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(1), 4), new AConsumerS124S0100000_37(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.core.clientai.feature.cloud.CloudFeatureCenterManager$uploadFeaturesThroughAppLog$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra_CloudFeatureCenterManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("upload features[APPLOG] failed, error = ");
                sb.append(th2);
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                Intrinsics.checkNotNull(th2);
                ECExceptionMonitor.ensureNotReachHere(th2);
                return Unit.INSTANCE;
            }
        }, 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.globalScope(disposableSubscribe);
    }

    public static void LIZIZ(String features) {
        Intrinsics.checkNotNullParameter(features, "features");
        if (((C346930Dc8) LIZ.getValue()).LIZJ() != 1) {
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ecom_feature_infra_CloudFeatureCenterManager"), "upload features[SERVER] but config is not enabled", null, 2, null);
            return;
        }
        Disposable disposableSubscribe = Observable.fromCallable(new ACallableS9S1000000_23(features, 1)).flatMap(new AFunctionS469S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(2), 0)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS124S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(3), 4), new AConsumerS124S0100000_37(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.ec.core.clientai.feature.cloud.CloudFeatureCenterManager$uploadFeaturesThroughServer$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom_feature_infra_CloudFeatureCenterManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("upload features failed, error = ");
                sb.append(th2);
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                Intrinsics.checkNotNull(th2);
                ECExceptionMonitor.ensureNotReachHere(th2);
                return Unit.INSTANCE;
            }
        }, 4));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.globalScope(disposableSubscribe);
    }
}
