package com.bytedance.android.ec.core.hybrid.prefetch;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch$startPrefetchWithMultipleConfig$job$1$2$1", f = "NativePrefetch.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class NativePrefetch$startPrefetchWithMultipleConfig$job$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ JSONObject $it;
    public final /* synthetic */ JSONObject $requestConfig;
    public final /* synthetic */ String $requestId;
    public final /* synthetic */ Uri $uri;
    public int label;
    public final /* synthetic */ NativePrefetch this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePrefetch$startPrefetchWithMultipleConfig$job$1$2$1(NativePrefetch nativePrefetch, JSONObject jSONObject, Uri uri, String str, JSONObject jSONObject2, Continuation<? super NativePrefetch$startPrefetchWithMultipleConfig$job$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = nativePrefetch;
        this.$it = jSONObject;
        this.$uri = uri;
        this.$requestId = str;
        this.$requestConfig = jSONObject2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativePrefetch$startPrefetchWithMultipleConfig$job$1$2$1(this.this$0, this.$it, this.$uri, this.$requestId, this.$requestConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start request thread is ");
            sb.append(ThreadMethodProxy.currentThread());
            String strRelease = StringBuilderCache.release(sb);
            nativePrefetchUtil.getClass();
            NativePrefetchUtil.LJIIJ("NativePrefetch", strRelease);
            this.this$0.LJJI(this.$it, this.$uri, 1, this.$requestId, this.$requestConfig);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
