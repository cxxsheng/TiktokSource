package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.api.GetServerTimeInterceptor;
import com.bytedance.locallife.live.goodsshelves.api.LiveGoodsShelvesApi;
import com.bytedance.locallife.live.goodsshelves.api.LiveLocalLifeALogInterceptor;
import com.bytedance.retrofit2.intercept.Interceptor;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1GcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340211GcK {
    public static final /* synthetic */ C2340211GcK LIZ = new C2340211GcK();

    public static LiveGoodsShelvesApi LIZ() {
        return (LiveGoodsShelvesApi) HostServiceUtilsKt.LJJIJLIJ().LIZJ(LiveGoodsShelvesApi.class, "https://aweme.snssdk.com", CollectionsKt__CollectionsKt.listOf((Object[]) new Interceptor[]{new GetServerTimeInterceptor(), new LiveLocalLifeALogInterceptor()}));
    }
}
