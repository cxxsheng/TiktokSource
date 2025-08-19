package X;

import Y.AContinuationS189S0300000_26;
import Y.AContinuationS310S0200000_26;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.absettings.ECAdapterEnableCancelRepeatRequestSettings;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.chunk.ICommodityChunkListener;
import com.ss.android.ugc.aweme.discover.commodity.optimize.ISearchCommodityRequest;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf;
import com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask;
import com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ZJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901790ZJe extends C0ZJR {
    public C1894850zIe w;

    public final void LJJJJJ(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        ICommodityChunkListener iCommodityChunkListener;
        try {
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    if ((interfaceC410620Fwf instanceof C1181900gkj) && (iCommodityChunkListener = ((C1181900gkj) interfaceC410620Fwf).c) != null) {
                        iCommodityChunkListener.handleReplaceChunkData(searchCommodityAggregateResponse);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.chu.sea38", "hreppat2d", "java/lang/Exception", ProfileManager.VERSION);
            Logger.d("zyh handleFullChunk error", e.getMessage());
        }
    }

    @Override // X.AbstractC897210Z1o, X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        ICommodityChunkListener iCommodityChunkListener;
        ICommodityChunkListener iCommodityChunkListener2;
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = this.f;
        boolean zSendRequest = super.sendRequest(Arrays.copyOf(params, params.length));
        try {
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    if ((interfaceC410620Fwf instanceof C1181900gkj) && (iCommodityChunkListener2 = ((C1181900gkj) interfaceC410620Fwf).c) != null) {
                        iCommodityChunkListener2.onSendRequest();
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.chu.sea38", "nosenrecal6", "java/lang/Exception", ProfileManager.VERSION);
            Logger.d("onSendRequest error", e.getMessage());
        }
        if (z) {
            try {
                List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
                if (list2 != null) {
                    for (InterfaceC410620Fwf interfaceC410620Fwf2 : list2) {
                        if ((interfaceC410620Fwf2 instanceof C1181900gkj) && (iCommodityChunkListener = ((C1181900gkj) interfaceC410620Fwf2).c) != null) {
                            iCommodityChunkListener.onStartPreLoadFilterView();
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.chu.sea38", "ostpre1lofilv", "java/lang/Exception", ProfileManager.VERSION);
                Logger.d("onStartPreLoadFilterView error", e2.getMessage());
            }
        }
        return zSendRequest;
    }

    public final void LJJJJIZL(String str, SearchCommodityAggregateResponse searchCommodityAggregateResponse, String str2) {
        ICommodityChunkListener iCommodityChunkListener;
        try {
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    if ((interfaceC410620Fwf instanceof C1181900gkj) && (iCommodityChunkListener = ((C1181900gkj) interfaceC410620Fwf).c) != null) {
                        iCommodityChunkListener.onMonitorChunk(str, searchCommodityAggregateResponse, str2);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.chu.sea38", "hmochu", "java/lang/Exception", ProfileManager.VERSION);
            Logger.d("ztx handleMonitorChunk error", e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, bolts.Task] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, bolts.Task] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // X.C0ZJR
    public final void LJJJJ(String keyword, int i, int i2, String searchSource, String enterFrom, int i3, Integer num, String str, String str2, String str3, String str4) {
        String generalFeature;
        int i4;
        Task taskContinueWithTask;
        C1894850zIe c1894850zIe;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (i != 0) {
            super.LJJJJ(keyword, i, i2, searchSource, enterFrom, i3, num, str, str2, str3, str4);
            return;
        }
        boolean zLIZ = C0YDC.LIZ();
        if ((!StringsKt__StringsJVMKt.equals$default(str2, "search_ecommerce", false, 2, null) && !Intrinsics.areEqual(str2, "homepage_hot")) || (generalFeature = ISearchSmartPagingService.Companion.instance().getGeneralFeature("goods")) == null) {
            generalFeature = "";
        }
        T tContinueWithTask = 0;
        ISearchCommodityRequest iSearchCommodityRequestLJJIIZI = C0ZJR.LJJIIZI(this, i, i2, keyword, searchSource, enterFrom, str, i3, str2, str3, null, Integer.valueOf(zLIZ ? 1 : 0), Integer.valueOf(ABManager.getInstance().getIntValue(true, "hybrid_onsale_tab", 31744, 0)), generalFeature, Integer.valueOf(C0ZJW.LIZ()), null, 16896);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Task taskLJJIJIIJIL = C0ZJR.LJJIJIIJIL(i, iSearchCommodityRequestLJJIIZI);
        boolean z = taskLJJIJIIJIL instanceof Task;
        ?? r1 = taskLJJIJIIJIL;
        if (!z) {
            r1 = 0;
        }
        objectRef.element = r1;
        if (r1 != 0 && !r1.isFaulted()) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(this.b);
            searchResultShowEventLJIIIIZZ.getClass();
            if (Intrinsics.areEqual(searchResultShowEventLJIIIIZZ, C1178380gf3.LIZIZ)) {
                i4 = 1;
            } else {
                i4 = 1;
                searchResultShowEventLJIIIIZZ.LJJLJLI = 1;
                searchResultShowEventLJIIIIZZ.LJJZ = "_";
            }
        } else {
            i4 = 1;
            objectRef.element = ((C1181640gkJ) iSearchCommodityRequestLJJIIZI).LIZJ();
        }
        this.c = iSearchCommodityRequestLJJIIZI;
        if (((Number) ECAdapterEnableCancelRepeatRequestSettings.LIZ.getValue()).intValue() == i4 && (c1894850zIe = this.w) != null) {
            c1894850zIe.cancel();
        }
        C1894850zIe c1894850zIe2 = new C1894850zIe();
        this.w = c1894850zIe2;
        WeakHandler mHandler = this.mHandler;
        Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
        C1181850gke c1181850gke = new C1181850gke(this, mHandler);
        C896080Yyp c896080YypLIZ = SearchBulletSurlConf.LIZ("goods");
        if (c896080YypLIZ != null && c896080YypLIZ.LIZLLL()) {
            Task task = (Task) objectRef.element;
            if (task != null) {
                tContinueWithTask = task.continueWithTask(new SearchBulletResourceLoaderTask("goods", this.b));
            }
            objectRef.element = tContinueWithTask;
        }
        Task task2 = (Task) objectRef.element;
        if (task2 != null && (taskContinueWithTask = task2.continueWithTask(new AContinuationS310S0200000_26(c1181850gke, this, 9), Task.BACKGROUND_EXECUTOR, c1894850zIe2.LIZ())) != null) {
            taskContinueWithTask.continueWith(new AContinuationS189S0300000_26(this, objectRef, c1181850gke, 6));
        }
    }
}
