package Y;

import X.AbstractC1197040h99;
import X.C0Y9V;
import X.C1166040gL9;
import X.C1181130gjU;
import X.C1181850gke;
import X.C1182980gmT;
import X.C1193540h3V;
import X.C1196770h8i;
import X.C1197060h9B;
import X.C1219820hjt;
import X.C1219840hjv;
import X.C1223320hpX;
import X.C1291250jb6;
import X.C1894850zIe;
import X.C3271018o;
import X.C901790ZJe;
import X.C901950ZJu;
import X.InterfaceC1181730gkS;
import X.InterfaceC1198660hBl;
import X.InterfaceC1219360hj9;
import X.InterfaceC1219380hjB;
import X.InterfaceC1219940hk5;
import android.os.Parcelable;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.hint.SearchHintPresenter;
import com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.VideoSearchTagPresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchTagPresenter;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceDegradationAB;
import com.ss.android.ugc.aweme.search.sse.common.SseGson;
import com.ss.android.ugc.aweme.search.sse.model.LoadState;
import com.ss.android.ugc.aweme.search.sse.model.StatusCode;
import com.ss.android.ugc.aweme.search.tag.mob.SearchVisionVideoTagMonitorEvent;
import com.ss.android.ugc.aweme.search.tag.network.model.response.SearchVTagResponse;
import com.ss.android.ugc.aweme.search.vision.model.repo.PhotoSearchRepo;
import com.ss.android.ugc.aweme.search.vision.result.v1.model.PhotoSearchRepoV1;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Options;

/* loaded from: classes20.dex */
public class AContinuationS310S0200000_26 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            default:
                return null;
        }
    }

    public static final Object then$2(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        if (Intrinsics.areEqual(((SearchHintPresenter) aContinuationS310S0200000_26.l0).h.getValue(), "homepage_hot")) {
            C1166040gL9 c1166040gL9 = SearchPerformanceDegradationAB.LIZ;
            SearchPerformanceDegradationAB.LIZJ("placeholder", "net_to_end", (Runnable) aContinuationS310S0200000_26.l1);
        } else {
            ((Runnable) aContinuationS310S0200000_26.l1).run();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$9(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        ChunkDataStream chunkDataStream;
        if (task != null) {
            chunkDataStream = (ChunkDataStream) task.getResult();
        } else {
            chunkDataStream = null;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start subscribe , call ");
        sb.append(System.currentTimeMillis());
        C1181130gjU.LIZJ("zhus_test_chunk_timine", StringBuilderCache.release(sb));
        if (chunkDataStream != null) {
            final C1181850gke c1181850gke = (C1181850gke) aContinuationS310S0200000_26.l0;
            final C901790ZJe c901790ZJe = (C901790ZJe) aContinuationS310S0200000_26.l1;
            chunkDataStream.subscribe(new ChunkDataObserver<BaseResponse>() { // from class: X.0gkf
                @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                public final void onComplete() {
                    c1181850gke.onComplete();
                    C901790ZJe c901790ZJe2 = c901790ZJe;
                    C901840ZJj c901840ZJj = c901790ZJe2.p;
                    if (c901840ZJj != null) {
                        String keyword = c901790ZJe2.LJIL();
                        Intrinsics.checkNotNullParameter(keyword, "keyword");
                        c901840ZJj.v = keyword;
                        c901840ZJj.w = c901790ZJe2.LJJI();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("end   业务 onComplete , call ");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(",  diff: ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C1181130gjU.LIZJ("zhus_test_chunk_timine", StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                public final void onFailed(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    c1181850gke.onFailed(e);
                }

                @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
                public final void onNext(BaseResponse baseResponse) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start 业务 onNext , call ");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(",  diff: ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C1181130gjU.LIZJ("zhus_test_chunk_timine", StringBuilderCache.release(sb2));
                    c1181850gke.onNext(baseResponse);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("end   业务 onNext , call ");
                    sb3.append(System.currentTimeMillis());
                    sb3.append(",  diff: ");
                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    C1181130gjU.LIZJ("zhus_test_chunk_timine", StringBuilderCache.release(sb3));
                }
            });
        }
        return task;
    }

    public static final Object then$0(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        String message;
        String message2;
        if (task.isCancelled()) {
            CompletionBlock completionBlock = (CompletionBlock) aContinuationS310S0200000_26.l0;
            Exception error = task.getError();
            if (error == null || (message2 = error.getMessage()) == null) {
                message2 = "request canceled!";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, message2, null, 4, null);
        } else if (task.isFaulted()) {
            CompletionBlock completionBlock2 = (CompletionBlock) aContinuationS310S0200000_26.l0;
            Exception error2 = task.getError();
            if (error2 == null || (message = error2.getMessage()) == null) {
                message = "request error!";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, message, null, 4, null);
        } else {
            String key = ((InterfaceC1219360hj9) aContinuationS310S0200000_26.l1).getCacheKey();
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            Intrinsics.checkNotNullParameter(key, "key");
            C0Y9V.LIZ.put(key, result);
            CompletionBlock completionBlock3 = (CompletionBlock) aContinuationS310S0200000_26.l0;
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1219380hjB.class));
            ((InterfaceC1219380hjB) xBaseModelCreateXModel).setStatus(1);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        FeedStructModel struct;
        Integer indexInFlatList;
        FeedModel feedModel = (FeedModel) task.getResult();
        SearchInterestChannelViewModel searchInterestChannelViewModel = (SearchInterestChannelViewModel) aContinuationS310S0200000_26.l0;
        Map<String, C1193540h3V> map = searchInterestChannelViewModel.k;
        FeedStructModel feedStructModel = searchInterestChannelViewModel.l;
        int iIntValue = 0;
        if (feedStructModel != null && (indexInFlatList = feedStructModel.getIndexInFlatList()) != null) {
            iIntValue = indexInFlatList.intValue();
        }
        Triple triple = new Triple(Integer.valueOf(iIntValue), 0, 0);
        ArrayList arrayList = new ArrayList();
        if ((!feedModel.getFlatList().isEmpty()) && (struct = feedModel.getStruct()) != null) {
            struct.setLayoutInfo(null);
            arrayList.add(struct);
        }
        map.put("discuss", new C1193540h3V(triple, arrayList, feedModel.getBusinessConfigJson()));
        ((SearchInterestChannelViewModel) aContinuationS310S0200000_26.l0).h.setValue(Boolean.TRUE);
        C1894850zIe c1894850zIe = (C1894850zIe) aContinuationS310S0200000_26.l1;
        if (c1894850zIe == null) {
            return null;
        }
        c1894850zIe.close();
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        if (task != null) {
            if (task.isFaulted()) {
                AbstractC1197040h99<?> abstractC1197040h99 = ((C1197060h9B) aContinuationS310S0200000_26.l0).LIZIZ;
                Exception error = task.getError();
                if (error == null) {
                    error = new Exception("task.isFaulted");
                }
                abstractC1197040h99.LIZJ(error);
            } else if (task.isCancelled()) {
                AbstractC1197040h99<?> abstractC1197040h992 = ((C1197060h9B) aContinuationS310S0200000_26.l0).LIZIZ;
                Exception error2 = task.getError();
                if (error2 == null) {
                    error2 = new Exception("task.isCancelled");
                }
                abstractC1197040h992.LIZJ(error2);
            } else {
                TypedInput typedInput = (TypedInput) ((C1197060h9B) aContinuationS310S0200000_26.l0).LIZ.getResult();
                if (typedInput == null) {
                    ((C1197060h9B) aContinuationS310S0200000_26.l0).LIZIZ.LIZJ(new Exception("response is null"));
                } else {
                    InputStream inputStreamIn = typedInput.in();
                    Intrinsics.checkNotNullExpressionValue(inputStreamIn, "in(...)");
                    ((Function1) aContinuationS310S0200000_26.l1).invoke(Okio.buffer(Okio.source(inputStreamIn)));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        Parcelable parcelableLIZ;
        if (task != null && (parcelableLIZ = (BaseResponse) task.getResult()) != null && (!(parcelableLIZ instanceof ECSearchCommodityResponse) || (parcelableLIZ = C901950ZJu.LIZ((ECSearchCommodityResponse) parcelableLIZ)) != null)) {
            SearchCommodityAggregateResponse searchCommodityAggregateResponse = (SearchCommodityAggregateResponse) parcelableLIZ;
            int i = searchCommodityAggregateResponse.status_code;
            if (i == 0) {
                ((ECSearchRequestViewModel) aContinuationS310S0200000_26.l0).cl1(searchCommodityAggregateResponse, (SearchResultParam) aContinuationS310S0200000_26.l1);
                InterfaceC1181730gkS interfaceC1181730gkS = ((ECSearchRequestViewModel) aContinuationS310S0200000_26.l0).j;
                if (interfaceC1181730gkS != null) {
                    interfaceC1181730gkS.LJFF(1, searchCommodityAggregateResponse, (SearchResultParam) aContinuationS310S0200000_26.l1, false);
                }
            } else {
                InterfaceC1181730gkS interfaceC1181730gkS2 = ((ECSearchRequestViewModel) aContinuationS310S0200000_26.l0).j;
                if (interfaceC1181730gkS2 != null) {
                    interfaceC1181730gkS2.LJI(1, i, searchCommodityAggregateResponse.status_msg, searchCommodityAggregateResponse, (SearchResultParam) aContinuationS310S0200000_26.l1, null);
                }
            }
            ((ECSearchRequestViewModel) aContinuationS310S0200000_26.l0).f.set(false);
            return task;
        }
        C1181130gjU.LIZIZ("ECSearchRequest", "requestNormalApi response returns null", null);
        return task;
    }

    public static final Object then$7(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        if (task.isCancelled()) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(((PhotoSearchRepo) aContinuationS310S0200000_26.l0).LIZJ);
            searchResultShowEventLJIIIZ.LJIJ();
            searchResultShowEventLJIIIZ.LJIILIIL("PhotoSearchRepo#cancel");
            searchResultShowEventLJIIIZ.LJI();
        } else if (task.isFaulted()) {
            C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(((PhotoSearchRepo) aContinuationS310S0200000_26.l0).LIZJ);
            searchResultShowEventLJIIIZ2.LJIILLIIL(task.getError());
            searchResultShowEventLJIIIZ2.LJIJ();
            searchResultShowEventLJIIIZ2.LJI();
            ((InterfaceC1198660hBl) aContinuationS310S0200000_26.l1).onException(task.getError());
            return task;
        }
        return task;
    }

    public static final Object then$8(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        if (task.isCancelled()) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(((PhotoSearchRepoV1) aContinuationS310S0200000_26.l0).LIZJ);
            searchResultShowEventLJIIIZ.LJIJ();
            searchResultShowEventLJIIIZ.LJIILIIL("PhotoSearchRepo#cancel");
            searchResultShowEventLJIIIZ.LJI();
        } else if (task.isFaulted()) {
            C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(((PhotoSearchRepoV1) aContinuationS310S0200000_26.l0).LIZJ);
            searchResultShowEventLJIIIZ2.LJIILLIIL(task.getError());
            searchResultShowEventLJIIIZ2.LJIJ();
            searchResultShowEventLJIIIZ2.LJI();
            ((InterfaceC1198660hBl) aContinuationS310S0200000_26.l1).onException(task.getError());
            return task;
        }
        return task;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.1GHc] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0hju] */
    public static final Object then$10(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        if (task != null) {
            if (task.isFaulted()) {
                ((C1219820hjt) aContinuationS310S0200000_26.l0).LJIJJ();
                PthreadTimer pthreadTimer = ((C1219820hjt) aContinuationS310S0200000_26.l0).LJ;
                if (pthreadTimer != null) {
                    pthreadTimer.cancel();
                }
                C1196770h8i.LJ(((C1219820hjt) aContinuationS310S0200000_26.l0).LJII, new C1219840hjv(LoadState.ERROR, null, task.getError(), "taskFaulted", 0L, 0L, 50));
            } else if (!task.isCancelled()) {
                if (((Task) aContinuationS310S0200000_26.l1).getResult() == null) {
                    ((C1219820hjt) aContinuationS310S0200000_26.l0).LJIJJ();
                    PthreadTimer pthreadTimer2 = ((C1219820hjt) aContinuationS310S0200000_26.l0).LJ;
                    if (pthreadTimer2 != null) {
                        pthreadTimer2.cancel();
                    }
                    C1196770h8i.LJ(((C1219820hjt) aContinuationS310S0200000_26.l0).LJII, new C1219840hjv(LoadState.ERROR, null, new Throwable("result is null"), "result is null", 0L, 0L, 50));
                } else {
                    Object result = ((Task) aContinuationS310S0200000_26.l1).getResult();
                    Intrinsics.checkNotNull(result);
                    InputStream inputStreamIn = ((TypedInput) result).in();
                    Intrinsics.checkNotNullExpressionValue(inputStreamIn, "in(...)");
                    final BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStreamIn));
                    final C1219820hjt c1219820hjt = (C1219820hjt) aContinuationS310S0200000_26.l0;
                    final Class<C1291250jb6> cls = C1291250jb6.class;
                    final ?? r3 = new InterfaceC1219940hk5(c1219820hjt, cls) { // from class: X.0hju
                        public final InterfaceC1219910hk2 LIZ;
                        public final Class<RESPONSE_MODEL> LIZIZ;

                        @Override // X.InterfaceC1219940hk5
                        public final void LIZ() {
                            if (this.LIZ.isCanceled()) {
                                return;
                            }
                            this.LIZ.LJJ();
                        }

                        {
                            Intrinsics.checkNotNullParameter(c1219820hjt, "dataHandler");
                            Intrinsics.checkNotNullParameter(cls, "responseModelType");
                            this.LIZ = c1219820hjt;
                            this.LIZIZ = cls;
                        }

                        @Override // X.InterfaceC1219940hk5
                        public void onEvent(String str, String str2, String data, long j) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[onEvent] id=");
                            sb.append(str);
                            sb.append(", type=");
                            sb.append(str2);
                            sb.append(", isCancelled=");
                            sb.append(this.LIZ.isCanceled());
                            sb.append(", data=");
                            sb.append(data);
                            C1181130gjU.LIZ("SseDataCallback", StringBuilderCache.release(sb));
                            if (this.LIZ.isCanceled()) {
                                return;
                            }
                            if (Intrinsics.areEqual(str2, "done")) {
                                this.LIZ.LJIJJ();
                                this.LIZ.LJIJJLI(new C1219840hjv(LoadState.FINISH, null, null, null, 0L, 0L, 62));
                                return;
                            }
                            if (Intrinsics.areEqual(str2, "keepalive")) {
                                return;
                            }
                            if (Intrinsics.areEqual(str2, "error")) {
                                this.LIZ.LJIJJLI(new C1219840hjv(LoadState.ERROR, null, new Throwable("sse server error"), "sse server error", 0L, 0L, 50));
                                return;
                            }
                            Type type = TypeToken.getParameterized(List.class, this.LIZIZ).getType();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Object value = SseGson.LIZIZ.getValue().LIZ.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            List list = (List) GsonProtectorUtils.fromJson((Gson) value, data, type);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[onEvent] 数据解析耗时：");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            C1181130gjU.LIZ("SseDataCallback", StringBuilderCache.release(sb2));
                            StatusCode statusCode = StatusCode.SUCCESS;
                            Intrinsics.checkNotNull(list);
                            C1219840hjv c1219840hjv = new C1219840hjv(LoadState.SUCCESS, new C1219900hk1(statusCode, list), null, null, System.currentTimeMillis(), j, 12);
                            this.LIZ.LJIL(c1219840hjv);
                            this.LIZ.LJIJJLI(c1219840hjv);
                        }
                    };
                    ?? r2 = new Object(bufferedSourceBuffer, r3) { // from class: X.1GHc
                        public static final Options LIZLLL;
                        public static final ByteString LJ;
                        public final BufferedSource LIZ;
                        public final InterfaceC1219940hk5 LIZIZ;
                        public String LIZJ;

                        static {
                            Options.Companion companion = Options.Companion;
                            ByteString.Companion companion2 = ByteString.Companion;
                            LIZLLL = companion.of(companion2.encodeUtf8("\r\n"), companion2.encodeUtf8("\r"), companion2.encodeUtf8("\n"), companion2.encodeUtf8("data: "), companion2.encodeUtf8("data:"), companion2.encodeUtf8("data\r\n"), companion2.encodeUtf8("data\r"), companion2.encodeUtf8("data\n"), companion2.encodeUtf8("id: "), companion2.encodeUtf8("id:"), companion2.encodeUtf8("id\r\n"), companion2.encodeUtf8("id\r"), companion2.encodeUtf8("id\n"), companion2.encodeUtf8("event: "), companion2.encodeUtf8("event:"), companion2.encodeUtf8("event\r\n"), companion2.encodeUtf8("event\r"), companion2.encodeUtf8("event\n"), companion2.encodeUtf8("retry: "), companion2.encodeUtf8("retry:"));
                            LJ = companion2.encodeUtf8("\r\n");
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:62:0x00f4, code lost:
                        
                            throw new java.lang.AssertionError();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:72:0x000d, code lost:
                        
                            continue;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:89:0x00ca A[SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:92:0x00a2 A[SYNTHETIC] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final boolean LIZ() throws java.io.EOFException {
                            /*
                                Method dump skipped, instructions count: 245
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C2333851GHc.LIZ():boolean");
                        }

                        {
                            Intrinsics.checkNotNullParameter(bufferedSourceBuffer, "source");
                            Intrinsics.checkNotNullParameter(r3, "callback");
                            this.LIZ = bufferedSourceBuffer;
                            this.LIZIZ = r3;
                        }
                    };
                    while (r2.LIZ()) {
                        try {
                            try {
                                PthreadTimer pthreadTimer3 = ((C1219820hjt) aContinuationS310S0200000_26.l0).LJ;
                                if (pthreadTimer3 != null) {
                                    pthreadTimer3.cancel();
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sse.SseChunkStreamNetworkCore$doRequest$1", "the2", "java/lang/Exception", ProfileManager.VERSION);
                                ((C1219820hjt) aContinuationS310S0200000_26.l0).LJIJJ();
                                PthreadTimer pthreadTimer4 = ((C1219820hjt) aContinuationS310S0200000_26.l0).LJ;
                                if (pthreadTimer4 != null) {
                                    pthreadTimer4.cancel();
                                }
                                C1196770h8i.LJ(((C1219820hjt) aContinuationS310S0200000_26.l0).LJII, new C1219840hjv(LoadState.ERROR, null, e, "processNextEvent error", 0L, 0L, 50));
                            }
                        } finally {
                            bufferedSourceBuffer.close();
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        String str;
        Aweme aweme;
        Aweme aweme2;
        List<SearchVTagInfo> list;
        String aid = null;
        if (!task.isFaulted() && !task.isCancelled()) {
            ((VideoSearchTagPresenter) aContinuationS310S0200000_26.l0).f12116m = 2;
            SearchVTagResponse searchVTagResponse = (SearchVTagResponse) task.getResult();
            if (searchVTagResponse != null && (list = searchVTagResponse.tags) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String str2 = ((SearchVTagInfo) obj).tagName;
                    if (str2 != null && str2.length() != 0) {
                        arrayList.add(obj);
                    }
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS79S0000000_26(1));
                if (listSortedWith != null) {
                    ((VideoSearchTagPresenter) aContinuationS310S0200000_26.l0).k.addAll(listSortedWith);
                }
            }
            if (((VideoSearchTagPresenter) aContinuationS310S0200000_26.l0).k.isEmpty() && ((C1223320hpX) aContinuationS310S0200000_26.l1).LIZJ && C3271018o.LIZ) {
                SearchVisionVideoTagMonitorEvent searchVisionVideoTagMonitorEvent = new SearchVisionVideoTagMonitorEvent();
                VideoItemParams videoItemParams = ((VideoSearchTagPresenter) aContinuationS310S0200000_26.l0).videoItemParams;
                if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                    aid = aweme2.getAid();
                }
                searchVisionVideoTagMonitorEvent.LIZLLL("aweme_id", aid);
                searchVisionVideoTagMonitorEvent.LIZLLL(Scene.SCENE_SERVICE, UGCMonitor.TYPE_VIDEO);
                searchVisionVideoTagMonitorEvent.LIZLLL("type", "request_null");
                searchVisionVideoTagMonitorEvent.post();
            }
            Function1<? super ArrayList<SearchVTagInfo>, Unit> function1 = ((C1223320hpX) aContinuationS310S0200000_26.l1).LIZIZ;
            if (function1 != null) {
                function1.invoke(((VideoSearchTagPresenter) aContinuationS310S0200000_26.l0).k);
            }
            Function0<Unit> function0 = ((C1223320hpX) aContinuationS310S0200000_26.l1).LIZ;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            ((VideoSearchTagPresenter) aContinuationS310S0200000_26.l0).f12116m = 0;
            if (C3271018o.LIZ) {
                SearchVisionVideoTagMonitorEvent searchVisionVideoTagMonitorEvent2 = new SearchVisionVideoTagMonitorEvent();
                VideoItemParams videoItemParams2 = ((VideoSearchTagPresenter) aContinuationS310S0200000_26.l0).videoItemParams;
                if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                    aid = aweme.getAid();
                }
                searchVisionVideoTagMonitorEvent2.LIZLLL("aweme_id", aid);
                searchVisionVideoTagMonitorEvent2.LIZLLL(Scene.SCENE_SERVICE, UGCMonitor.TYPE_VIDEO);
                searchVisionVideoTagMonitorEvent2.LIZLLL("type", "network_error");
                if (task.isFaulted()) {
                    str = "faulted";
                } else {
                    str = "canceled";
                }
                searchVisionVideoTagMonitorEvent2.LIZLLL("error_msg", str);
                searchVisionVideoTagMonitorEvent2.post();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS310S0200000_26 aContinuationS310S0200000_26, Task task) {
        List<SearchVTagInfo> list;
        String aid = null;
        if (!task.isFaulted() && !task.isCancelled()) {
            ((HorizonSearchTagPresenter) aContinuationS310S0200000_26.l0).o = 2;
            SearchVTagResponse searchVTagResponse = (SearchVTagResponse) task.getResult();
            if (searchVTagResponse != null && (list = searchVTagResponse.tags) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    String str = ((SearchVTagInfo) obj).tagName;
                    if (str != null && str.length() != 0) {
                        arrayList.add(obj);
                    }
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS79S0000000_26(3));
                if (listSortedWith != null) {
                    ((HorizonSearchTagPresenter) aContinuationS310S0200000_26.l0).r.addAll(listSortedWith);
                }
            }
            HorizonSearchTagPresenter horizonSearchTagPresenter = (HorizonSearchTagPresenter) aContinuationS310S0200000_26.l0;
            Aweme aweme = horizonSearchTagPresenter.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            horizonSearchTagPresenter.z = aid;
            Function1<? super ArrayList<SearchVTagInfo>, Unit> function1 = ((C1223320hpX) aContinuationS310S0200000_26.l1).LIZIZ;
            if (function1 != null) {
                function1.invoke(((HorizonSearchTagPresenter) aContinuationS310S0200000_26.l0).r);
            }
            Function0<Unit> function0 = ((C1223320hpX) aContinuationS310S0200000_26.l1).LIZ;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            HorizonSearchTagPresenter horizonSearchTagPresenter2 = (HorizonSearchTagPresenter) aContinuationS310S0200000_26.l0;
            horizonSearchTagPresenter2.o = 0;
            horizonSearchTagPresenter2.z = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS310S0200000_26(Object obj, CompletionBlock<InterfaceC1219380hjB> completionBlock, InterfaceC1219360hj9 interfaceC1219360hj9) {
        this.$t = interfaceC1219360hj9;
        this.l0 = obj;
        this.l1 = completionBlock;
    }
}
