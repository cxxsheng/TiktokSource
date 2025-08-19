package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.ChunkInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181850gke implements ChunkDataObserver<BaseResponse> {
    public final C901790ZJe LIZ;
    public final Handler LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public final C1170750gSk LJ;
    public final List<String> LJFF;
    public boolean LJI;
    public boolean LJII;
    public SearchCommodityAggregateResponse LJIIIIZZ;

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final void onComplete() {
        this.LJ.LIZ();
    }

    public final void LIZLLL(boolean z) {
        Runnable runnable = new Runnable() { // from class: X.0gki
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1181850gke c1181850gke = this.a;
                c1181850gke.LJI = false;
                c1181850gke.LJII = false;
            }
        };
        if (C182300gE.LIZ() && z) {
            if (!this.LJI && this.LJII) {
                this.LIZIZ.post(runnable);
                return;
            } else {
                AsyncStackHandler.postAtFrontOfQueue(this.LIZIZ, runnable);
                return;
            }
        }
        this.LIZIZ.post(runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        SearchCommodityAggregateResponse searchCommodityAggregateResponse2;
        List<SearchAggregateCommodity> items;
        List<SearchAggregateCommodity> items2;
        if (searchCommodityAggregateResponse != null && (searchCommodityAggregateResponse2 = this.LJIIIIZZ) != null && (items = searchCommodityAggregateResponse.getItems()) != null) {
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
                                    this.LJIIIIZZ = null;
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
        String string;
        int i = this.LIZLLL;
        if (i != 1 && i != 3 && i != 4 && i != 5) {
            Message messageObtainMessage = this.LIZIZ.obtainMessage(this.LIZJ);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            messageObtainMessage.obj = th;
            this.LIZIZ.sendMessage(messageObtainMessage);
            this.LIZLLL = 5;
            this.LJ.getClass();
            this.LJ.LIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("already handle exception, currentState: ");
        sb.append(this.LIZLLL);
        sb.append(", e: ");
        if (th != null) {
            string = th.toString();
        } else {
            string = null;
        }
        sb.append(string);
        Logger.i("SearchCommodityChunkHandler", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        ChunkInfo chunkInfoLJJZ;
        Object extra;
        Map linkedHashMap;
        ChunkReadingReport chunkReadingReport;
        Unit unit;
        GlobalDoodleConfig globalDoodleConfig;
        ChunkReadingReport chunkReadingReport2 = null;
        try {
            if (C015H.LIZ()) {
                this.LIZ.LJJJJJ(searchCommodityAggregateResponse);
            }
            if (!((ArrayList) this.LJFF).isEmpty()) {
                if (searchCommodityAggregateResponse != null && (globalDoodleConfig = searchCommodityAggregateResponse.getGlobalDoodleConfig()) != null) {
                    globalDoodleConfig.addPatchItem(this.LJFF);
                }
                ((ArrayList) this.LJ.LJII).addAll(this.LJFF);
                ((ArrayList) this.LJFF).clear();
            }
            C901790ZJe c901790ZJe = this.LIZ;
            if (c901790ZJe != null) {
                c901790ZJe.LJJJJIZL(null, searchCommodityAggregateResponse, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.chu.sea203", "sres", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Message messageObtainMessage = this.LIZIZ.obtainMessage(this.LIZJ);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = searchCommodityAggregateResponse;
        if (C182300gE.LIZ()) {
            if (!this.LJI && this.LJII) {
                this.LIZIZ.sendMessage(messageObtainMessage);
            } else {
                AsyncStackHandler.sendMessageAtFrontOfQueue(this.LIZIZ, messageObtainMessage);
            }
        } else {
            this.LIZIZ.sendMessage(messageObtainMessage);
        }
        if (searchCommodityAggregateResponse != null && (chunkReadingReport = searchCommodityAggregateResponse.s) != null) {
            chunkReadingReport2 = new ChunkReadingReport(new ArrayList(chunkReadingReport.LIZ()), chunkReadingReport.LIZIZ);
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(this.LIZ.b);
        if (chunkReadingReport2 != null) {
            searchResultShowEventLJIIIIZZ.LIZJ(chunkReadingReport2);
        }
        searchResultShowEventLJIIIIZZ.LJJJ();
        searchResultShowEventLJIIIIZZ.LJIJ();
        if (searchCommodityAggregateResponse != null && (chunkInfoLJJZ = searchCommodityAggregateResponse.LJJZ()) != null && (extra = chunkInfoLJJZ.getExtra()) != null) {
            if (!(extra instanceof Map) || (linkedHashMap = (Map) extra) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            searchResultShowEventLJIIIIZZ.LJJIFFI(linkedHashMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016f  */
    /* JADX WARN: Type inference failed for: r0v134, types: [T, com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse] */
    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNext(com.ss.android.ugc.aweme.base.api.BaseResponse r14) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1181850gke.onNext(com.ss.android.ugc.aweme.base.api.BaseResponse):void");
    }

    public C1181850gke(C901790ZJe model, WeakHandler handler) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = model;
        this.LIZIZ = handler;
        this.LIZJ = 0;
        this.LJ = new C1170750gSk(model.b);
        this.LJFF = new ArrayList();
    }
}
