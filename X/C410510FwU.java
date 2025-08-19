package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.data.api.RecentlyHistoryAwemeApi;
import com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryDataTransformer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410510FwU extends AbstractC1023460cdB<Aweme, C407520Frf> {
    public final List<Aweme> a;
    public final RecentlyHistoryAwemeApi b;
    public boolean c;
    public long d;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.a;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.c;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.c) {
            this.b.getPadHistoryAwemeList(10, this.d).continueWith(new C888750Yn0(this.mHandler, 0));
        }
    }

    public C410510FwU(List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.a = awemeList;
        Map<Integer, Class<?>> map = HistoryDataTransformer.LIZ;
        this.b = (RecentlyHistoryAwemeApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").build().create(RecentlyHistoryAwemeApi.class);
        this.c = true;
        this.d = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r10) {
        /*
            r9 = this;
            super.handleData(r10)
            T r0 = r9.mData
            X.0Frf r0 = (X.C407520Frf) r0
            r3 = 0
            if (r0 == 0) goto L49
            java.util.ArrayList r6 = r0.LIZ()
            if (r6 == 0) goto L49
            int r5 = r6.size()
            r4 = 0
        L15:
            if (r4 >= r5) goto L49
            long r1 = r9.d
            r7 = 0
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 != 0) goto L3a
            java.util.Map<java.lang.Integer, java.lang.Class<?>> r0 = com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryDataTransformer.LIZ
            java.lang.Object r0 = r6.get(r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            if (r1 != 0) goto L2f
            java.lang.String r1 = ""
        L2f:
            java.util.ArrayList<java.lang.String> r0 = com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryDataTransformer.LIZJ
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L3a
        L37:
            int r4 = r4 + 1
            goto L15
        L3a:
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r2 = r9.a
            java.lang.Object r1 = r6.get(r4)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.add(r1)
            goto L37
        L49:
            T r0 = r9.mData
            X.0Frf r0 = (X.C407520Frf) r0
            long r0 = r0.LIZJ()
            r9.d = r0
            T r0 = r9.mData
            X.0Frf r0 = (X.C407520Frf) r0
            int r1 = r0.LIZIZ()
            r0 = 1
            if (r1 != r0) goto L5f
            r3 = 1
        L5f:
            r9.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C410510FwU.handleData(java.lang.Object):void");
    }
}
