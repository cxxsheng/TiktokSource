package com.bytedance.android.ec.core.hybrid.prefetch;

import android.net.Uri;
import com.bytedance.vcloud.vctrace.BuildConfig;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch$startPrefetchWithMultipleConfig$job$1", f = "NativePrefetch.kt", i = {0, 0, 1, 1}, l = {189, BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {"channel", "i", "channel", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes7.dex */
public final class NativePrefetch$startPrefetchWithMultipleConfig$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $geckoTags;
    public final /* synthetic */ JSONObject $requestConfig;
    public final /* synthetic */ String $requestId;
    public final /* synthetic */ Uri $uri;
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ NativePrefetch this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePrefetch$startPrefetchWithMultipleConfig$job$1(List<String> list, NativePrefetch nativePrefetch, Uri uri, String str, JSONObject jSONObject, Continuation<? super NativePrefetch$startPrefetchWithMultipleConfig$job$1> continuation) {
        super(2, continuation);
        this.$geckoTags = list;
        this.this$0 = nativePrefetch;
        this.$uri = uri;
        this.$requestId = str;
        this.$requestConfig = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativePrefetch$startPrefetchWithMultipleConfig$job$1(this.$geckoTags, this.this$0, this.$uri, this.$requestId, this.$requestConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0041 -> B:7:0x001e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0064 -> B:7:0x001e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch$startPrefetchWithMultipleConfig$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
