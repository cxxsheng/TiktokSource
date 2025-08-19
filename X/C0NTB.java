package X;

import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO;
import com.bytedance.android.ec.window.base.search.datasource.WindowSearchProductListDataSource;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NTB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NTB extends C0NTF {
    public final WindowV2RequestParam LIZ;
    public final C612650Ntk<List<C0NT3>> LIZIZ;
    public final C612650Ntk<List<C0NRE>> LIZJ;
    public final QLiveData<WindowLoadStatus> LIZLLL;
    public final C612650Ntk<String> LJ;
    public final IDisposableScope LJFF;
    public final Function1<WindowV2ProductListResponseVO, Unit> LJI;
    public final QLiveData<C0NT9> LJII;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1AJ9
    public final C1AJ8<Integer, C04FM> LIZ() {
        final WindowV2RequestParam windowV2RequestParam = this.LIZ;
        final C612650Ntk<List<C0NT3>> c612650Ntk = this.LIZIZ;
        final C612650Ntk<List<C0NRE>> c612650Ntk2 = this.LIZJ;
        final QLiveData<WindowLoadStatus> qLiveData = this.LIZLLL;
        final C612650Ntk<String> c612650Ntk3 = this.LJ;
        final IDisposableScope iDisposableScope = this.LJFF;
        final Function1<WindowV2ProductListResponseVO, Unit> function1 = this.LJI;
        WindowSearchProductListDataSource windowSearchProductListDataSource = new WindowSearchProductListDataSource(windowV2RequestParam, c612650Ntk, c612650Ntk2, qLiveData, c612650Ntk3, iDisposableScope, function1) { // from class: X.0NT9
            public final WindowV2RequestParam LJIILIIL;

            /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
            @Override // com.bytedance.android.ec.window.base.search.datasource.WindowSearchProductListDataSource
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final io.reactivex.Observable LJIIZILJ(long r21, java.lang.Long r23) {
                /*
                    r20 = this;
                    X.0Ni4<com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType> r0 = com.bytedance.android.window.shop.home.tab.common.WindowConstDef.LIZ
                    boolean r2 = com.bytedance.android.window.shop.home.tab.common.WindowConstDef.LJIJJ
                    java.lang.String r1 = "pass_through_api"
                    r9 = r23
                    r10 = r21
                    r0 = r20
                    if (r2 == 0) goto L80
                    X.0NTE r2 = com.bytedance.android.ec.window.base.shop.WindowV2Api.LIZ
                    r2.getClass()
                    com.bytedance.android.ec.window.base.shop.WindowV2Api r3 = X.C0NTE.LIZJ
                    if (r3 == 0) goto L6f
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r4 = r2.getSecAuthorId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r5 = r2.getMaterialId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Long r6 = r2.getGoodsType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Long r7 = r2.getSortType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r8 = r2.getKeyWord()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r12 = r2.getTmpId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r13 = r2.getToken()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    boolean r2 = r2.isCustom()
                    java.lang.Boolean r14 = java.lang.Boolean.valueOf(r2)
                    java.lang.String r15 = "search"
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Object r1 = r2.getPassThroughParam(r1)
                    java.lang.String r1 = (java.lang.String) r1
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r17 = r2.getCustomIds()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Integer r18 = r2.getCustomIdType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r0 = r0.LJIILIIL
                    java.lang.String r19 = r0.getFilterProductIds()
                    r16 = r1
                    io.reactivex.Observable r1 = r3.getProductListSearchNewPath(r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19)
                L6d:
                    if (r1 != 0) goto L7f
                L6f:
                    java.lang.Throwable r1 = new java.lang.Throwable
                    java.lang.String r0 = "ECNetworkService not init"
                    r1.<init>(r0)
                    io.reactivex.Observable r1 = io.reactivex.Observable.error(r1)
                    java.lang.String r0 = "error(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                L7f:
                    return r1
                L80:
                    X.0NTE r2 = com.bytedance.android.ec.window.base.shop.WindowV2Api.LIZ
                    r2.getClass()
                    com.bytedance.android.ec.window.base.shop.WindowV2Api r3 = X.C0NTE.LIZIZ
                    if (r3 == 0) goto L6f
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r4 = r2.getSecAuthorId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r5 = r2.getMaterialId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Long r6 = r2.getGoodsType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Long r7 = r2.getSortType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r8 = r2.getKeyWord()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r12 = r2.getTmpId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r13 = r2.getToken()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    boolean r2 = r2.isCustom()
                    java.lang.Boolean r14 = java.lang.Boolean.valueOf(r2)
                    java.lang.String r15 = "search"
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Object r1 = r2.getPassThroughParam(r1)
                    java.lang.String r1 = (java.lang.String) r1
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r17 = r2.getCustomIds()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Integer r18 = r2.getCustomIdType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r0 = r0.LJIILIIL
                    java.lang.String r19 = r0.getFilterProductIds()
                    r16 = r1
                    io.reactivex.Observable r1 = r3.getProductListSearchExp(r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19)
                    goto L6d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0NT9.LJIIZILJ(long, java.lang.Long):io.reactivex.Observable");
            }

            /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
            @Override // com.bytedance.android.ec.window.base.search.datasource.WindowSearchProductListDataSource
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final io.reactivex.Observable LJIJ(long r21, java.lang.String r23, java.lang.Long r24, java.lang.String r25) {
                /*
                    r20 = this;
                    X.0Ni4<com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType> r0 = com.bytedance.android.window.shop.home.tab.common.WindowConstDef.LIZ
                    boolean r2 = com.bytedance.android.window.shop.home.tab.common.WindowConstDef.LJIJJ
                    java.lang.String r1 = "pass_through_api"
                    r19 = 0
                    r9 = r24
                    r10 = r21
                    r0 = r20
                    if (r2 == 0) goto L7c
                    X.0NTE r2 = com.bytedance.android.ec.window.base.shop.WindowV2Api.LIZ
                    r2.getClass()
                    com.bytedance.android.ec.window.base.shop.WindowV2Api r3 = X.C0NTE.LIZJ
                    if (r3 == 0) goto L6b
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r4 = r2.getSecAuthorId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r5 = r2.getMaterialId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Long r6 = r2.getGoodsType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Long r7 = r2.getSortType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r8 = r2.getKeyWord()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r12 = r2.getTmpId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r13 = r2.getToken()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    boolean r2 = r2.isCustom()
                    java.lang.Boolean r14 = java.lang.Boolean.valueOf(r2)
                    java.lang.String r15 = "search"
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Object r1 = r2.getPassThroughParam(r1)
                    java.lang.String r1 = (java.lang.String) r1
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r17 = r2.getCustomIds()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r0 = r0.LJIILIIL
                    java.lang.Integer r18 = r0.getCustomIdType()
                    r16 = r1
                    io.reactivex.Observable r1 = r3.getProductListSearchNewPath(r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19)
                L69:
                    if (r1 != 0) goto L7b
                L6b:
                    java.lang.Throwable r1 = new java.lang.Throwable
                    java.lang.String r0 = "ECNetworkService not init"
                    r1.<init>(r0)
                    io.reactivex.Observable r1 = io.reactivex.Observable.error(r1)
                    java.lang.String r0 = "error(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                L7b:
                    return r1
                L7c:
                    X.0NTE r2 = com.bytedance.android.ec.window.base.shop.WindowV2Api.LIZ
                    r2.getClass()
                    com.bytedance.android.ec.window.base.shop.WindowV2Api r3 = X.C0NTE.LIZIZ
                    if (r3 == 0) goto L6b
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r4 = r2.getSecAuthorId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r5 = r2.getMaterialId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Long r6 = r2.getGoodsType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Long r7 = r2.getSortType()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r8 = r2.getKeyWord()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r12 = r2.getTmpId()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r13 = r2.getToken()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    boolean r2 = r2.isCustom()
                    java.lang.Boolean r14 = java.lang.Boolean.valueOf(r2)
                    java.lang.String r15 = "search"
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.Object r1 = r2.getPassThroughParam(r1)
                    java.lang.String r1 = (java.lang.String) r1
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r2 = r0.LJIILIIL
                    java.lang.String r17 = r2.getCustomIds()
                    com.bytedance.android.ec.window.base.common.param.WindowV2RequestParam r0 = r0.LJIILIIL
                    java.lang.Integer r18 = r0.getCustomIdType()
                    r16 = r1
                    io.reactivex.Observable r1 = r3.getProductListSearchExp(r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r18, r19)
                    goto L69
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0NT9.LJIJ(long, java.lang.String, java.lang.Long, java.lang.String):io.reactivex.Observable");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(windowV2RequestParam, c612650Ntk, c612650Ntk2, qLiveData, c612650Ntk3, iDisposableScope, function1);
                Intrinsics.checkNotNullParameter(windowV2RequestParam, "reqParam");
                Intrinsics.checkNotNullParameter(qLiveData, "loadStatus");
                Intrinsics.checkNotNullParameter(iDisposableScope, "disposableScope");
                this.LJIILIIL = windowV2RequestParam;
            }
        };
        this.LJII.postValue(windowSearchProductListDataSource);
        return windowSearchProductListDataSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0NTB(WindowV2RequestParam reqParam, C612650Ntk<List<C0NT3>> c612650Ntk, C612650Ntk<List<C0NRE>> c612650Ntk2, QLiveData<WindowLoadStatus> loadStatus, C612650Ntk<String> c612650Ntk3, IDisposableScope disposableScope, Function1<? super WindowV2ProductListResponseVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = reqParam;
        this.LIZIZ = c612650Ntk;
        this.LIZJ = c612650Ntk2;
        this.LIZLLL = loadStatus;
        this.LJ = c612650Ntk3;
        this.LJFF = disposableScope;
        this.LJI = function1;
        this.LJII = new QLiveData<>();
    }
}
