package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.ugc.aweme.hangout.ab.FastRefreshWannaCardFixAB;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutCardDataManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.CardRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.CardListResponse;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse;
import com.bytedance.ies.ugc.aweme.hangout.feed.vm.StaggeredFeedRequestVM;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutRouteService;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.HangoutShowButtonAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.14Ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20292414Ln extends C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> implements C1B4T {
    public HangoutFeedRequestParam K;
    public StaggeredFeedRequestVM L;
    public final String M;
    public final C09B3<Integer> N;

    @Override // X.C1B4T
    public final void Gd0() {
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final String getEventType() {
        return this.M;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        return new FlowAwemeSet() { // from class: X.02TX
            @Override // com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet, X.C554370Lhw
            public final void LIZLLL(List<Aweme> list) {
                Intrinsics.checkNotNullParameter(list, "list");
            }
        };
    }

    public C20292414Ln() {
        super(null, new C554320Lhr(true, true, false, false, 16), new C555760LkB(null, new C552270LeY(true, 0, 0L, false, 14), null, false, false, 29));
        this.M = "homepage_hangout";
        this.N = new C09B3<>();
        if (C2CommonParamExp.LIZ()) {
            Il1(new InterfaceC552180LeP<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX>() { // from class: X.14Lo
                public final String a = "homepage_hangout";

                @Override // X.InterfaceC552180LeP
                public final void onRequestFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRefreshSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeLoadMoreSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRefreshSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(flow, "flow");
                }

                @Override // X.InterfaceC552180LeP
                public final void afterLoadMoreSuccess(C2FeedAbsFlow<HangoutFeedRequestParam, HangoutFeedListResponse, C02TX> flow, List<Aweme> list) {
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                    String str = this.a;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    int iAtLeastZeroInt = NullableExtensionsKt.atLeastZeroInt(numValueOf);
                    c2VariableStore.getClass();
                    C2VariableStore.LIZJ(iAtLeastZeroInt, str);
                    C2VariableStore.LIZ(this.a);
                    C2VariableStore.LJFF(this.a);
                    int iLJIIZILJ = C2VariableStore.LJIIZILJ(this.a);
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            C1BCM.LJIJJ(iLJIIZILJ, (Aweme) it.next());
                        }
                    }
                }

                @Override // X.InterfaceC552180LeP
                public final void beforeRequest(C2FeedAbsFlow flow, InterfaceC551120Lch interfaceC551120Lch) {
                    boolean z;
                    HangoutFeedRequestParam param = (HangoutFeedRequestParam) interfaceC551120Lch;
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    Intrinsics.checkNotNullParameter(param, "param");
                    C551130Lci.LIZIZ(flow, param);
                    HangoutFeedRequestParam.PullType pullType = param.getPullType();
                    HangoutFeedRequestParam.PullType pullType2 = HangoutFeedRequestParam.PullType.REFRESH;
                    if (pullType == pullType2) {
                        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                        String eventType = this.a;
                        c2VariableStore.getClass();
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        C2VariableStore.LJIIIZ(eventType).LJIILLIIL = 0;
                        String eventType2 = this.a;
                        Intrinsics.checkNotNullParameter(eventType2, "eventType");
                        C2VariableStore.LJIIIZ(eventType2).LJIIZILJ = 0;
                    }
                    C2VariableStore c2VariableStore2 = C2VariableStore.INSTANCE;
                    String str = this.a;
                    c2VariableStore2.getClass();
                    String strLJIILLIIL = C2VariableStore.LJIILLIIL(str);
                    if (strLJIILLIIL != null) {
                        param.addLatestClickedIds(strLJIILLIIL);
                    }
                    String strLJIILL = C2VariableStore.LJIILL(this.a);
                    if (strLJIILL != null) {
                        param.addLast2hDislikeIds(strLJIILL);
                    }
                    String strLJIILIIL = C2VariableStore.LJIILIIL(this.a);
                    if (strLJIILIIL != null) {
                        param.addInnerLatestFinishedIds(strLJIILIIL);
                    }
                    String eventType3 = this.a;
                    Intrinsics.checkNotNullParameter(eventType3, "eventType");
                    param.addIsLastFeedClicked(C2VariableStore.LJIIIZ(eventType3).LJIIIZ);
                    Collection collectionLJIJ = C2VariableStore.LJIJ(this.a);
                    if (collectionLJIJ != null) {
                        param.addNoClickItems(FormatExtensionKtKt.toJSONString(collectionLJIJ));
                    }
                    param.addUseCacheType(0);
                    HangoutFeedRequestParam.PullType pullType3 = param.getPullType();
                    if (pullType3 != null) {
                        int i = C20292114Lk.LIZ[pullType3.ordinal()];
                        if (i != 1 && i != 2) {
                            return;
                        }
                        String eventType4 = this.a;
                        Intrinsics.checkNotNullParameter(eventType4, "eventType");
                        param.addReqOffset(C2VariableStore.LJIIIZ(eventType4).LJIILLIIL);
                        param.addListReqCnt(C2VariableStore.LJIIZILJ(this.a));
                        String eventType5 = this.a;
                        Intrinsics.checkNotNullParameter(eventType5, "eventType");
                        param.addSessionReqCnt(C2VariableStore.LJIIIZ(eventType5).LJIJ);
                        String eventType6 = this.a;
                        Intrinsics.checkNotNullParameter(eventType6, "eventType");
                        int i2 = C2VariableStore.LJIIIZ(eventType6).LJJ;
                        String eventType7 = this.a;
                        Intrinsics.checkNotNullParameter(eventType7, "eventType");
                        int i3 = C2VariableStore.LJIIIZ(eventType7).LJJI;
                        param.addReqOffsetForAction(i2);
                        param.addListReqCntForAction(i3);
                        String eventType8 = this.a;
                        Intrinsics.checkNotNullParameter(eventType8, "eventType");
                        if (C2VariableStore.LJIIIZ(eventType8).LJJII && param.getPullType() == HangoutFeedRequestParam.PullType.LOAD_MORE && ((Boolean) FastRefreshWannaCardFixAB.LIZ.getValue()).booleanValue()) {
                            param.realReqType(RequestType.REFRESH);
                            param.pullType(pullType2.getValue());
                            param.setPullType(pullType2);
                        }
                        String eventType9 = this.a;
                        Intrinsics.checkNotNullParameter(eventType9, "eventType");
                        C2VariableStore.LJIIIZ(eventType9).LJJII = false;
                        String eventType10 = this.a;
                        Intrinsics.checkNotNullParameter(eventType10, "eventType");
                        String str2 = C2VariableStore.LJIIIZ(eventType10).LJIJJ;
                        C2VariableStore.LJIL(eventType10, "");
                        if (str2.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            param.addFeedAwemeGid(str2);
                        }
                        String eventType11 = this.a;
                        Intrinsics.checkNotNullParameter(eventType11, "eventType");
                        String str3 = C2VariableStore.LJIIIZ(eventType11).LJIJI;
                        if (str3.length() <= 0) {
                            return;
                        }
                        param.addEnterFromPage(str3);
                    }
                }

                @Override // X.InterfaceC552180LeP
                public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow, HangoutFeedListResponse hangoutFeedListResponse) {
                    C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
                }

                @Override // X.InterfaceC552180LeP
                public final void processNewResponse(HangoutFeedListResponse hangoutFeedListResponse, C2FeedAbsFlow flow, InterfaceC551120Lch interfaceC551120Lch) {
                    Integer numValueOf;
                    HangoutFeedListResponse response = hangoutFeedListResponse;
                    HangoutFeedRequestParam requestParams = (HangoutFeedRequestParam) interfaceC551120Lch;
                    Intrinsics.checkNotNullParameter(response, "response");
                    Intrinsics.checkNotNullParameter(flow, "flow");
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    C551130Lci.LIZJ(flow, requestParams);
                    if (requestParams.getPullType() == HangoutFeedRequestParam.PullType.REFRESH) {
                        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                        String str = this.a;
                        List<Aweme> feedList = response.getFeedList();
                        if (feedList != null) {
                            numValueOf = Integer.valueOf(feedList.size());
                        } else {
                            numValueOf = null;
                        }
                        int iAtLeastZeroInt = NullableExtensionsKt.atLeastZeroInt(numValueOf);
                        c2VariableStore.getClass();
                        C2VariableStore.LIZJ(iAtLeastZeroInt, str);
                        C2VariableStore.LIZ(this.a);
                        C2VariableStore.LJFF(this.a);
                        int iLJIIZILJ = C2VariableStore.LJIIZILJ(this.a);
                        List<Aweme> feedList2 = response.getFeedList();
                        if (feedList2 != null) {
                            Iterator<T> it = feedList2.iterator();
                            while (it.hasNext()) {
                                C1BCM.LJIJJ(iLJIIZILJ, (Aweme) it.next());
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // X.C1B4T
    public final void Hm0(HashMap<String, Object> map) {
        rl1(map);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, X.AbstractC552260LeX
    public final void Fl1(List newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        super.Fl1(newData);
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String str = this.M;
        c2VariableStore.getClass();
        C2VariableStore.LIZIZ(str);
        C2VariableStore.LIZLLL(newData.size(), this.M);
        String eventType = this.M;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C2VariableStore.LJIIIZ(eventType).LJJII = true;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Ml1(InterfaceC551120Lch interfaceC551120Lch) {
        HangoutFeedRequestParam requestParams = (HangoutFeedRequestParam) interfaceC551120Lch;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        super.Ml1(requestParams);
        this.K = requestParams;
        requestParams.updateRequestStartTime();
        if (Intrinsics.areEqual(requestParams.isInitialReq(), Boolean.TRUE)) {
            C14L9 c14l9LIZIZ = C14L6.LIZIZ();
            if (c14l9LIZIZ != null) {
                c14l9LIZIZ.LJI(requestParams);
                return;
            }
            return;
        }
        if (requestParams.getRealReqType() != RequestType.REFRESH) {
            return;
        }
        C14L6.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Tl1(Throwable throwable) {
        C14L9 c14l9LIZIZ;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        super.Tl1(throwable);
        HangoutFeedRequestParam hangoutFeedRequestParam = this.K;
        if (hangoutFeedRequestParam == null) {
            return;
        }
        hangoutFeedRequestParam.updateRequestEndTime();
        C20291914Li.LIZJ(hangoutFeedRequestParam, throwable);
        if (Intrinsics.areEqual(hangoutFeedRequestParam.isInitialReq(), Boolean.TRUE) && (c14l9LIZIZ = C14L6.LIZIZ()) != null) {
            c14l9LIZIZ.LJFF(hangoutFeedRequestParam);
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = this.M;
        c2VariableStore.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C2VariableStore.LJIIIZ(eventType).LJJI = 0;
        String eventType2 = this.M;
        Intrinsics.checkNotNullParameter(eventType2, "eventType");
        C2VariableStore.LJIIIZ(eventType2).LJJ = 0;
        super.ml1(map);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final InterfaceC551120Lch Nl1(HashMap map) {
        boolean z;
        int i;
        Object obj;
        StaggeredFeedRequestVM staggeredFeedRequestVM = this.L;
        if (staggeredFeedRequestVM != null) {
            z = staggeredFeedRequestVM.j;
        } else {
            z = true;
        }
        int i2 = C1920320zxj.LIZ;
        if (z) {
            i = C1920320zxj.LIZ;
        } else {
            i = C1920320zxj.LIZJ;
        }
        C20292614Lp c20292614Lp = HangoutFeedRequestParam.Companion;
        RequestType requestType = RequestType.APPEND;
        c20292614Lp.getClass();
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        HangoutFeedRequestParam.PullType pullType = HangoutFeedRequestParam.PullType.LOAD_MORE;
        HangoutFeedRequestParam hangoutFeedRequestParamLIZIZ = C20292614Lp.LIZIZ(c20292614Lp, pullType);
        hangoutFeedRequestParamLIZIZ.realReqType(requestType);
        hangoutFeedRequestParamLIZIZ.isInitialReq(z);
        hangoutFeedRequestParamLIZIZ.count(i);
        hangoutFeedRequestParamLIZIZ.setPullType(pullType);
        if (map != null) {
            obj = map.get("search_id_list");
        } else {
            obj = null;
        }
        hangoutFeedRequestParamLIZIZ.searchIdList((String) obj);
        C2VariableStore.INSTANCE.getClass();
        hangoutFeedRequestParamLIZIZ.addSearchQueryParams(C2VariableStore.LJIIL(C2VariableStore.LJIIIZ("homepage_hangout").LJ), C2VariableStore.LJIIL(C2VariableStore.LJIIIZ("homepage_hangout").LJI));
        return hangoutFeedRequestParamLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final InterfaceC551120Lch Ol1(HashMap map) {
        boolean z;
        int i;
        Object obj;
        Boolean bool;
        Object obj2;
        Object obj3;
        StaggeredFeedRequestVM staggeredFeedRequestVM = this.L;
        if (staggeredFeedRequestVM != null) {
            z = staggeredFeedRequestVM.j;
        } else {
            z = true;
        }
        int i2 = C1920320zxj.LIZ;
        if (z) {
            i = C1920320zxj.LIZ;
        } else {
            i = C1920320zxj.LIZIZ;
        }
        Integer num = null;
        if (map != null) {
            obj = map.get("outoftime_refresh");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        HangoutFeedRequestParam hangoutFeedRequestParamLIZ = HangoutFeedRequestParam.Companion.LIZ(RequestType.REFRESH, z, i);
        if (map != null) {
            obj2 = map.get("search_id_list");
        } else {
            obj2 = null;
        }
        hangoutFeedRequestParamLIZ.searchIdList((String) obj2);
        hangoutFeedRequestParamLIZ.isOutOfTimeRefresh(bool);
        C2VariableStore.INSTANCE.getClass();
        hangoutFeedRequestParamLIZ.addSearchQueryParams(C2VariableStore.LJIIL(C2VariableStore.LJIIIZ("homepage_hangout").LJ), C2VariableStore.LJIIL(C2VariableStore.LJIIIZ("homepage_hangout").LJI));
        if (C2CommonParamExp.LIZ()) {
            if (map != null) {
                obj3 = map.get("refresh_type");
            } else {
                obj3 = null;
            }
            if (obj3 instanceof Integer) {
                num = (Integer) obj3;
            }
            hangoutFeedRequestParamLIZ.addRefreshType(NullableExtensionsKt.atLeastZeroInt(num));
        }
        return hangoutFeedRequestParamLIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final HangoutFeedListResponse Pl1(InterfaceC551120Lch interfaceC551120Lch) throws ExecutionException, JSONException, InterruptedException {
        boolean zBooleanValue;
        AbstractC1632670sTm abstractC1632670sTm;
        int sourceType;
        HangoutFeedRequestParam requestParams = (HangoutFeedRequestParam) interfaceC551120Lch;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        StaggeredFeedRequestVM staggeredFeedRequestVM = this.L;
        HangoutFeedListResponse hangoutFeedListResponseLIZIZ = null;
        if (staggeredFeedRequestVM != null) {
            RequestType requestType = requestParams.getRealReqType();
            if (requestType == null) {
                Integer numM430getPullType = requestParams.m430getPullType();
                int value = HangoutFeedRequestParam.PullType.LOAD_MORE.getValue();
                if (numM430getPullType != null && numM430getPullType.intValue() == value) {
                    requestType = RequestType.APPEND;
                } else {
                    requestType = RequestType.REFRESH;
                }
            }
            StaggeredFeedRequestVM staggeredFeedRequestVM2 = this.L;
            if (staggeredFeedRequestVM2 != null) {
                zBooleanValue = staggeredFeedRequestVM2.j;
            } else {
                zBooleanValue = true;
            }
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            requestParams.reset();
            Boolean boolIsInitialReq = requestParams.isInitialReq();
            Boolean bool = Boolean.TRUE;
            boolean zAreEqual = Intrinsics.areEqual(boolIsInitialReq, bool);
            boolean z = false;
            if (zAreEqual) {
                staggeredFeedRequestVM.g.getAndSet(0);
                staggeredFeedRequestVM.Zk1(requestParams);
            } else if (requestType == RequestType.REFRESH) {
                staggeredFeedRequestVM.g.getAndSet(0);
                staggeredFeedRequestVM.Zk1(requestParams);
                Bundle andSet = staggeredFeedRequestVM.c.getAndSet(null);
                if (andSet != null) {
                    String string = andSet.getString("fe_extra_params");
                    if (string == null) {
                        string = "";
                    }
                    requestParams.feExtraParams(string);
                }
                requestParams.outPullCount(0);
            } else if (requestType == RequestType.APPEND) {
                requestParams.outPullCount(staggeredFeedRequestVM.g.get());
                if (((Boolean) HangoutShowButtonAB.LIZ.getValue()).booleanValue()) {
                    HangoutRouteService hangoutRouteService = HangoutRouteService.a;
                    requestParams.fromGid(HangoutRouteService.e.LIZ());
                }
            }
            staggeredFeedRequestVM.g.incrementAndGet();
            if ((zBooleanValue || Intrinsics.areEqual(requestParams.isInitialReq(), bool)) && (abstractC1632670sTm = (AbstractC1632670sTm) ((AtomicReference) staggeredFeedRequestVM.h.getValue()).getAndSet(null)) != null) {
                hangoutFeedListResponseLIZIZ = (HangoutFeedListResponse) abstractC1632670sTm.LIZ();
                if (hangoutFeedListResponseLIZIZ != null) {
                    sourceType = hangoutFeedListResponseLIZIZ.getSourceType();
                } else {
                    sourceType = 1;
                }
                requestParams.sourceType(sourceType);
                if (requestParams.getSourceType() == 1) {
                    requestParams.updateNetFlag(true);
                    requestParams.updateResponseCnt(hangoutFeedListResponseLIZIZ.getCount());
                }
            } else {
                if (staggeredFeedRequestVM.i) {
                    HangoutCardDataManager hangoutCardDataManager = HangoutCardDataManager.LIZ;
                    RequestType realReqType = requestParams.getRealReqType();
                    if (realReqType == null) {
                        realReqType = requestType;
                    }
                    Boolean boolIsInitialReq2 = requestParams.isInitialReq();
                    if (boolIsInitialReq2 != null) {
                        zBooleanValue = boolIsInitialReq2.booleanValue();
                    }
                    if (zBooleanValue) {
                        C1632680sTn<CardListResponse> c1632680sTn = HangoutCardDataManager.LIZLLL.get();
                        if (c1632680sTn == null || (c1632680sTn.getCount() == 0 && HangoutCardDataManager.LIZ(c1632680sTn) == null)) {
                            hangoutCardDataManager.LIZIZ(CardRequestParam.PullTrigger.INIT);
                        }
                    } else if (realReqType == RequestType.REFRESH) {
                        hangoutCardDataManager.LIZIZ(CardRequestParam.PullTrigger.REFRESH);
                    } else if (realReqType == RequestType.APPEND) {
                        hangoutCardDataManager.LIZIZ(CardRequestParam.PullTrigger.LOAD_MORE);
                    }
                }
                requestParams.sourceType(1);
                requestParams.generateRealTimeRecommendData();
                RequestType requestType2 = RequestType.APPEND;
                if (requestType == requestType2) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("event_type", "loadmore_request");
                    eventMapBuilderNewBuilder.appendParam("enter_from", C1BKR.LIZIZ.getEventType());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_loadmore", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobLoadMoreRequest", "()V", "0");
                }
                if (staggeredFeedRequestVM.e.get()) {
                    requestParams.count(C1920320zxj.LIZ);
                }
                hangoutFeedListResponseLIZIZ = HangoutFeedApi.LIZIZ(requestParams);
                List<Aweme> feedList = hangoutFeedListResponseLIZIZ.getFeedList();
                if (feedList != null && !feedList.isEmpty()) {
                    staggeredFeedRequestVM.e.compareAndSet(true, false);
                }
                requestParams.updateResponseCnt(hangoutFeedListResponseLIZIZ.getCount());
                if (requestType == requestType2) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", C1BKR.LIZIZ.getEventType());
                    eventMapBuilderNewBuilder2.appendParam("event_type", "loadmore_succeed");
                    eventMapBuilderNewBuilder2.appendParam("is_memory_used", 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_loadmore", eventMapBuilderNewBuilder2.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobLoadMoreSuccess", "(Z)V", "0");
                }
                HangoutCardDataManager hangoutCardDataManager2 = HangoutCardDataManager.LIZ;
                CardListResponse cardListResponseLIZ = HangoutCardDataManager.LIZ(HangoutCardDataManager.LIZLLL.get());
                if (cardListResponseLIZ == null || cardListResponseLIZ.getCardList() == null) {
                    CollectionsKt__CollectionsKt.emptyList();
                }
                List<Aweme> feedList2 = hangoutFeedListResponseLIZIZ.getFeedList();
                if (feedList2 == null || feedList2.isEmpty()) {
                    z = true;
                }
                boolean z2 = !z;
                if (!staggeredFeedRequestVM.f && z2) {
                    staggeredFeedRequestVM.f = true;
                    return hangoutFeedListResponseLIZIZ;
                }
            }
        }
        return hangoutFeedListResponseLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Rl1(InterfaceC551120Lch requestParams, Object obj) {
        HangoutFeedListResponse response = (HangoutFeedListResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        yl1(response.getFeedList(), response.isHasMore());
    }

    public final void Xl1(StaggeredFeedRequestVM vm, Fragment owner) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.L = vm;
        vm.k.observe(owner, new C506470Jms(new ALambdaS924S0100000_40(this, 12)));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Jl1(InterfaceC551120Lch interfaceC551120Lch, HangoutFeedListResponse hangoutFeedListResponse) {
        StaggeredFeedRequestVM staggeredFeedRequestVM;
        List<Aweme> feedList;
        HangoutFeedRequestParam requestParams = (HangoutFeedRequestParam) interfaceC551120Lch;
        HangoutFeedListResponse hangoutFeedListResponse2 = hangoutFeedListResponse;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        super.Jl1(requestParams, hangoutFeedListResponse2);
        requestParams.updateRequestEndTime();
        if (Intrinsics.areEqual(requestParams.isOutOfTime(), Boolean.TRUE) && hangoutFeedListResponse2 != null && (feedList = hangoutFeedListResponse2.getFeedList()) != null) {
            for (Aweme aweme : feedList) {
                Intrinsics.checkNotNullParameter(aweme, "<this>");
                aweme.putOtherParams("IS_OUT_OF_TIME", Boolean.TRUE);
            }
        }
        C20291914Li.LIZJ(requestParams, null);
        if (Intrinsics.areEqual(requestParams.isInitialReq(), Boolean.TRUE)) {
            C14L9 c14l9LIZIZ = C14L6.LIZIZ();
            if (c14l9LIZIZ != null) {
                c14l9LIZIZ.LIZJ(requestParams, hangoutFeedListResponse2);
            }
            if (hangoutFeedListResponse2 != null && (staggeredFeedRequestVM = this.L) != null) {
                staggeredFeedRequestVM.j = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    /* renamed from: Sl1 */
    public final void Xl1(InterfaceC551120Lch requestParams, Object obj) {
        List<Aweme> mutableList;
        int i;
        HangoutFeedListResponse response = (HangoutFeedListResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        List<Aweme> feedList = response.getFeedList();
        if (feedList != null && !feedList.isEmpty()) {
            C09B3<Integer> c09b3 = this.N;
            if (c09b3.getValue() == null && Intrinsics.areEqual(BaseDataFlowViewModel.this.h.getValue(), Boolean.TRUE)) {
                i = 1;
            } else {
                i = 0;
            }
            c09b3.setValue(i);
            mutableList = response.getFeedList();
        } else {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) nl1());
        }
        Dl1(mutableList, response.isHasMore(), false);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, X.AbstractC552260LeX, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void Dl1(List<Aweme> list, boolean z, boolean z2) {
        C395500FVx<Boolean> c395500FVx;
        super.Dl1(list, z, false);
        StaggeredFeedRequestVM staggeredFeedRequestVM = this.L;
        if (staggeredFeedRequestVM != null && (c395500FVx = staggeredFeedRequestVM.k) != null) {
            c395500FVx.postValue(Boolean.FALSE);
        }
    }
}
