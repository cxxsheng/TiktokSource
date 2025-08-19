package X;

import Y.AConsumerS128S0100000_41;
import Y.AFunctionS474S0100000_42;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.sidebar.OrderSideBarApi;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185791AZq implements InterfaceC2185761AZn {
    public final OrderSideBarApi LIZ;

    public C2185791AZq() {
        OrderSideBarApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ec.ecombdapi.com").build().create(OrderSideBarApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        OrderSideBarApi api = (OrderSideBarApi) objCreate;
        Intrinsics.checkNotNullParameter(api, "api");
        this.LIZ = api;
    }

    @Override // X.InterfaceC2185761AZn
    public final Single LIZ(long j, int i) {
        Single<R> map = this.LIZ.getOrderLogisticsMessage(j, i, "left_side_bar").map(new AFunctionS474S0100000_42(AFLambdaS405S0000000_46.get$arr$(105), 38));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC2185761AZn
    public final void LIZIZ(int i, long j) {
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markOrderLogisticsRead, userId: ");
        sb.append(j);
        sb.append(", appId: ");
        sb.append(i);
        eCALogService.logINFO("OrderSideBarRepository", StringBuilderCache.release(sb));
        this.LIZ.markOrderLogisticsRead(j, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS382S0000000_24.get$arr$(70), 68), new AConsumerS128S0100000_41((Function1) AFLambdaS378S0000000_20.get$arr$(73), 68));
    }
}
