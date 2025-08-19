package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181820gkb implements ChunkDataObserver<BaseResponse> {
    public final ECSearchRequestViewModel LIZ;
    public final SearchResultParam LIZIZ;
    public int LIZJ;
    public final List<String> LIZLLL;
    public SearchCommodityAggregateResponse LJ;

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final void onComplete() {
    }

    public final void LIZIZ(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        if (searchCommodityAggregateResponse == null) {
            return;
        }
        try {
            if (!((ArrayList) this.LIZLLL).isEmpty()) {
                GlobalDoodleConfig globalDoodleConfig = searchCommodityAggregateResponse.getGlobalDoodleConfig();
                if (globalDoodleConfig != null) {
                    globalDoodleConfig.addPatchItem(this.LIZLLL);
                }
                ((ArrayList) this.LIZLLL).clear();
            }
            InterfaceC1181840gkd interfaceC1181840gkd = this.LIZ.k;
            if (interfaceC1181840gkd != null) {
                interfaceC1181840gkd.LIZIZ(null, searchCommodityAggregateResponse, null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.req1.chu.ecs40", "srespag", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ECSearchRequestViewModel eCSearchRequestViewModel = this.LIZ;
        SearchResultParam searchResultParam = this.LIZIZ;
        eCSearchRequestViewModel.getClass();
        int i = searchCommodityAggregateResponse.status_code;
        if (i == 0) {
            eCSearchRequestViewModel.cl1(searchCommodityAggregateResponse, searchResultParam);
            InterfaceC1181730gkS interfaceC1181730gkS = eCSearchRequestViewModel.j;
            if (interfaceC1181730gkS != null) {
                interfaceC1181730gkS.LJFF(1, searchCommodityAggregateResponse, searchResultParam, false);
            }
        } else {
            InterfaceC1181730gkS interfaceC1181730gkS2 = eCSearchRequestViewModel.j;
            if (interfaceC1181730gkS2 != null) {
                interfaceC1181730gkS2.LJI(1, i, searchCommodityAggregateResponse.status_msg, searchCommodityAggregateResponse, searchResultParam, null);
            }
        }
        eCSearchRequestViewModel.f.set(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        SearchCommodityAggregateResponse searchCommodityAggregateResponse2;
        List<SearchAggregateCommodity> items;
        List<SearchAggregateCommodity> items2;
        if (searchCommodityAggregateResponse != null && (searchCommodityAggregateResponse2 = this.LJ) != null && (items = searchCommodityAggregateResponse.getItems()) != null) {
            Iterator<SearchAggregateCommodity> it = items.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getRefId(), "ecom_search_marketing_banner")) {
                    if (i >= 0 && (items2 = searchCommodityAggregateResponse2.getItems()) != null) {
                        for (Object obj : items2) {
                            if (Intrinsics.areEqual(((SearchAggregateCommodity) obj).getRefId(), "ecom_search_marketing_banner")) {
                                if (obj != null) {
                                    List<SearchAggregateCommodity> items3 = searchCommodityAggregateResponse.getItems();
                                    if (items3 != 0) {
                                        items3.set(i, obj);
                                    }
                                    this.LJ = null;
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final void onFailed(Throwable th) {
        int i = this.LIZJ;
        String string = null;
        if (i != 1 && i != 3 && i != 4 && i != 5) {
            ECSearchRequestViewModel eCSearchRequestViewModel = this.LIZ;
            SearchResultParam searchResultParam = this.LIZIZ;
            InterfaceC1181730gkS interfaceC1181730gkS = eCSearchRequestViewModel.j;
            if (interfaceC1181730gkS != null) {
                if (th != null) {
                    string = th.getMessage();
                }
                interfaceC1181730gkS.LJI(1, -10086, string, null, searchResultParam, th);
            }
            this.LIZJ = 5;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("already handle exception, currentState: ");
        sb.append(this.LIZJ);
        sb.append(", e: ");
        if (th != null) {
            string = th.toString();
        }
        sb.append(string);
        Logger.e("ECSearchRequest", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x024b A[PHI: r8
      0x024b: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:156:0x0247, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0171  */
    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNext(com.ss.android.ugc.aweme.base.api.BaseResponse r14) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1181820gkb.onNext(com.ss.android.ugc.aweme.base.api.BaseResponse):void");
    }

    public C1181820gkb(ECSearchRequestViewModel requestViewModel, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(requestViewModel, "requestViewModel");
        this.LIZ = requestViewModel;
        this.LIZIZ = searchResultParam;
        this.LIZLLL = new ArrayList();
    }
}
