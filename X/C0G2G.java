package X;

import Y.ACallableS107S0200000_9;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.olympics.OlympicStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G2G extends AbstractC1023460cdB<Aweme, OlympicStruct> {
    public FeedParam a;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        BatchDetailList batchDetailList = (BatchDetailList) this.mData;
        if (batchDetailList != null) {
            return batchDetailList.getItems();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        Boolean hasMore;
        OlympicStruct olympicStruct = (OlympicStruct) this.mData;
        if (olympicStruct != null && (hasMore = olympicStruct.getHasMore()) != null) {
            return hasMore.booleanValue();
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS107S0200000_9(this, params, 9), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        FeedParam feedParam;
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        String str = null;
        if ((obj instanceof FeedParam) && (feedParam = (FeedParam) obj) != null && (map = feedParam.extra) != null) {
            str = map.get("item_list");
        }
        if (str != null) {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS107S0200000_9(this, params, 8), 0);
        } else {
            C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS107S0200000_9(this, params, 9), 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00be A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.ss.android.ugc.aweme.detail.model.BatchDetailList, com.ss.android.ugc.aweme.detail.olympics.OlympicStruct, java.lang.Object] */
    @Override // X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0G2G.handleData(java.lang.Object):void");
    }
}
