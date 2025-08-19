package X;

import Y.AConsumerS113S0100000_26;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ai.ab.ECAiSearchEnableRecreatePage;
import com.ss.android.ugc.aweme.ai.data.AiStreamCommandArgs;
import com.ss.android.ugc.aweme.ai.data.ECAiSseData;
import com.ss.android.ugc.aweme.ai.data.Location;
import com.ss.android.ugc.aweme.ai.data.UpdateId;
import com.ss.android.ugc.aweme.ai.fragment.ECAiSearchResultFragment;
import com.ss.android.ugc.aweme.ai.recreate.AiRecreateDataCache;
import com.ss.android.ugc.aweme.ai.recreate.AiSearchRecreateParam;
import com.ss.android.ugc.aweme.ai.recreate.AiSearchRecreateResult;
import com.ss.android.ugc.aweme.ai.repo.ECAiSearchRequestParam;
import com.ss.android.ugc.aweme.ai.viewmodel.ECAiSearchRequestViewModel;
import com.ss.android.ugc.aweme.discover.commodity.ai.ECAiLynxCardDataViewModel;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.FeedSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.LoadMoreConfig;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.Style;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.SuspensionLayer;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.result.LoadStatus;
import com.ss.android.ugc.aweme.search.common.result.RefreshTrigger;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0gmv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183260gmv extends C1183440gnD {
    public final Gson b;
    public ECSearchParam c;
    public WeakReference<ESCommonList> d;
    public WeakReference<ECAiSearchResultFragment> e;
    public final QLiveData<LoadStatus> f;
    public C0YWL g;
    public ECSearchCommodityResponse h;
    public final ECAiSearchRequestParam i;
    public LogPbBean j;
    public ECAiSearchRequestViewModel k;
    public ECAiLynxCardDataViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<Triple<Integer, ECSearchCommodityResponse, AiStreamCommandArgs>> f3011m;
    public final QLiveData<Object> n;
    public final QLiveData<Pair<AiStreamCommandArgs, Object>> o;
    public ECSearchCommodityResponse p;
    public final C1183290gmy q;
    public boolean r;
    public ECSearchCommodityResponse s;

    /* renamed from: t, reason: collision with root package name */
    public final C1183280gmx f3012t;
    public final C1183270gmw u;

    public final List<SearchAggregateCommodity> getItems() {
        ESCommonList eSCommonList;
        WeakReference<ESCommonList> weakReference = this.d;
        if (weakReference != null && (eSCommonList = weakReference.get()) != null) {
            return eSCommonList.getItemList();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0gmw] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0gmx] */
    public C1183260gmv() {
        super(0);
        this.b = GsonHolder.LIZIZ().getGson();
        this.f = new QLiveData<>();
        this.i = new ECAiSearchRequestParam();
        this.f3011m = new QLiveData<>();
        this.n = new QLiveData<>();
        this.o = new QLiveData<>();
        this.q = new C1183290gmy();
        this.f3012t = new InterfaceC1181760gkV() { // from class: X.0gmx
            @Override // X.InterfaceC1181760gkV
            public final int LIZ() {
                return 100;
            }

            @Override // X.InterfaceC1181760gkV
            public final String getLevel() {
                List<SearchAggregateCommodity> items;
                SearchAggregateCommodity searchAggregateCommodity;
                ECAiSearchResultFragment eCAiSearchResultFragment;
                WeakReference<ECAiSearchResultFragment> weakReference = this.LIZ.e;
                boolean z = false;
                if (weakReference != null && (eCAiSearchResultFragment = weakReference.get()) != null && !eCAiSearchResultFragment.isAdded()) {
                    z = true;
                }
                if (z || (items = this.LIZ.getItems()) == null || (searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.lastOrNull((List) items)) == null) {
                    return null;
                }
                return searchAggregateCommodity.getLevel();
            }
        };
        this.u = new InterfaceC1183310gn0() { // from class: X.0gmw
            public long LIZ;

            @Override // X.InterfaceC1183310gn0
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1183310gn0
            public final void LIZ() {
                this.LIZIZ.f.postValue(LoadStatus.LoadMoreEnd);
            }

            @Override // X.InterfaceC1183310gn0
            public final void LIZJ() {
                C1183260gmv c1183260gmv = this.LIZIZ;
                c1183260gmv.r = false;
                C1183290gmy c1183290gmy = c1183260gmv.q;
                c1183290gmy.LIZ = 0L;
                c1183290gmy.LIZIZ = 0L;
                c1183290gmy.LIZJ = 0L;
                c1183290gmy.LIZLLL = 0L;
                c1183290gmy.LJ = 0L;
                c1183290gmy.LJFF = 0L;
                c1183290gmy.LJI = 0L;
                c1183290gmy.LJII = 0L;
                c1183290gmy.LJIIIIZZ = 0;
                c1183290gmy.LJIIIZ = 0L;
                c1183290gmy.LJIIJ = false;
                c1183290gmy.getClass();
                c1183290gmy.LIZ = System.currentTimeMillis();
            }

            @Override // X.InterfaceC1183310gn0
            public final void LIZLLL(int i) {
                if (i != 1) {
                    if (i == 2) {
                        this.LIZIZ.f.postValue(LoadStatus.LoadMoreError);
                    }
                } else {
                    this.LIZIZ.f.postValue(LoadStatus.InitializeError);
                    this.LIZIZ.r = false;
                }
            }

            @Override // X.InterfaceC1183310gn0
            public final void LJ(int i) {
                if (i != 1) {
                    if (i == 2) {
                        this.LIZIZ.f.postValue(LoadStatus.LoadMoreIn);
                    }
                } else {
                    this.LIZ = System.currentTimeMillis();
                    this.LIZIZ.f.postValue(LoadStatus.Initialize);
                }
            }

            @Override // X.InterfaceC1183310gn0
            public final void LJFF(ECSearchCommodityResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                C1183260gmv c1183260gmv = this.LIZIZ;
                c1183260gmv.getClass();
                c1183260gmv.f.postValue(LoadStatus.LoadMoreSuccess);
                c1183260gmv.bl1(2, response, null);
            }

            @Override // X.InterfaceC1183310gn0
            public final void LJII(ECAiSseData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZIZ.f.postValue(LoadStatus.InitializeSuccess);
                this.LIZIZ.j = data.getLogPb();
                C1183290gmy c1183290gmy = this.LIZIZ.q;
                c1183290gmy.getClass();
                c1183290gmy.LIZIZ = System.currentTimeMillis();
            }

            @Override // X.InterfaceC1183310gn0
            public final void LJI(AiSearchRecreateResult recreateData) {
                ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel;
                Intrinsics.checkNotNullParameter(recreateData, "recreateData");
                Map<String, List<Object>> appendData = recreateData.getAppendData();
                if (appendData != null && (eCAiLynxCardDataViewModel = this.LIZIZ.l) != null) {
                    ((Map) eCAiLynxCardDataViewModel.a.getValue()).putAll(appendData);
                }
                ECSearchCommodityResponse eCSearchCommodityResponse = new ECSearchCommodityResponse();
                eCSearchCommodityResponse.LJJLIIJ(recreateData.getBizData());
                eCSearchCommodityResponse.LJJLJ(recreateData.getPageData());
                eCSearchCommodityResponse.setLogPb(recreateData.getLogPb());
                this.LIZIZ.el1(eCSearchCommodityResponse);
                this.LIZIZ.Zk1(1, eCSearchCommodityResponse, null);
                Object updateCardData = recreateData.getUpdateCardData();
                if (updateCardData != null) {
                    C1183260gmv c1183260gmv = this.LIZIZ;
                    ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel2 = c1183260gmv.l;
                    if (eCAiLynxCardDataViewModel2 != null) {
                        eCAiLynxCardDataViewModel2.f = updateCardData;
                    }
                    c1183260gmv.n.postValue(updateCardData);
                }
            }

            @Override // X.InterfaceC1183310gn0
            public final void LJIIIIZZ(SearchResultParam searchResultParam) {
                ECAiSearchResultFragment eCAiSearchResultFragment;
                BizData bizDataLJJLIIIJLJLI;
                PageData pageDataLJJLIIIJLLLLLLLZ;
                Map<String, List<Object>> map;
                int iHashCode;
                ECAiSearchResultFragment eCAiSearchResultFragment2;
                final int iHashCode2;
                ECAiSearchResultFragment eCAiSearchResultFragment3;
                C1183260gmv c1183260gmv = this.LIZIZ;
                c1183260gmv.r = false;
                ECSearchParam eCSearchParam = c1183260gmv.c;
                WeakReference<ECAiSearchResultFragment> weakReference = c1183260gmv.e;
                if (weakReference != null) {
                    eCAiSearchResultFragment = weakReference.get();
                } else {
                    eCAiSearchResultFragment = null;
                }
                C1183260gmv.cl1(1, eCSearchParam, searchResultParam, eCAiSearchResultFragment, this.LIZ);
                this.LIZ = 0L;
                if (ECAiSearchEnableRecreatePage.LIZ()) {
                    C1183260gmv c1183260gmv2 = this.LIZIZ;
                    c1183260gmv2.getClass();
                    Object obj = null;
                    final AiSearchRecreateResult aiSearchRecreateResult = new AiSearchRecreateResult(null, null, null, null, null, null);
                    ECSearchCommodityResponse eCSearchCommodityResponse = c1183260gmv2.s;
                    if (eCSearchCommodityResponse != null) {
                        bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI();
                    } else {
                        bizDataLJJLIIIJLJLI = null;
                    }
                    aiSearchRecreateResult.setBizData(bizDataLJJLIIIJLJLI);
                    ECSearchCommodityResponse eCSearchCommodityResponse2 = c1183260gmv2.s;
                    if (eCSearchCommodityResponse2 != null) {
                        pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse2.LJJLIIIJLLLLLLLZ();
                    } else {
                        pageDataLJJLIIIJLLLLLLLZ = null;
                    }
                    aiSearchRecreateResult.setPageData(pageDataLJJLIIIJLLLLLLLZ);
                    aiSearchRecreateResult.setLogPb(c1183260gmv2.j);
                    ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel = c1183260gmv2.l;
                    if (eCAiLynxCardDataViewModel != null) {
                        map = (Map) eCAiLynxCardDataViewModel.a.getValue();
                    } else {
                        map = null;
                    }
                    aiSearchRecreateResult.setAppendData(map);
                    ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel2 = c1183260gmv2.l;
                    if (eCAiLynxCardDataViewModel2 != null) {
                        obj = eCAiLynxCardDataViewModel2.f;
                    }
                    aiSearchRecreateResult.setUpdateCardData(obj);
                    WeakReference<ECAiSearchResultFragment> weakReference2 = c1183260gmv2.e;
                    if (weakReference2 != null && (eCAiSearchResultFragment3 = weakReference2.get()) != null) {
                        iHashCode = eCAiSearchResultFragment3.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    aiSearchRecreateResult.setSearchId(C1171180gTR.LIZIZ(iHashCode));
                    Lazy lazy = AiRecreateDataCache.LIZ;
                    WeakReference<ECAiSearchResultFragment> weakReference3 = c1183260gmv2.e;
                    if (weakReference3 != null && (eCAiSearchResultFragment2 = weakReference3.get()) != null && (iHashCode2 = eCAiSearchResultFragment2.hashCode()) != 0) {
                        Task.callInBackground(new Callable() { // from class: X.02JR
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Object objCreateFailure;
                                int i = iHashCode2;
                                try {
                                    AiRecreateDataCache.LIZ().storeString(AiRecreateDataCache.LIZIZ(i), GsonUtil.getGson().toJson(aiSearchRecreateResult));
                                    AiRecreateDataCache.LIZ().storeInt("ai_search_response_count", AiRecreateDataCache.LIZ().getInt("ai_search_response_count", 0) + 1);
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ai.recreate.AiRecreateDataCache$savePageData$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                return Result.m1865boximpl(objCreateFailure);
                            }
                        });
                    }
                }
            }

            @Override // X.InterfaceC1183310gn0
            public final void LJIIJ(int i, SearchResultParam searchResultParam) {
                ECAiSearchResultFragment eCAiSearchResultFragment;
                if (i != 1) {
                    if (i == 2) {
                        this.LIZIZ.f.postValue(LoadStatus.LoadMoreError);
                        return;
                    }
                    return;
                }
                C1183260gmv c1183260gmv = this.LIZIZ;
                c1183260gmv.r = false;
                this.LIZ = 0L;
                c1183260gmv.f.postValue(LoadStatus.InitializeError);
                C1183290gmy c1183290gmy = this.LIZIZ.q;
                c1183290gmy.getClass();
                c1183290gmy.LJFF = System.currentTimeMillis();
                this.LIZIZ.dl1();
                C1183260gmv c1183260gmv2 = this.LIZIZ;
                ECSearchParam eCSearchParam = c1183260gmv2.c;
                WeakReference<ECAiSearchResultFragment> weakReference = c1183260gmv2.e;
                if (weakReference != null) {
                    eCAiSearchResultFragment = weakReference.get();
                } else {
                    eCAiSearchResultFragment = null;
                }
                C1183260gmv.cl1(0, eCSearchParam, searchResultParam, eCAiSearchResultFragment, this.LIZ);
            }

            @Override // X.InterfaceC1183310gn0
            public final void LJIIIZ(int i, String str, AiStreamCommandArgs aiStreamCommandArgs, Object obj) {
                String cardId;
                this.LIZIZ.r = true;
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != 1464982495) {
                        if (iHashCode != 1697019801) {
                            if (iHashCode == 1697406744 && str.equals("UpdatePage")) {
                                String jSONString = null;
                                try {
                                    Gson gson = this.LIZIZ.b;
                                    if (obj != null) {
                                        jSONString = FormatExtensionKtKt.toJSONString(obj);
                                    }
                                    ECSearchCommodityResponse eCSearchCommodityResponse = (ECSearchCommodityResponse) gson.fromJson(jSONString, ECSearchCommodityResponse.class);
                                    if (eCSearchCommodityResponse != null) {
                                        this.LIZIZ.el1(eCSearchCommodityResponse);
                                        this.LIZIZ.Zk1(i, eCSearchCommodityResponse, aiStreamCommandArgs);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.vie1.ECAiSearchResultListViewModel$requestListener$1", "onSseRequestCmdProcess", "java/lang/Exception", ProfileManager.VERSION);
                                    return;
                                }
                            }
                            return;
                        }
                        if (str.equals("UpdateCard") && aiStreamCommandArgs != null && obj != null) {
                            C1183260gmv c1183260gmv = this.LIZIZ;
                            ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel = c1183260gmv.l;
                            if (eCAiLynxCardDataViewModel != null) {
                                eCAiLynxCardDataViewModel.f = obj;
                            }
                            c1183260gmv.n.postValue(obj);
                            return;
                        }
                        return;
                    }
                    if (str.equals("AppendContent") && aiStreamCommandArgs != null && obj != null) {
                        ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel2 = this.LIZIZ.l;
                        if (eCAiLynxCardDataViewModel2 != null) {
                            Location location = aiStreamCommandArgs.getLocation();
                            if (location == null || (cardId = location.getCardId()) == null) {
                                cardId = "";
                            }
                            Map map = (Map) eCAiLynxCardDataViewModel2.a.getValue();
                            Object arrayList = map.get(cardId);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                map.put(cardId, arrayList);
                            }
                            ((List) arrayList).add(obj);
                        }
                        this.LIZIZ.o.postValue(new Pair<>(aiStreamCommandArgs, obj));
                    }
                }
            }
        };
    }

    public final void dl1() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iHashCode;
        String enterFrom;
        String enterMethod;
        String keyword;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        ECAiSearchResultFragment eCAiSearchResultFragment;
        AbstractC621880OKp<C1183330gn2> abstractC621880OKp = new AbstractC621880OKp<C1183330gn2>() { // from class: X.0gn2
        };
        C1183290gmy monitorData = this.q;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        long j = monitorData.LIZIZ;
        long j2 = monitorData.LIZ;
        long j3 = j - j2;
        long j4 = monitorData.LIZJ;
        if (j4 != 0) {
            i = 1;
        } else {
            i = 0;
        }
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j4 - j2, 0L);
        long j5 = monitorData.LIZLLL;
        if (j5 != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        long jCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(j5 - monitorData.LIZ, 0L);
        long j6 = monitorData.LJII;
        if (j6 != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        long jCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(j6 - monitorData.LIZ, 0L);
        long jCoerceAtLeast4 = RangesKt___RangesKt.coerceAtLeast(monitorData.LJII - monitorData.LJI, 0L);
        long j7 = monitorData.LJFF;
        if (j7 != 0) {
            i4 = 1;
        } else {
            i4 = 0;
        }
        long jCoerceAtLeast5 = RangesKt___RangesKt.coerceAtLeast(j7 - monitorData.LIZ, 0L);
        long j8 = monitorData.LJ;
        if (j8 != 0) {
            i5 = 1;
        } else {
            i5 = 0;
        }
        long jCoerceAtLeast6 = RangesKt___RangesKt.coerceAtLeast(j8 - monitorData.LIZ, 0L);
        long jCoerceAtLeast7 = RangesKt___RangesKt.coerceAtLeast(monitorData.LJIIIZ - monitorData.LIZ, 0L);
        boolean z = monitorData.LJIIJ;
        abstractC621880OKp.LIZJ("loading_cost", String.valueOf(j3));
        abstractC621880OKp.LIZJ("is_think_finish", String.valueOf(i));
        abstractC621880OKp.LIZJ("think_cost", String.valueOf(jCoerceAtLeast));
        abstractC621880OKp.LIZJ("is_summary_finish", String.valueOf(i2));
        abstractC621880OKp.LIZJ("summary_cost", String.valueOf(jCoerceAtLeast2));
        abstractC621880OKp.LIZJ("is_goods_finish", String.valueOf(i3));
        abstractC621880OKp.LIZJ("goods_cost", String.valueOf(jCoerceAtLeast3));
        abstractC621880OKp.LIZJ("view_draw_cost", String.valueOf(jCoerceAtLeast4));
        abstractC621880OKp.LIZJ("is_error_finish", String.valueOf(i4));
        abstractC621880OKp.LIZJ("error_cost", String.valueOf(jCoerceAtLeast5));
        abstractC621880OKp.LIZJ("is_empty_finish", String.valueOf(i5));
        abstractC621880OKp.LIZJ("empty_cost", String.valueOf(jCoerceAtLeast6));
        abstractC621880OKp.LIZJ("finish_method", String.valueOf(monitorData.LJIIIIZZ));
        abstractC621880OKp.LIZJ("keyboard_cost", String.valueOf(jCoerceAtLeast7));
        abstractC621880OKp.LIZJ("is_keyboard_finish", String.valueOf(z ? 1 : 0));
        WeakReference<ECAiSearchResultFragment> weakReference = this.e;
        if (weakReference != null && (eCAiSearchResultFragment = weakReference.get()) != null) {
            iHashCode = eCAiSearchResultFragment.hashCode();
        } else {
            iHashCode = 0;
        }
        abstractC621880OKp.LIZJ("search_id", C1171180gTR.LIZIZ(iHashCode));
        ECSearchParam eCSearchParam = this.c;
        String enterFromSecond = null;
        if (eCSearchParam != null) {
            enterFrom = eCSearchParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        abstractC621880OKp.LIZJ("enter_from", enterFrom);
        ECSearchParam eCSearchParam2 = this.c;
        if (eCSearchParam2 != null && (searchResultParam2 = eCSearchParam2.getSearchResultParam()) != null) {
            enterMethod = searchResultParam2.getEnterMethod();
        } else {
            enterMethod = null;
        }
        abstractC621880OKp.LIZJ("enter_method", enterMethod);
        abstractC621880OKp.LIZJ("log_pb", FormatExtensionKtKt.toJSONString(this.j));
        ECSearchParam eCSearchParam3 = this.c;
        if (eCSearchParam3 != null && (searchResultParam = eCSearchParam3.getSearchResultParam()) != null) {
            keyword = searchResultParam.getKeyword();
        } else {
            keyword = null;
        }
        abstractC621880OKp.LIZJ("search_keyword", keyword);
        ECSearchParam eCSearchParam4 = this.c;
        if (eCSearchParam4 != null) {
            enterFromSecond = eCSearchParam4.getEnterFromSecond();
        }
        abstractC621880OKp.LIZJ("enter_from_second", enterFromSecond);
        abstractC621880OKp.LIZLLL();
        C1183290gmy c1183290gmy = this.q;
        c1183290gmy.LIZ = 0L;
        c1183290gmy.LIZIZ = 0L;
        c1183290gmy.LIZJ = 0L;
        c1183290gmy.LIZLLL = 0L;
        c1183290gmy.LJ = 0L;
        c1183290gmy.LJFF = 0L;
        c1183290gmy.LJI = 0L;
        c1183290gmy.LJII = 0L;
        c1183290gmy.LJIIIIZZ = 0;
        c1183290gmy.LJIIIZ = 0L;
        c1183290gmy.LJIIJ = false;
    }

    public final void el1(ECSearchCommodityResponse eCSearchCommodityResponse) {
        ECAiSearchResultFragment eCAiSearchResultFragment;
        int cursor;
        LoadMoreConfig loadMoreConfig;
        LoadMoreConfig loadMoreConfig2;
        if (eCSearchCommodityResponse.getLogPb() == null) {
            eCSearchCommodityResponse.setLogPb(this.j);
        }
        ECAiSearchRequestParam eCAiSearchRequestParam = this.i;
        WeakReference<ECAiSearchResultFragment> weakReference = this.e;
        if (weakReference != null) {
            eCAiSearchResultFragment = weakReference.get();
        } else {
            eCAiSearchResultFragment = null;
        }
        C901960ZJv.LIZ(eCAiSearchRequestParam, eCSearchCommodityResponse, eCAiSearchResultFragment);
        ECAiSearchRequestParam eCAiSearchRequestParam2 = this.i;
        BizData bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI();
        boolean z = false;
        if (bizDataLJJLIIIJLJLI != null && (loadMoreConfig2 = bizDataLJJLIIIJLJLI.getLoadMoreConfig()) != null) {
            cursor = loadMoreConfig2.getCursor();
        } else {
            cursor = 0;
        }
        eCAiSearchRequestParam2.cursor = cursor;
        ECAiSearchRequestParam eCAiSearchRequestParam3 = this.i;
        BizData bizDataLJJLIIIJLJLI2 = eCSearchCommodityResponse.LJJLIIIJLJLI();
        if (bizDataLJJLIIIJLJLI2 != null && (loadMoreConfig = bizDataLJJLIIIJLJLI2.getLoadMoreConfig()) != null && loadMoreConfig.getHasMore()) {
            z = true;
        }
        eCAiSearchRequestParam3.setHasMore(z);
    }

    public final void al1(RefreshTrigger refresh) {
        String enterMethod;
        Map<String, ? extends Object> extraRequestParams;
        Context context;
        ECAiSearchResultFragment eCAiSearchResultFragment;
        SearchResultParam searchResultParam;
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        if (this.r) {
            this.q.LJIIIIZZ = 1;
            dl1();
        }
        ECAiSearchRequestParam eCAiSearchRequestParam = this.i;
        eCAiSearchRequestParam.cursor = 0;
        eCAiSearchRequestParam.level = "";
        eCAiSearchRequestParam.shownCount = 0;
        eCAiSearchRequestParam.originalSearchId = null;
        ECSearchParam eCSearchParam = this.c;
        if (eCSearchParam != null && (searchResultParam = eCSearchParam.getSearchResultParam()) != null) {
            enterMethod = searchResultParam.getEnterMethod();
        } else {
            enterMethod = null;
        }
        eCAiSearchRequestParam.searchSource = enterMethod;
        ECAiSearchRequestParam eCAiSearchRequestParam2 = this.i;
        ECSearchParam eCSearchParam2 = this.c;
        if (eCSearchParam2 != null) {
            extraRequestParams = eCSearchParam2.getExtraRequestParams();
        } else {
            extraRequestParams = null;
        }
        eCAiSearchRequestParam2.extraRequestParams = extraRequestParams;
        ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel = this.l;
        if (eCAiLynxCardDataViewModel != null) {
            ((Map) eCAiLynxCardDataViewModel.a.getValue()).clear();
        }
        this.s = null;
        ECAiSearchRequestViewModel eCAiSearchRequestViewModel = this.k;
        if (eCAiSearchRequestViewModel != null) {
            ECAiSearchRequestParam reqParam = this.i;
            Intrinsics.checkNotNullParameter(reqParam, "reqParam");
            eCAiSearchRequestViewModel.e = reqParam;
        }
        if (!AccountProxyService.userService().isLogin()) {
            WeakReference<ECAiSearchResultFragment> weakReference = this.e;
            if (weakReference != null && (eCAiSearchResultFragment = weakReference.get()) != null) {
                context = eCAiSearchResultFragment.getContext();
            } else {
                context = null;
            }
            AccountProxyService.showLogin(context, "search_ecommerce", "enter_search_ecommerce_tab", null, new AccountProxyService.OnLoginCallback() { // from class: X.0gmu
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    if (AccountProxyService.userService().isLogin()) {
                        ECAiSearchRequestViewModel eCAiSearchRequestViewModel2 = this.a.k;
                        if (eCAiSearchRequestViewModel2 != null) {
                            Gson gson = ECAiSearchRequestViewModel.p;
                            eCAiSearchRequestViewModel2.bl1(1, null);
                            return;
                        }
                        return;
                    }
                    this.a.f.setValue(LoadStatus.UserLogin);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    this.a.f.setValue(LoadStatus.UserLogin);
                }
            });
            return;
        }
        ECAiSearchRequestViewModel eCAiSearchRequestViewModel2 = this.k;
        if (eCAiSearchRequestViewModel2 == null) {
            return;
        }
        Gson gson = ECAiSearchRequestViewModel.p;
        eCAiSearchRequestViewModel2.bl1(1, null);
    }

    public final void Zk1(int i, ECSearchCommodityResponse response, AiStreamCommandArgs aiStreamCommandArgs) {
        String update_id;
        String update_id2;
        Intrinsics.checkNotNullParameter(response, "response");
        String str = "";
        if (aiStreamCommandArgs == null || (update_id = aiStreamCommandArgs.getUpdate_id()) == null) {
            update_id = "";
        }
        if (Intrinsics.areEqual(update_id, UpdateId.Empty.getValue())) {
            C1183290gmy c1183290gmy = this.q;
            c1183290gmy.getClass();
            c1183290gmy.LJ = System.currentTimeMillis();
            dl1();
            this.f.postValue(LoadStatus.InitializeEmpty);
            return;
        }
        if (aiStreamCommandArgs != null && (update_id2 = aiStreamCommandArgs.getUpdate_id()) != null) {
            str = update_id2;
        }
        if (Intrinsics.areEqual(str, UpdateId.Result.getValue())) {
            C1183290gmy c1183290gmy2 = this.q;
            c1183290gmy2.getClass();
            c1183290gmy2.LJI = System.currentTimeMillis();
            C1183290gmy c1183290gmy3 = this.q;
            c1183290gmy3.getClass();
            c1183290gmy3.LJII = System.currentTimeMillis();
            dl1();
        }
        bl1(i, response, aiStreamCommandArgs);
    }

    public final void Yk1(ECSearchParam searchParam, ECAiSearchResultFragment fragment, boolean z) {
        ECAiSearchRequestViewModel eCAiSearchRequestViewModel;
        ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel;
        ECAiSearchResultFragment eCAiSearchResultFragment;
        String jSONString;
        final int pageHashCode;
        ECAiSearchResultFragment eCAiSearchResultFragment2;
        ECAiSearchResultFragment eCAiSearchResultFragment3;
        AiSearchRecreateParam aiSearchRecreateParam;
        ECAiSearchResultFragment eCAiSearchResultFragment4;
        ECAiSearchResultFragment eCAiSearchResultFragment5;
        String keyword;
        String searchFrom;
        String str;
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = new WeakReference<>(fragment);
        this.c = searchParam;
        this.g = new C0YWL(this);
        float f = C1181700gkP.LIZ;
        ECAiSearchRequestParam requestParam = this.i;
        ECSearchParam eCSearchParam = this.c;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        AiSearchRecreateParam aiSearchRecreateParam2 = null;
        if (eCSearchParam != null) {
            requestParam.enterFrom = eCSearchParam.getEnterFrom();
            requestParam.extra = eCSearchParam.getExtra();
            SearchResultParam searchResultParam = eCSearchParam.getSearchResultParam();
            if (searchResultParam != null) {
                keyword = searchResultParam.getKeyword();
            } else {
                keyword = null;
            }
            requestParam.keyword = String.valueOf(keyword);
            requestParam.enterFromSecond = eCSearchParam.getEnterFromSecond();
            String searchChannel = eCSearchParam.getSearchChannel();
            if (searchChannel == null) {
                searchChannel = "ecom_ai";
            }
            requestParam.searchChannel = searchChannel;
            SearchResultParam searchResultParam2 = eCSearchParam.getSearchResultParam();
            if (searchResultParam2 == null || (searchFrom = searchResultParam2.getEnterMethod()) == null) {
                SearchResultParam searchResultParam3 = eCSearchParam.getSearchResultParam();
                if (searchResultParam3 != null) {
                    searchFrom = searchResultParam3.getSearchFrom();
                } else {
                    searchFrom = null;
                }
            }
            requestParam.searchSource = searchFrom;
            if (C0Z8X.LIZ(fragment.getContext())) {
                str = "dark";
            } else {
                str = "light";
            }
            requestParam.ecomTheme = str;
            requestParam.ecomSceneId = eCSearchParam.getEcomSceneId();
            requestParam.originAiProductInfo = eCSearchParam.getOriginAiProductInfo();
            requestParam.extraRequestParams = eCSearchParam.getExtraRequestParams();
        }
        Gson gson = ECAiSearchRequestViewModel.p;
        WeakReference<ECAiSearchResultFragment> weakReference = this.e;
        if (weakReference != null && (eCAiSearchResultFragment5 = weakReference.get()) != null && !eCAiSearchResultFragment5.isDetached() && eCAiSearchResultFragment5.getActivity() != null && (eCAiSearchRequestViewModel = (ECAiSearchRequestViewModel) ViewModelProviders.of(eCAiSearchResultFragment5).get(ECAiSearchRequestViewModel.class)) != null) {
            ECSearchParam eCSearchParam2 = this.c;
            ECAiSearchRequestParam reqParam = this.i;
            C1183280gmx c1183280gmx = this.f3012t;
            C1183270gmw listener = this.u;
            Intrinsics.checkNotNullParameter(reqParam, "reqParam");
            Intrinsics.checkNotNullParameter(listener, "listener");
            eCAiSearchRequestViewModel.f = eCSearchParam2;
            eCAiSearchRequestViewModel.e = reqParam;
            eCAiSearchRequestViewModel.g = new WeakReference<>(fragment);
            eCAiSearchRequestViewModel.f8547m = c1183280gmx;
            eCAiSearchRequestViewModel.l = listener;
            fragment.getLifecycle().addObserver(eCAiSearchRequestViewModel);
        } else {
            eCAiSearchRequestViewModel = null;
        }
        this.k = eCAiSearchRequestViewModel;
        WeakReference<ECAiSearchResultFragment> weakReference2 = this.e;
        if (weakReference2 != null && (eCAiSearchResultFragment4 = weakReference2.get()) != null) {
            eCAiLynxCardDataViewModel = (ECAiLynxCardDataViewModel) ViewModelProviders.of(eCAiSearchResultFragment4).get(ECAiLynxCardDataViewModel.class);
        } else {
            eCAiLynxCardDataViewModel = null;
        }
        this.l = eCAiLynxCardDataViewModel;
        if (eCAiLynxCardDataViewModel != null) {
            eCAiLynxCardDataViewModel.b = this.q;
        }
        if (!z) {
            WeakReference<ECAiSearchResultFragment> weakReference3 = this.e;
            if (weakReference3 != null && (eCAiSearchResultFragment = weakReference3.get()) != null && eCAiSearchResultFragment.r != null && ECAiSearchEnableRecreatePage.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recreateParam: ");
                WeakReference<ECAiSearchResultFragment> weakReference4 = this.e;
                if (weakReference4 != null && (eCAiSearchResultFragment3 = weakReference4.get()) != null && (aiSearchRecreateParam = eCAiSearchResultFragment3.r) != null) {
                    jSONString = FormatExtensionKtKt.toJSONString(aiSearchRecreateParam);
                } else {
                    jSONString = null;
                }
                sb.append(jSONString);
                Logger.d("wfd_recreate_ECSearchRequest", StringBuilderCache.release(sb));
                ECAiSearchRequestViewModel eCAiSearchRequestViewModel2 = this.k;
                if (eCAiSearchRequestViewModel2 != null) {
                    WeakReference<ECAiSearchResultFragment> weakReference5 = this.e;
                    if (weakReference5 != null && (eCAiSearchResultFragment2 = weakReference5.get()) != null) {
                        aiSearchRecreateParam2 = eCAiSearchResultFragment2.r;
                    }
                    Lazy lazy = AiRecreateDataCache.LIZ;
                    if (aiSearchRecreateParam2 != null) {
                        pageHashCode = aiSearchRecreateParam2.getPageHashCode();
                    } else {
                        pageHashCode = 0;
                    }
                    Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.02JQ
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<AiSearchRecreateResult> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            String string = AiRecreateDataCache.LIZ().getString(AiRecreateDataCache.LIZIZ(pageHashCode), "");
                            if (pageHashCode != 0 && string != null && string.length() != 0) {
                                try {
                                    AiSearchRecreateResult aiSearchRecreateResult = (AiSearchRecreateResult) GsonUtil.getGson().fromJson(string, AiSearchRecreateResult.class);
                                    if (aiSearchRecreateResult != null) {
                                        it.onNext(aiSearchRecreateResult);
                                    } else {
                                        it.onError(new RuntimeException("json parse error"));
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.recreate.AiRecreateDataCache$getRecreateData$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                    it.onError(e);
                                }
                            } else {
                                it.onError(new RuntimeException("hashcode 0 or cache response json null"));
                            }
                            it.onComplete();
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    RxExtKt.LIZ(observableCreate).subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(eCAiSearchRequestViewModel2, 10), 0), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(eCAiSearchRequestViewModel2, 11), 0));
                    return;
                }
                return;
            }
            ECAiSearchRequestViewModel eCAiSearchRequestViewModel3 = this.k;
            if (eCAiSearchRequestViewModel3 == null) {
                return;
            }
            eCAiSearchRequestViewModel3.bl1(1, null);
        }
    }

    public final void bl1(int i, ECSearchCommodityResponse response, AiStreamCommandArgs aiStreamCommandArgs) {
        FeedSection feedSection;
        SuspensionLayer suspensionLayer;
        PageData pageDataLJJLIIIJLLLLLLLZ;
        Style style;
        PageData pageDataLJJLIIIJLLLLLLLZ2;
        FeedLayer feedLayer;
        FeedLayer feedLayer2;
        List<FeedSection> feedSections;
        List<SearchAggregateCommodity> items;
        List<SearchAggregateCommodity> items2;
        FeedLayer feedLayer3;
        List<FeedSection> feedSections2;
        Intrinsics.checkNotNullParameter(response, "response");
        this.h = response;
        if (i == 1) {
            this.p = response;
        }
        if (response.getLogPb() != null) {
            this.j = response.getLogPb();
        }
        ECSearchCommodityResponse eCSearchCommodityResponse = this.s;
        if (eCSearchCommodityResponse == null) {
            ECSearchCommodityResponse eCSearchCommodityResponse2 = new ECSearchCommodityResponse();
            eCSearchCommodityResponse2.LJJLJ(response.LJJLIIIJLLLLLLLZ());
            eCSearchCommodityResponse2.LJJLIIJ(response.LJJLIIIJLJLI());
            eCSearchCommodityResponse2.setLogPb(this.j);
            this.s = eCSearchCommodityResponse2;
        } else {
            PageData pageDataLJJLIIIJLLLLLLLZ3 = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
            FeedSection feedSection2 = null;
            if (pageDataLJJLIIIJLLLLLLLZ3 != null && (feedLayer3 = pageDataLJJLIIIJLLLLLLLZ3.getFeedLayer()) != null && (feedSections2 = feedLayer3.getFeedSections()) != null) {
                feedSection = null;
                for (FeedSection feedSection3 : feedSections2) {
                    String sectionId = feedSection3.getSectionId();
                    if (Intrinsics.areEqual(sectionId, "top_section")) {
                        feedSection2 = feedSection3;
                    } else if (Intrinsics.areEqual(sectionId, "feed_section")) {
                        feedSection = feedSection3;
                    }
                }
            } else {
                feedSection = null;
            }
            PageData pageDataLJJLIIIJLLLLLLLZ4 = response.LJJLIIIJLLLLLLLZ();
            if (pageDataLJJLIIIJLLLLLLLZ4 != null && (feedLayer2 = pageDataLJJLIIIJLLLLLLLZ4.getFeedLayer()) != null && (feedSections = feedLayer2.getFeedSections()) != null) {
                for (FeedSection feedSection4 : feedSections) {
                    String sectionId2 = feedSection4.getSectionId();
                    if (Intrinsics.areEqual(sectionId2, "top_section")) {
                        if (feedSection2 != null) {
                            feedSection2.setItems(feedSection4.getItems());
                        }
                    } else if (Intrinsics.areEqual(sectionId2, "feed_section") && (items = feedSection4.getItems()) != null && feedSection != null && (items2 = feedSection.getItems()) != null) {
                        items2.addAll(items);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            if (feedSection2 != null) {
                arrayList.add(feedSection2);
            }
            if (feedSection != null) {
                arrayList.add(feedSection);
            }
            PageData pageDataLJJLIIIJLLLLLLLZ5 = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ();
            if (pageDataLJJLIIIJLLLLLLLZ5 != null && (feedLayer = pageDataLJJLIIIJLLLLLLLZ5.getFeedLayer()) != null) {
                feedLayer.setFeedSections(arrayList);
            }
            PageData pageDataLJJLIIIJLLLLLLLZ6 = response.LJJLIIIJLLLLLLLZ();
            if (pageDataLJJLIIIJLLLLLLLZ6 != null && (style = pageDataLJJLIIIJLLLLLLLZ6.getStyle()) != null && (pageDataLJJLIIIJLLLLLLLZ2 = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ()) != null) {
                pageDataLJJLIIIJLLLLLLLZ2.setStyle(style);
            }
            PageData pageDataLJJLIIIJLLLLLLLZ7 = response.LJJLIIIJLLLLLLLZ();
            if (pageDataLJJLIIIJLLLLLLLZ7 != null && (suspensionLayer = pageDataLJJLIIIJLLLLLLLZ7.getSuspensionLayer()) != null && (pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse.LJJLIIIJLLLLLLLZ()) != null) {
                pageDataLJJLIIIJLLLLLLLZ.setSuspensionLayer(suspensionLayer);
            }
            BizData bizDataLJJLIIIJLJLI = response.LJJLIIIJLJLI();
            if (bizDataLJJLIIIJLJLI != null) {
                eCSearchCommodityResponse.LJJLIIJ(bizDataLJJLIIIJLJLI);
            }
        }
        this.f3011m.postValue(new Triple<>(Integer.valueOf(i), response, aiStreamCommandArgs));
    }

    public static void cl1(int i, ECSearchParam eCSearchParam, SearchResultParam searchResultParam, ECAiSearchResultFragment eCAiSearchResultFragment, long j) {
        if (eCSearchParam != null && searchResultParam != null && eCAiSearchResultFragment != null) {
            C1171200gTT c1171200gTT = new C1171200gTT();
            String isSuccess = String.valueOf(i);
            Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
            c1171200gTT.LIZJ("is_success", isSuccess);
            String duration = String.valueOf(System.currentTimeMillis() - j);
            Intrinsics.checkNotNullParameter(duration, "duration");
            c1171200gTT.LIZJ("duration", duration);
            c1171200gTT.LIZJ("enter_from", eCSearchParam.getEnterFrom());
            c1171200gTT.LIZJ("impr_id", C1171180gTR.LIZIZ(eCAiSearchResultFragment.hashCode()));
            c1171200gTT.LIZJ("search_id", C1171180gTR.LIZIZ(eCAiSearchResultFragment.hashCode()));
            c1171200gTT.LIZJ("search_keyword", searchResultParam.getKeyword());
            c1171200gTT.LIZJ("previous_page", eCSearchParam.getPreviousPage());
            c1171200gTT.LIZJ("enter_from_second", eCSearchParam.getEnterFromSecond());
            c1171200gTT.LIZJ("enter_method", searchResultParam.getEnterMethod());
            c1171200gTT.LIZLLL();
        }
    }
}
