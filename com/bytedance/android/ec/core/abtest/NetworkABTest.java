package com.bytedance.android.ec.core.abtest;

import X.C23466091h;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes45.dex */
public final class NetworkABTest {
    public static final Lazy LIZ;
    public static final AtomicBoolean LIZIZ;
    public static final API LIZJ;
    public static final Lazy LIZLLL;

    public interface API {
        @GET
        Object getApi(@Url String str, @QueryMap Map<String, String> map, Continuation<? super Map<String, ? extends Object>> continuation);

        @POST
        Object postApi(@Url String str, @Body Map<String, String> map, Continuation<? super Map<String, ? extends Object>> continuation);
    }

    public static C23466091h LIZIZ() {
        return (C23466091h) LIZ.getValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(3));
        LIZIZ = new AtomicBoolean(true);
        LIZJ = (API) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", API.class);
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(4));
    }

    public static Object LIZJ(Continuation continuation) {
        if (!LIZIZ.compareAndSet(true, false)) {
            return Unit.INSTANCE;
        }
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new NetworkABTest$onNetworkTest$2(null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public static Map LIZ(int i, String str) {
        if (i <= 0) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = 1;
        while (true) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("empty_K");
            sb.append(i2);
            linkedHashMap.put(StringBuilderCache.release(sb), str);
            if (i2 != i) {
                i2++;
            } else {
                return linkedHashMap;
            }
        }
    }
}
