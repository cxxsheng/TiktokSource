package com.bytedance.android.live.player.utils;

import X.C0HNU;
import X.C0ZZ2;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class PlayerRequestHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(403));

    @JvmStatic
    public static final C0HNU LIZ(String url, Map map) {
        Call<TypedInput> call;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(map, "map");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerApi@");
        Lazy lazy = LIZ;
        sb.append(lazy.getValue());
        sb.append(" execute ");
        sb.append(url);
        C0ZZ2.LIZIZ(StringBuilderCache.release(sb));
        ILivePlayerApi iLivePlayerApi = (ILivePlayerApi) lazy.getValue();
        if (iLivePlayerApi != null && (call = iLivePlayerApi.get(url, map)) != null) {
            return new C0HNU(call);
        }
        return null;
    }
}
