package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.live.goodsshelves.api.GetServerTimeInterceptor;
import com.ss.android.ugc.aweme.live.goodsshelves.api.LiveGoodsShelvesApi;
import com.ss.android.ugc.aweme.live.goodsshelves.api.LiveLocalLifeALogInterceptor;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293920jfP {
    public static final /* synthetic */ C1293920jfP LIZ = new C1293920jfP();

    public static LiveGoodsShelvesApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").addInterceptors(CollectionsKt__CollectionsKt.listOf((Object[]) new Interceptor[]{new GetServerTimeInterceptor(), new LiveLocalLifeALogInterceptor()})).build().create(LiveGoodsShelvesApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LiveGoodsShelvesApi) objCreate;
    }
}
