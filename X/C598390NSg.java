package X;

import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.store.common.param.StoreV2RequestParam;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.aggregate.AggregatePageTypes;
import com.bytedance.android.shopping.store.aggregate.datasource.ShopAggregatePageProductListDataSource;
import com.bytedance.android.shopping.store.aggregate.datasource.StoreAggregatePageProductListDataSource;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598390NSg extends AbstractC598490NSq {
    public final StoreV2RequestParam LIZ;
    public final StoreV2ProductListResponseVO LIZIZ;
    public final C602430NdG<List<C598460NSn>> LIZJ;
    public final C602430NdG<List<C0NR5>> LIZLLL;
    public final QLiveData<LoadStatus> LJ;
    public final C602430NdG<String> LJFF;
    public final C602430NdG<C0NS0> LJI;
    public final String LJII;
    public final IDisposableScope LJIIIIZZ;
    public final Function1<StoreV2ProductListResponseVO, Unit> LJIIIZ;
    public final QLiveData<C0NST<StoreV2ProductItemVO>> LJIIJ;

    @Override // X.C1AJ9
    public final C1AJ8<Integer, StoreV2ProductItemVO> LIZ() {
        C0NST<StoreV2ProductItemVO> storeAggregatePageProductListDataSource;
        boolean zAreEqual = Intrinsics.areEqual(this.LJII, AggregatePageTypes.FOLLOW_COUPON.getType());
        if (zAreEqual) {
            storeAggregatePageProductListDataSource = new ShopAggregatePageProductListDataSource(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJIIIIZZ, this.LJIIIZ, this.LJI);
        } else if (!zAreEqual) {
            storeAggregatePageProductListDataSource = new StoreAggregatePageProductListDataSource(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Intrinsics.areEqual(this.LJII, AggregatePageTypes.CLASSIFICATION.getType()), this.LJIIIIZZ, this.LJIIIZ, this.LJI);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.LJIIJ.postValue(storeAggregatePageProductListDataSource);
        return storeAggregatePageProductListDataSource;
    }

    public C598390NSg(StoreV2RequestParam reqParam, StoreV2ProductListResponseVO storeV2ProductListResponseVO, C602430NdG c602430NdG, C602430NdG c602430NdG2, QLiveData loadStatus, C602430NdG c602430NdG3, C602430NdG c602430NdG4, String str, ShopAggregatePageProductViewModel disposableScope, Function1 function1) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = reqParam;
        this.LIZIZ = storeV2ProductListResponseVO;
        this.LIZJ = c602430NdG;
        this.LIZLLL = c602430NdG2;
        this.LJ = loadStatus;
        this.LJFF = c602430NdG3;
        this.LJI = c602430NdG4;
        this.LJII = str;
        this.LJIIIIZZ = disposableScope;
        this.LJIIIZ = function1;
        this.LJIIJ = new QLiveData<>();
    }
}
