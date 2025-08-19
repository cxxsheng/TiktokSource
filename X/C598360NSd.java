package X;

import Y.AConsumerS101S0100000_14;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.store.common.param.StoreV2RequestParam;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.store.repository.api.StoreSearchV3Api;
import com.bytedance.android.shopping.store.repository.dto.StoreV3SearchResponseExpDTO;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598360NSd extends AbstractC598370NSe {
    public final StoreV2RequestParam LJIIJJI;
    public final Gson LJIIL;

    @Override // X.C0NST
    public final void LJIILJJIL(PositionalDataSource.LoadRangeParams params, C0NS3<AbstractC10715040w> callback) {
        Integer customIdType;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LJIIJJI.getShowCoupon() && (customIdType = this.LJIIJJI.getCustomIdType()) != null && customIdType.intValue() == 1) {
            this.LJIIJJI.setCustomIds(null);
            this.LJIIJJI.setCustomIdType(null);
        }
        if (this.LJIIJJI.getHasMore()) {
            Disposable disposableSubscribe = LJIIZILJ(params.loadSize, this.LJIIJJI.getSearchId(), this.LJIIJJI.getCursor(), null).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14((C0NS3) callback, (C0NS3<AbstractC10715040w>) this, (C598360NSd) params, (PositionalDataSource.LoadRangeParams) 40), 71), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NS3<StoreV2ProductItemVO>) 340), 71));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, this.LJII);
            return;
        }
        callback.LIZ(new ArrayList());
    }

    @Override // X.C0NST
    public final void LJIILIIL(PositionalDataSource.LoadInitialParams params, C0NSU<AbstractC10715040w> callback) {
        Integer customIdType;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LJIIJJI.getShowCoupon() && (customIdType = this.LJIIJJI.getCustomIdType()) != null && customIdType.intValue() == 1) {
            this.LJIIJJI.setCustomIds(null);
            this.LJIIJJI.setCustomIdType(null);
        }
        C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search_result", "request_start");
        String currentBcmChain = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCurrentBcmChain();
        if (!C337620D5h.LIZJ(currentBcmChain)) {
            currentBcmChain = null;
        }
        Disposable disposableSubscribe = LJIIZILJ(params.pageSize, null, 0L, currentBcmChain).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(this, (C598360NSd) callback, (C0NSU<AbstractC10715040w>) 75), 71), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NSU<StoreV2ProductItemVO>) 341), 71));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LJII);
    }

    public final Observable LJIIZILJ(long j, String str, Long l, String str2) {
        long jLongValue;
        int i;
        StoreSearchV3Api.LIZ.getClass();
        StoreSearchV3Api storeSearchV3Api = C0E4U.LIZIZ;
        if (storeSearchV3Api != null) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            int size = this.LJIIJJI.getSize();
            String keyWord = this.LJIIJJI.getKeyWord();
            String secShopId = this.LJIIJJI.getSecShopId();
            String id = String.valueOf(this.LJIIJJI.getSortType());
            Integer sort = this.LJIIJJI.getSort();
            Intrinsics.checkNotNullParameter(id, "id");
            String json = null;
            if (sort != null) {
                if (sort.intValue() == 0) {
                    i = 2;
                } else if (sort.intValue() == 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                json = GsonProtectorUtils.toJson(this.LJIIL, new C01P6(new C01P5(id, i)));
            }
            Observable<StoreV3SearchResponseExpDTO> searchV3ProductList = storeSearchV3Api.getSearchV3ProductList(jLongValue, size, keyWord, str, secShopId, json, "store_page", this.LJIIJJI.getSearchSource(), 1, "ecom_goods_shop", (String) this.LJIIJJI.getPassThroughParam("pass_through_api"), str2);
            if (searchV3ProductList != null) {
                return searchV3ProductList;
            }
        }
        Observable observableError = Observable.error(new Throwable("ECNetworkService not init"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C598360NSd(StoreV2RequestParam reqParam, C602430NdG<List<C598460NSn>> c602430NdG, C602430NdG<List<C0NR5>> c602430NdG2, QLiveData<LoadStatus> loadStatus, C602430NdG<String> c602430NdG3, IDisposableScope disposableScope, Function1<? super StoreV2ProductListResponseVO, Unit> function1) {
        super(reqParam, c602430NdG, c602430NdG2, loadStatus, c602430NdG3, disposableScope, function1);
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LJIIJJI = reqParam;
        this.LJIIL = new Gson();
    }
}
