package com.bytedance.android.live.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PbRequestCallAdapterV2<R, T> implements CallAdapter<R, T> {
    public static final Companion Companion = new Companion();
    public static PbAdapterConfig LIZJ = new PbAdapterConfig();
    public static final Map<String, String> LIZLLL = new ConcurrentHashMap();
    public static final Lazy<JSONObject> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(79));
    public final CallAdapter<R, T> LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.retrofit2.CallAdapter
    public final Type responseType() {
        Type typeResponseType = this.LIZ.responseType();
        Intrinsics.checkNotNullExpressionValue(typeResponseType, "responseType(...)");
        return typeResponseType;
    }

    public static final class Companion {
        public final void setSettingConfig(PbAdapterConfig pbAdapterConfig) {
            Intrinsics.checkNotNullParameter(pbAdapterConfig, "<set-?>");
            PbRequestCallAdapterV2.LIZJ = pbAdapterConfig;
        }
    }

    @JvmStatic
    public static final boolean isPbRequestEnabled(Request request) {
        String value;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        Header firstHeader = request.getFirstHeader("live_monitor_cost_call_adapter_key");
        if (firstHeader == null || (value = firstHeader.getValue()) == null) {
            value = "";
        }
        String str = (String) ((ConcurrentHashMap) LIZLLL).remove(value);
        if (str == null) {
            return false;
        }
        return LJ.getValue().optBoolean(str, Intrinsics.areEqual(str, "_global_switch"));
    }

    @Override // com.bytedance.retrofit2.CallAdapter
    /* renamed from: adapt */
    public final T adapt2(Call<R> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Request request = call.request();
        Map<String, String> map = LIZLLL;
        Companion companion = Companion;
        Intrinsics.checkNotNull(request);
        companion.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(request.getUrl());
        sb.append(", ");
        sb.append(request.getMethod());
        ((ConcurrentHashMap) map).put(StringBuilderCache.release(sb), this.LIZIZ);
        return this.LIZ.adapt2(call);
    }

    public PbRequestCallAdapterV2(CallAdapter<R, T> originAdapter, String switchType) {
        Intrinsics.checkNotNullParameter(originAdapter, "originAdapter");
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        this.LIZ = originAdapter;
        this.LIZIZ = switchType;
    }
}
