package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.common.result.RefreshTrigger;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gl0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182070gl0 extends C1182040gkx {
    public final QLiveData<Boolean> C = new QLiveData<>();
    public final QLiveData<Boolean> D = new QLiveData<>();

    public C1182070gl0() {
        String address$default = IECSearchAddressService.DefaultImpls.getAddress$default(ECSearchAddressService.INSTANCE, null, "a1128.b97426.c0.d0", "xiaodian.supermarket_pop", 1, null);
        address$default = address$default == null ? this.z : address$default;
        Intrinsics.checkNotNullParameter(address$default, "<set-?>");
        this.z = address$default;
    }

    @Override // X.C1182040gkx
    public final void Yk1(ECSearchRequestParam requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        requestParam.instantAddress = this.z;
    }

    @Override // X.C1182040gkx
    public final void el1(RefreshTrigger refresh) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        this.C.postValue(Boolean.TRUE);
        super.el1(refresh);
        this.D.postValue(Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    @Override // X.C1182040gkx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void jl1(int r7, com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r8) {
        /*
            r6 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.jl1(r7, r8)
            com.ss.android.ugc.aweme.discover.commodity.api.InstantInfo r0 = r8.getInstantInfo()
            if (r0 == 0) goto L27
            java.lang.String r1 = r0.getInstantAddress()
            if (r1 == 0) goto L27
            java.lang.String r0 = r6.z
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L27
            com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService r0 = com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService.INSTANCE
            r2 = 0
            r4 = 6
            r5 = 0
            r3 = r2
            com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService.DefaultImpls.setAddress$default(r0, r1, r2, r3, r4, r5)
            r6.z = r1
        L27:
            java.util.List r0 = r8.getItems()
            r2 = 2
            if (r0 == 0) goto L73
            int r0 = r0.size()
            if (r0 != r2) goto L7d
            java.util.List r1 = r8.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = (com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity) r0
            java.lang.Integer r0 = r0.getResultType()
            if (r0 == 0) goto L7d
            int r1 = r0.intValue()
            r0 = 22
            if (r1 != r0) goto L7d
            java.util.List r1 = r8.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 1
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = (com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity) r0
            java.lang.Integer r0 = r0.getResultType()
            if (r0 == 0) goto L7d
            int r1 = r0.intValue()
            r0 = 48
            if (r1 != r0) goto L7d
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r6.D
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.postValue(r0)
        L73:
            if (r7 != r2) goto L7c
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r6.C
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.postValue(r0)
        L7c:
            return
        L7d:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r6.D
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.postValue(r0)
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1182070gl0.jl1(int, com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse):void");
    }
}
