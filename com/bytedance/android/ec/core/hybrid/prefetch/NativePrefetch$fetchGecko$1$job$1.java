package com.bytedance.android.ec.core.hybrid.prefetch;

import X.C0NIM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch$fetchGecko$1$job$1", f = "NativePrefetch.kt", i = {}, l = {227, 232, 236}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class NativePrefetch$fetchGecko$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Channel<JSONObject> $channel;
    public final /* synthetic */ String $configUrl;
    public final /* synthetic */ Response $response;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePrefetch$fetchGecko$1$job$1(Response response, String str, Channel<JSONObject> channel, Continuation<? super NativePrefetch$fetchGecko$1$job$1> continuation) {
        super(2, continuation);
        this.$response = response;
        this.$configUrl = str;
        this.$channel = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativePrefetch$fetchGecko$1$job$1(this.$response, this.$configUrl, this.$channel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                byte[] bArrProvideBytes = this.$response.provideBytes();
                if (bArrProvideBytes != null) {
                    Charset charsetForName = Charset.forName("utf-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    str = new String(bArrProvideBytes, charsetForName);
                } else {
                    str = null;
                }
                NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gecko resp is ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                nativePrefetchUtil.getClass();
                NativePrefetchUtil.LJIIJ("NativePrefetch", strRelease);
                if (str == null) {
                    C0NIM.LIZ(this.$configUrl, Boxing.boxInt(1002), "config is null", null);
                    NativePrefetchUtil.LJIIJ("NativePrefetch", "get from config error , json is null");
                    Channel<JSONObject> channel = this.$channel;
                    this.label = 1;
                    if (channel.send(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    NativePrefetchUtil.LJIIJ("NativePrefetch", "get from config success");
                    JSONObject jSONObject = new JSONObject(str);
                    Channel<JSONObject> channel2 = this.$channel;
                    this.label = 2;
                    if (channel2.send(jSONObject, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.pre3.NativePrefetch$fetchGecko$1$job$1", "invokeSuspend", "org/json/JSONException", ProfileManager.VERSION);
            C0NIM.LIZ(this.$configUrl, Boxing.boxInt(1003), "config is null", null);
            NativePrefetchUtil.INSTANCE.getClass();
            NativePrefetchUtil.LJIIJ("NativePrefetch", "config is not json");
            Channel<JSONObject> channel3 = this.$channel;
            this.label = 3;
            if (channel3.send(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
