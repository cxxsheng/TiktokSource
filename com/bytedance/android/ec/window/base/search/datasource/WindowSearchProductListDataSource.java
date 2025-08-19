package com.bytedance.android.ec.window.base.search.datasource;

import X.C04FL;
import X.C04FM;
import X.C0NRE;
import X.C0NS4;
import X.C0NSW;
import X.C0NSX;
import X.C0NT3;
import X.C0NUM;
import X.C337620D5h;
import X.C612650Ntk;
import Y.AConsumerS101S0100000_14;
import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO;
import com.bytedance.android.ec.window.base.search.datasource.WindowSearchProductListDataSource;
import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultItemType;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class WindowSearchProductListDataSource extends C0NSX<C04FM> {
    public final WindowV2RequestParam LIZLLL;
    public final C612650Ntk<List<C0NT3>> LJ;
    public final C612650Ntk<List<C0NRE>> LJFF;
    public final C612650Ntk<String> LJI;
    public final IDisposableScope LJII;
    public final Function1<WindowV2ProductListResponseVO, Unit> LJIIIIZZ;
    public int LJIIIZ;
    public C04FL LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;

    public abstract Observable LJIIZILJ(long j, Long l);

    public abstract Observable LJIJ(long j, String str, Long l, String str2);

    @Override // X.C1AJ8
    public final void LJFF() {
        this.LJIIIZ = 0;
        String str = this.LJIIJJI;
        if (str != null) {
            this.LIZLLL.setKeyWord(str);
        }
        this.LIZLLL.setFilterProductIds(null);
        this.LIZLLL.setCursor(0L);
        this.LJIIJ = null;
        this.LIZLLL.setFirstInit(false);
        super.LJFF();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.search.datasource.WindowSearchProductListDataSource.LJIILLIIL(java.lang.String):void");
    }

    @Override // X.C0NSX
    public final void LJIIL(PositionalDataSource.LoadInitialParams params, C0NSW<C04FM> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String currentBcmChain = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCurrentBcmChain();
        if (!C337620D5h.LIZJ(currentBcmChain)) {
            currentBcmChain = null;
        }
        Disposable disposableSubscribe = LJIJ(params.pageSize, null, 0L, currentBcmChain).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(this, (WindowSearchProductListDataSource) callback, (C0NSW<C04FM>) 5), 13), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NSW<C04FM>) 42), 13));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LJII);
    }

    public final List<C04FM> LJIJI(List<? extends WindowV2ProductItemVO> products, boolean z) {
        C0NUM c0num;
        Intrinsics.checkNotNullParameter(products, "products");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products, 10));
        for (final WindowV2ProductItemVO windowV2ProductItemVO : products) {
            if (z) {
                c0num = new C0NUM(windowV2ProductItemVO) { // from class: X.0NUK
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(WindowSearchResultItemType.RECOMMENDED_RESULT, windowV2ProductItemVO);
                        Intrinsics.checkNotNullParameter(windowV2ProductItemVO, "storeV2ProductItemVO");
                    }
                };
            } else {
                c0num = new C0NUM(windowV2ProductItemVO) { // from class: X.0NUL
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(WindowSearchResultItemType.SEARCH_RESULT, windowV2ProductItemVO);
                        Intrinsics.checkNotNullParameter(windowV2ProductItemVO, "storeV2ProductItemVO");
                    }
                };
            }
            arrayList.add(c0num);
        }
        List<C04FM> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        C04FL c04fl = this.LJIIJ;
        if (c04fl != null) {
            if (!mutableList.isEmpty()) {
                mutableList.add(0, c04fl);
            }
            this.LJIIJ = null;
        }
        return mutableList;
    }

    @Override // X.C0NSX
    public final void LJIILIIL(PositionalDataSource.LoadRangeParams params, C0NS4<C04FM> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZLLL.getHasMore()) {
            boolean z = true;
            if ((this.LJIIIZ & 1) != 1) {
                z = false;
            }
            if (z) {
                if (this.LJIIL) {
                    this.LJIIL = false;
                }
                Disposable disposableSubscribe = LJIIZILJ(params.loadSize, this.LIZLLL.getCursor()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14((C0NS4) callback, (C0NS4<C04FM>) this, (WindowSearchProductListDataSource) params, (PositionalDataSource.LoadRangeParams) 2), 13), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NS4<C04FM>) 40), 13));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                DisposableScopeKt.addTo(disposableSubscribe, this.LJII);
                return;
            }
            Disposable disposableSubscribe2 = LJIJ(params.loadSize, this.LIZLLL.getSearchId(), this.LIZLLL.getCursor(), null).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14((C0NS4) callback, (C0NS4<C04FM>) this, (WindowSearchProductListDataSource) params, (PositionalDataSource.LoadRangeParams) 3), 13), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (C0NS4<C04FM>) 41), 13));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe2, this.LJII);
            return;
        }
        callback.LIZ(new ArrayList());
    }

    public final void LJIILJJIL(WindowV2ProductListResponseVO response, PositionalDataSource.LoadRangeParams params, C0NS4<C04FM> callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Function1<WindowV2ProductListResponseVO, Unit> function1 = this.LJIIIIZZ;
        if (function1 != null) {
            function1.invoke(response);
        }
        boolean z2 = true;
        if (!response.getProducts().isEmpty()) {
            int i = this.LJIIIZ;
            if ((i & 1) == 1 && (i & 2) != 2) {
                this.LJIIIZ = i | 2;
                if (params.startPosition == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.LJIIJ = new C04FL(z, true);
            }
        }
        List<WindowV2ProductItemVO> products = response.getProducts();
        String keyWord = this.LIZLLL.getKeyWord();
        if (keyWord != null && keyWord.length() != 0) {
            z2 = false;
        }
        callback.LIZ(LJIJI(products, z2));
        this.LIZLLL.setHasMore(response.getHasMore());
        this.LIZLLL.setCursor(Long.valueOf(response.getCursor()));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO r11, X.C0NSW<X.C04FM> r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.search.datasource.WindowSearchProductListDataSource.LJIILL(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO, X.0NSW, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WindowSearchProductListDataSource(WindowV2RequestParam reqParam, C612650Ntk<List<C0NT3>> c612650Ntk, C612650Ntk<List<C0NRE>> c612650Ntk2, final QLiveData<WindowLoadStatus> loadStatus, C612650Ntk<String> c612650Ntk3, IDisposableScope disposableScope, Function1<? super WindowV2ProductListResponseVO, Unit> function1) {
        new PositionalDataSource<V>(loadStatus) { // from class: X.0NSX
            public final QLiveData<WindowLoadStatus> LIZJ;

            public abstract void LJIIL(PositionalDataSource.LoadInitialParams loadInitialParams, C0NSW<V> c0nsw);

            public abstract void LJIILIIL(PositionalDataSource.LoadRangeParams loadRangeParams, C0NS4<V> c0ns4);

            {
                Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                this.LIZJ = loadStatus;
            }

            @Override // androidx.paging.PositionalDataSource
            public final void LJIIJ(PositionalDataSource.LoadInitialParams params, PositionalDataSource.LoadInitialCallback<V> callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.LIZJ.postValue(WindowLoadStatus.Initialize);
                QLiveData<WindowLoadStatus> loadStatus2 = this.LIZJ;
                Intrinsics.checkNotNullParameter(loadStatus2, "loadStatus");
                LJIIL(params, new C0NSW<>((C1AJG) callback, loadStatus2));
            }

            @Override // androidx.paging.PositionalDataSource
            public final void LJIIJJI(PositionalDataSource.LoadRangeParams params, PositionalDataSource.LoadRangeCallback<V> callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!((WindowSearchProductListDataSource) this).LJIIL) {
                    this.LIZJ.postValue(WindowLoadStatus.LoadMoreIn);
                }
                QLiveData<WindowLoadStatus> loadStatus2 = this.LIZJ;
                Intrinsics.checkNotNullParameter(loadStatus2, "loadStatus");
                LJIILIIL(params, new C0NS4<>((C1AJI) callback, loadStatus2));
            }
        };
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZLLL = reqParam;
        this.LJ = c612650Ntk;
        this.LJFF = c612650Ntk2;
        this.LJI = c612650Ntk3;
        this.LJII = disposableScope;
        this.LJIIIIZZ = function1;
    }
}
