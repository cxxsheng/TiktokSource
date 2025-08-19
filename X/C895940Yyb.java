package X;

import Y.ACallableS116S0200000_21;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yyb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895940Yyb extends AbstractC897200Z1n<Aweme, SearchCommodityAggregateResponse> {
    public final List<Aweme> a;
    public volatile String b;

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return 7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((SearchCommodityAggregateResponse) t2).hasMore()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C895940Yyb(List<? extends Aweme> list) {
        this.a = list;
        ArrayList arrayList = new ArrayList();
        if (list != 0) {
            arrayList.addAll(list);
        }
        LJJLIIIJ(null, arrayList);
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    public final boolean checkParams(Object... param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.length > 1 && (param[1] instanceof C895970Yye)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        C895970Yye c895970Yye;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if ((obj instanceof C895970Yye) && (c895970Yye = (C895970Yye) obj) != null) {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS116S0200000_21(this, c895970Yye, 11), 0);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        C895970Yye c895970Yye;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        if ((obj instanceof C895970Yye) && (c895970Yye = (C895970Yye) obj) != null) {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS116S0200000_21(this, c895970Yye, 11), 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    @Override // X.AbstractC897200Z1n, X.C0G80
    /* renamed from: LJJLL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r6) {
        /*
            r5 = this;
            super.handleData(r6)
            r4 = 1
            r3 = 0
            if (r6 == 0) goto L38
            java.util.List r0 = r6.getItems()
            if (r0 == 0) goto L32
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r0.iterator()
        L16:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = (com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L16
            r2.add(r0)
            goto L16
        L2c:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L46
        L32:
            boolean r0 = r6.getHasMore()
            if (r0 != 0) goto L46
        L38:
            r5.mIsNewDataEmpty = r4
            if (r4 == 0) goto L48
            T r0 = r5.mData
            com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r0 = (com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse) r0
            if (r0 == 0) goto L45
            r0.setHasMore(r3)
        L45:
            return
        L46:
            r4 = 0
            goto L38
        L48:
            r5.mData = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C895940Yyb.handleData(com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse):void");
    }
}
