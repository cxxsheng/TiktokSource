package com.bytedance.android.gamecp.common.network.networklib;

import X.C780080Uc7;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.client.Request;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PbRequestCallAdapter<R, T> implements CallAdapter<R, T> {
    public static C780080Uc7 LIZJ = new C780080Uc7("");
    public static final Map<String, String> LIZLLL = new ConcurrentHashMap();
    public static final Lazy<JSONObject> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(66));
    public final CallAdapter<R, T> LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.retrofit2.CallAdapter
    public final Type responseType() {
        Type typeResponseType = this.LIZ.responseType();
        Intrinsics.checkNotNullExpressionValue(typeResponseType, "responseType(...)");
        return typeResponseType;
    }

    @Override // com.bytedance.retrofit2.CallAdapter
    /* renamed from: adapt */
    public final T adapt2(Call<R> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Request request = call.request();
        Map<String, String> map = LIZLLL;
        Intrinsics.checkNotNull(request);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(request.getUrl());
        sb.append(", ");
        sb.append(request.getMethod());
        ((ConcurrentHashMap) map).put(StringBuilderCache.release(sb), this.LIZIZ);
        return this.LIZ.adapt2(call);
    }

    public PbRequestCallAdapter(CallAdapter<R, T> originAdapter, String switchType) {
        Intrinsics.checkNotNullParameter(originAdapter, "originAdapter");
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        this.LIZ = originAdapter;
        this.LIZIZ = switchType;
    }
}
