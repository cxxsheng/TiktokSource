package X;

import com.bytedance.locallife.live.goodsshelves.api.LiveGoodsShelvesApi;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ME, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ME {
    public final HashMap<String, Object> LIZ;
    public final LiveGoodsShelvesApi LIZIZ;
    public final C2321541FnJ LIZJ;
    public final Function1<String, Map<String, Object>> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C02ME(HashMap<String, Object> data, LiveGoodsShelvesApi api, C2321541FnJ targetView, Function1<? super String, ? extends Map<String, Object>> parseHandler) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(parseHandler, "parseHandler");
        this.LIZ = data;
        this.LIZIZ = api;
        this.LIZJ = targetView;
        this.LIZLLL = parseHandler;
    }
}
