package X;

import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.store.common.param.StoreV2RequestParam;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultItemType;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC598370NSe extends C0NST<AbstractC10715040w> {
    public final StoreV2RequestParam LIZLLL;
    public final C602430NdG<List<C598460NSn>> LJ;
    public final C602430NdG<List<C0NR5>> LJFF;
    public final C602430NdG<String> LJI;
    public final IDisposableScope LJII;
    public final Function1<StoreV2ProductListResponseVO, Unit> LJIIIIZZ;
    public C10712040t LJIIIZ;
    public boolean LJIIJ;

    @Override // X.C0NST
    public final boolean LJIIL() {
        return !this.LJIIJ;
    }

    @Override // X.C1AJ8
    public final void LJFF() {
        this.LIZLLL.setFilterProductIds(null);
        this.LIZLLL.setCursor(0L);
        this.LJIIIZ = null;
        this.LIZLLL.setFirstInit(false);
        super.LJFF();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC598370NSe.LJIILL(java.lang.String):void");
    }

    public final List<AbstractC10715040w> LJIILLIIL(List<? extends StoreV2ProductItemVO> products, boolean z) {
        C0NUH c0nuh;
        Intrinsics.checkNotNullParameter(products, "products");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products, 10));
        for (final StoreV2ProductItemVO storeV2ProductItemVO : products) {
            if (z) {
                c0nuh = new C0NUH(storeV2ProductItemVO) { // from class: X.0NUI
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(SearchResultItemType.RECOMMENDED_RESULT, storeV2ProductItemVO);
                        Intrinsics.checkNotNullParameter(storeV2ProductItemVO, "storeV2ProductItemVO");
                    }
                };
            } else {
                c0nuh = new C0NUH(storeV2ProductItemVO) { // from class: X.0NUJ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(SearchResultItemType.SEARCH_RESULT, storeV2ProductItemVO);
                        Intrinsics.checkNotNullParameter(storeV2ProductItemVO, "storeV2ProductItemVO");
                    }
                };
            }
            arrayList.add(c0nuh);
        }
        List<AbstractC10715040w> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        C10712040t c10712040t = this.LJIIIZ;
        if (c10712040t != null) {
            if (!mutableList.isEmpty()) {
                mutableList.add(0, c10712040t);
            }
            this.LJIIIZ = null;
        }
        return mutableList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC598370NSe(StoreV2RequestParam reqParam, C602430NdG<List<C598460NSn>> c602430NdG, C602430NdG<List<C0NR5>> c602430NdG2, QLiveData<LoadStatus> loadStatus, C602430NdG<String> c602430NdG3, IDisposableScope disposableScope, Function1<? super StoreV2ProductListResponseVO, Unit> function1) {
        super(loadStatus);
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZLLL = reqParam;
        this.LJ = c602430NdG;
        this.LJFF = c602430NdG2;
        this.LJI = c602430NdG3;
        this.LJII = disposableScope;
        this.LJIIIIZZ = function1;
    }
}
