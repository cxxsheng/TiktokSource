package com.bytedance.android.ec.core.hybrid.prefetch;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.prefetch.EcRegisterDynamicCP;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.android.ec.core.hybrid.prefetch.EcPreloadDynamicCP$getResourceAndDecode$job$1", f = "EcPreloadDynamicCP.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class EcPreloadDynamicCP$getResourceAndDecode$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $dynamicUrl;
    public final /* synthetic */ long $getResourceStart;
    public final /* synthetic */ EcRegisterDynamicCP $lifecycle;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcPreloadDynamicCP$getResourceAndDecode$job$1(String str, EcRegisterDynamicCP ecRegisterDynamicCP, long j, Continuation<? super EcPreloadDynamicCP$getResourceAndDecode$job$1> continuation) {
        super(2, continuation);
        this.$dynamicUrl = str;
        this.$lifecycle = ecRegisterDynamicCP;
        this.$getResourceStart = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcPreloadDynamicCP$getResourceAndDecode$job$1(this.$dynamicUrl, this.$lifecycle, this.$getResourceStart, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
            if (liveForest != null) {
                String str = this.$dynamicUrl;
                RequestParams requestParams = new RequestParams(null, 1, null);
                final EcRegisterDynamicCP ecRegisterDynamicCP = this.$lifecycle;
                final String str2 = this.$dynamicUrl;
                final long j = this.$getResourceStart;
                liveForest.fetchResourceAsync(str, requestParams, new Function1<Response, Unit>() { // from class: com.bytedance.android.ec.core.hybrid.prefetch.EcPreloadDynamicCP$getResourceAndDecode$job$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                        final Response response2 = response;
                        Intrinsics.checkNotNullParameter(response2, "response");
                        Lazy lazy = EcPreloadDynamicCP.LIZ;
                        final EcRegisterDynamicCP ecRegisterDynamicCP2 = ecRegisterDynamicCP;
                        final String str3 = str2;
                        final long j2 = j;
                        Runnable runnable = new Runnable() { // from class: X.0N62
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte[] bArrProvideBytes = response2.provideBytes();
                                if (bArrProvideBytes != null && bArrProvideBytes.length != 0) {
                                    EcRegisterDynamicCP ecRegisterDynamicCP3 = ecRegisterDynamicCP2;
                                    String url = str3;
                                    long j3 = j2;
                                    ecRegisterDynamicCP3.getClass();
                                    Intrinsics.checkNotNullParameter(url, "url");
                                    if (ecRegisterDynamicCP3.LJI > 0) {
                                        ecRegisterDynamicCP3.LIZJ(-5, url, false);
                                        return;
                                    }
                                    ecRegisterDynamicCP3.LIZLLL = j3;
                                    ecRegisterDynamicCP3.LJ = System.currentTimeMillis();
                                    TemplateBundle templateBundleFromTemplate = TemplateBundle.fromTemplate(bArrProvideBytes);
                                    ecRegisterDynamicCP3.LJFF = System.currentTimeMillis();
                                    if (url.length() == 0) {
                                        return;
                                    }
                                    ecRegisterDynamicCP3.LIZ = url;
                                    ecRegisterDynamicCP3.LIZIZ = templateBundleFromTemplate;
                                    if (templateBundleFromTemplate != null) {
                                        return;
                                    }
                                    ecRegisterDynamicCP3.LIZJ(-3, url, false);
                                    return;
                                }
                                ecRegisterDynamicCP2.LIZJ(-2, str3, false);
                            }
                        };
                        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                            runnable.run();
                        } else {
                            final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EcPreloadDynamicCP$runOnDefaultThread$job$1(runnable, null), 2, null);
                            NativePrefetchUtil.INSTANCE.getClass();
                            NativePrefetchUtil.LIZJ.postDelayed(new Runnable() { // from class: X.0LPo
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                                }
                            }, 2000L);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
