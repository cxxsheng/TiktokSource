package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.api.CommerceHybridApi;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.api.CommonPackApi;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto.CommerceHybridRequestParams;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto.CommerceHybridResponse;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto.FeedHybridListData;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto.HybridItemExtraInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto.HybridRespExtra;
import com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto.HybridRespPageData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030800cp1 extends AbstractC1023460cdB<Aweme, C1030780coz> {
    public static final /* synthetic */ int f = 0;
    public int a = 1;
    public final C1030820cp3 b = new AbstractFetcher<CommerceHybridRequestParams, C1030830cp4, CommerceHybridRequestParams, C1030830cp4>() { // from class: X.0cp3
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<C1030830cp4> requestActual(CommerceHybridRequestParams commerceHybridRequestParams) {
            CommerceHybridRequestParams req = commerceHybridRequestParams;
            Intrinsics.checkNotNullParameter(req, "req");
            CommonPackApi.LIZ.getClass();
            Observable<C1030830cp4> observableSubscribeOn = C1047030dFC.LIZIZ.requestData(req.getSceneId(), req.getBlockName(), req.getRecPageName(), req.getIds()).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object resp) {
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            return resp;
        }
    };
    public final C1030810cp2 c = new AbstractFetcher<CommerceHybridRequestParams, CommerceHybridResponse, CommerceHybridRequestParams, CommerceHybridResponse>() { // from class: X.0cp2
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<CommerceHybridResponse> requestActual(CommerceHybridRequestParams commerceHybridRequestParams) {
            CommerceHybridRequestParams req = commerceHybridRequestParams;
            Intrinsics.checkNotNullParameter(req, "req");
            CommerceHybridApi.LIZ.getClass();
            Observable<CommerceHybridResponse> observableSubscribeOn = C1047020dFB.LIZIZ.requestData(req.getSceneId(), req.getBlockName(), req.getRecRelated(), req.getRecPageName(), req.getRecPageNum(), req.getPageCursor(), req.getPageCount(), req.getRecFilters(), req.getMetaParam()).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object resp) {
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            return resp;
        }
    };
    public final CommerceHybridRequestParams d;
    public boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        CommerceHybridResponse commerceHybridResponse;
        HybridRespPageData pageData;
        T t2 = this.mData;
        if (t2 == 0 || (commerceHybridResponse = ((C1030780coz) t2).LIZIZ) == null || (pageData = commerceHybridResponse.getPageData()) == null || !pageData.getHasMore()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI() {
        Integer numValueOf;
        HybridRespPageData pageData;
        CommerceHybridRequestParams commerceHybridRequestParams = this.d;
        CommerceHybridResponse commerceHybridResponse = ((C1030780coz) this.mData).LIZIZ;
        if (commerceHybridResponse != null && (pageData = commerceHybridResponse.getPageData()) != null) {
            numValueOf = Integer.valueOf(pageData.getCursor());
        } else {
            numValueOf = null;
        }
        commerceHybridRequestParams.setPageCursor(numValueOf);
        this.d.setRecPageNum(Integer.valueOf(this.a));
        if (this.a == 1) {
            this.d.setPageCount(5);
        } else {
            this.d.setPageCount(6);
        }
        if (this.a == 1) {
            request(this.d).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1030830cp4>() { // from class: X.0cp0
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Exception exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    C1030800cp1 c1030800cp1 = this.a;
                    c1030800cp1.mIsLoading = false;
                    List<InterfaceC410620Fwf> list = c1030800cp1.mNotifyListeners;
                    if (list != null) {
                        for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                            if (interfaceC410620Fwf != null) {
                                if (e instanceof Exception) {
                                    exc = (Exception) e;
                                } else {
                                    exc = null;
                                }
                                interfaceC410620Fwf.onFailed(exc);
                            }
                        }
                    }
                    C344170DUm.LIZ("/aweme/v2/commerce/common/pack", "response", "presence", "request error", null);
                }

                @Override // io.reactivex.Observer
                public final void onNext(C1030830cp4 c1030830cp4) {
                    boolean z;
                    boolean z2;
                    String aid;
                    Aweme aweme;
                    Long lValueOf;
                    Aweme aweme2;
                    Room roomLIZ;
                    Long type;
                    C1030830cp4 t2 = c1030830cp4;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C1030800cp1 c1030800cp1 = this.a;
                    c1030800cp1.mIsLoading = false;
                    C1030780coz c1030780coz = new C1030780coz();
                    c1030780coz.LIZ = t2;
                    c1030800cp1.handleData(c1030780coz);
                    List<InterfaceC410620Fwf> list = this.a.mNotifyListeners;
                    if (list != null) {
                        for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                            if (interfaceC410620Fwf != null) {
                                interfaceC410620Fwf.onSuccess();
                            }
                        }
                    }
                    Integer recPageNum = this.a.d.getRecPageNum();
                    if (recPageNum != null && recPageNum.intValue() == 1) {
                        List<FeedHybridListData> listLIZIZ = t2.LIZIZ();
                        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            C344170DUm.LIZ("/aweme/v2/commerce/common/pack", "feed", "presence", "字段为空", MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "mall_live_video_hybrid_fetch")));
                            return;
                        }
                        FeedHybridListData feedHybridListData = t2.LIZIZ().get(0);
                        if (feedHybridListData != null && (type = feedHybridListData.getType()) != null && type.longValue() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Boolean boolValueOf = null;
                        if (z2) {
                            String recEntranceId = this.a.d.getRecEntranceId();
                            if (recEntranceId != null) {
                                FeedHybridListData feedHybridListData2 = t2.LIZIZ().get(0);
                                if (feedHybridListData2 != null && (aweme2 = feedHybridListData2.getAweme()) != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme2)) != null) {
                                    lValueOf = Long.valueOf(roomLIZ.getId());
                                } else {
                                    lValueOf = null;
                                }
                                boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) recEntranceId, (CharSequence) String.valueOf(lValueOf), false, 2, (Object) null));
                            }
                            if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                                return;
                            }
                            C344170DUm.LIZ("/aweme/v2/commerce/common/pack", "feed_first_id", "equal", "字段不相等", MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "mall_live_video_hybrid_fetch")));
                            return;
                        }
                        String recEntranceId2 = this.a.d.getRecEntranceId();
                        if (recEntranceId2 != null) {
                            FeedHybridListData feedHybridListData3 = t2.LIZIZ().get(0);
                            if (feedHybridListData3 != null && (aweme = feedHybridListData3.getAweme()) != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) recEntranceId2, (CharSequence) String.valueOf(aid), false, 2, (Object) null));
                        }
                        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                            return;
                        }
                        C344170DUm.LIZ("/aweme/v2/commerce/common/pack", "feed_first_id", "equal", "字段不相等", MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "mall_live_video_hybrid_fetch")));
                    }
                }
            });
        }
        request(this.d).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<CommerceHybridResponse>() { // from class: X.0coy
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Exception exc;
                Intrinsics.checkNotNullParameter(e, "e");
                C1030800cp1 c1030800cp1 = this.a;
                c1030800cp1.mIsLoading = false;
                List<InterfaceC410620Fwf> list = c1030800cp1.mNotifyListeners;
                if (list != null) {
                    for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                        if (interfaceC410620Fwf != null) {
                            if (e instanceof Exception) {
                                exc = (Exception) e;
                            } else {
                                exc = null;
                            }
                            interfaceC410620Fwf.onFailed(exc);
                        }
                    }
                }
                C344170DUm.LIZ("/aweme/v2/commerce/inner/feed", "response", "presence", "request error", null);
            }

            @Override // io.reactivex.Observer
            public final void onNext(CommerceHybridResponse commerceHybridResponse2) {
                List<InterfaceC410620Fwf> list;
                CommerceHybridResponse t2 = commerceHybridResponse2;
                Intrinsics.checkNotNullParameter(t2, "t");
                C1030800cp1 c1030800cp1 = this.a;
                c1030800cp1.mIsLoading = false;
                C1030780coz c1030780coz = new C1030780coz();
                c1030780coz.LIZIZ = t2;
                c1030800cp1.handleData(c1030780coz);
                C1030800cp1 c1030800cp12 = this.a;
                if (c1030800cp12.e && (list = c1030800cp12.mNotifyListeners) != null) {
                    for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                        if (interfaceC410620Fwf != null) {
                            interfaceC410620Fwf.onSuccess();
                        }
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<FeedHybridListData> feedList;
        List<FeedHybridListData> listLIZIZ;
        ArrayList arrayList = new ArrayList();
        C1030830cp4 c1030830cp4 = ((C1030780coz) this.mData).LIZ;
        if (c1030830cp4 != null && (listLIZIZ = c1030830cp4.LIZIZ()) != null) {
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                Aweme aweme = ((FeedHybridListData) it.next()).getAweme();
                if (aweme != null) {
                    arrayList.add(aweme);
                }
            }
        }
        CommerceHybridResponse commerceHybridResponse = ((C1030780coz) this.mData).LIZIZ;
        if (commerceHybridResponse != null && (feedList = commerceHybridResponse.getFeedList()) != null) {
            Iterator<T> it2 = feedList.iterator();
            while (it2.hasNext()) {
                Aweme aweme2 = ((FeedHybridListData) it2.next()).getAweme();
                if (aweme2 != null) {
                    arrayList.add(aweme2);
                }
            }
        }
        return arrayList;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI();
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final void handleData(C1030780coz c1030780coz) {
        List<FeedHybridListData> feedList;
        List<FeedHybridListData> feedList2;
        List<FeedHybridListData> feedList3;
        CommerceHybridResponse commerceHybridResponse;
        List<FeedHybridListData> feedList4;
        HybridRespPageData pageData;
        HybridRespPageData pageData2;
        HybridRespPageData pageData3;
        boolean hasMore;
        HybridRespPageData pageData4;
        String requestId;
        String recommendInfo;
        int i;
        List<FeedHybridListData> listLIZIZ;
        C1030830cp4 c1030830cp4;
        List<FeedHybridListData> listLIZIZ2;
        List<FeedHybridListData> listLIZIZ3;
        C1030830cp4 c1030830cp42;
        List<FeedHybridListData> listLIZIZ4;
        List<FeedHybridListData> listLIZIZ5;
        C1030830cp4 c1030830cp43;
        List<FeedHybridListData> listLIZIZ6;
        FeedHybridListData feedHybridListData;
        Aweme aweme;
        String requestId2;
        String recommendInfo2;
        FeedHybridListData feedHybridListData2;
        FeedHybridListData feedHybridListData3;
        HybridItemExtraInfo extra;
        if (c1030780coz != null) {
            C1030830cp4 c1030830cp44 = c1030780coz.LIZ;
            if (c1030830cp44 == null && c1030780coz.LIZIZ == null) {
                this.mIsNewDataEmpty = true;
            }
            int cursor = 0;
            if (c1030830cp44 != null && ((listLIZIZ = c1030830cp44.LIZIZ()) == null || listLIZIZ.size() != 0)) {
                List<FeedHybridListData> listLIZIZ7 = c1030830cp44.LIZIZ();
                if (listLIZIZ7 != null && (feedHybridListData = listLIZIZ7.get(0)) != null && (aweme = feedHybridListData.getAweme()) != null) {
                    HybridRespExtra hybridRespExtraLIZ = c1030830cp44.LIZ();
                    if (hybridRespExtraLIZ == null || (requestId2 = hybridRespExtraLIZ.getRequestId()) == null) {
                        requestId2 = "";
                    }
                    if (StringUtilKt.isNotNullOrEmpty(this.d.getRequestId()) && (requestId2 = this.d.getRequestId()) == null) {
                        requestId2 = "";
                    }
                    List<FeedHybridListData> listLIZIZ8 = c1030830cp44.LIZIZ();
                    if (listLIZIZ8 == null || (feedHybridListData3 = listLIZIZ8.get(0)) == null || (extra = feedHybridListData3.getExtra()) == null || (recommendInfo2 = extra.getRecommendInfo()) == null) {
                        recommendInfo2 = "";
                    }
                    aweme.recommendInfo = recommendInfo2;
                    aweme.setRequestId(requestId2);
                    AwemeService.LJIJI().LLIIIZ(aweme);
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aweme.getAid());
                    sb.append("30304");
                    iRequestIdServiceLJ.LIZJ(0, StringBuilderCache.release(sb), requestId2);
                    List<FeedHybridListData> listLIZIZ9 = c1030830cp44.LIZIZ();
                    if (listLIZIZ9 != null && (feedHybridListData2 = listLIZIZ9.get(0)) != null) {
                        feedHybridListData2.setAweme(aweme);
                    }
                }
                int listQueryType = getListQueryType();
                if (listQueryType != 1) {
                    if (listQueryType != 2) {
                        if (listQueryType == 4 && (listLIZIZ5 = c1030830cp44.LIZIZ()) != null && (c1030830cp43 = ((C1030780coz) this.mData).LIZ) != null && (listLIZIZ6 = c1030830cp43.LIZIZ()) != null) {
                            listLIZIZ6.addAll(0, listLIZIZ5);
                        }
                    } else {
                        List<FeedHybridListData> listLIZIZ10 = c1030830cp44.LIZIZ();
                        if (listLIZIZ10 != null && (c1030830cp42 = ((C1030780coz) this.mData).LIZ) != null && (listLIZIZ4 = c1030830cp42.LIZIZ()) != null) {
                            listLIZIZ4.addAll(0, listLIZIZ10);
                        }
                    }
                } else {
                    C1030830cp4 c1030830cp45 = ((C1030780coz) this.mData).LIZ;
                    if (c1030830cp45 != null && (listLIZIZ3 = c1030830cp45.LIZIZ()) != null) {
                        listLIZIZ3.clear();
                    }
                    List<FeedHybridListData> listLIZIZ11 = c1030830cp44.LIZIZ();
                    if (listLIZIZ11 != null && (c1030830cp4 = ((C1030780coz) this.mData).LIZ) != null && (listLIZIZ2 = c1030830cp4.LIZIZ()) != null) {
                        listLIZIZ2.addAll(0, listLIZIZ11);
                    }
                }
                this.e = true;
            }
            CommerceHybridResponse commerceHybridResponse2 = c1030780coz.LIZIZ;
            if (commerceHybridResponse2 != null && commerceHybridResponse2.getFeedList() != null) {
                int size = commerceHybridResponse2.getFeedList().size();
                for (int i2 = 0; i2 < size; i2++) {
                    Aweme aweme2 = commerceHybridResponse2.getFeedList().get(i2).getAweme();
                    if (aweme2 != null) {
                        HybridRespExtra extra2 = commerceHybridResponse2.getExtra();
                        if (extra2 == null || (requestId = extra2.getRequestId()) == null) {
                            requestId = "";
                        }
                        HybridItemExtraInfo extra3 = commerceHybridResponse2.getFeedList().get(i2).getExtra();
                        if (extra3 == null || (recommendInfo = extra3.getRecommendInfo()) == null) {
                            recommendInfo = "";
                        }
                        aweme2.recommendInfo = recommendInfo;
                        aweme2.setRequestId(requestId);
                        AwemeService.LJIJI().LLIIIZ(aweme2);
                        IRequestIdService iRequestIdServiceLJ2 = RequestIdService.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(aweme2.getAid());
                        sb2.append("30304");
                        String strRelease = StringBuilderCache.release(sb2);
                        if (this.a == 1) {
                            i = i2 + 1;
                        } else {
                            i = i2;
                        }
                        iRequestIdServiceLJ2.LIZJ(i, strRelease, requestId);
                        commerceHybridResponse2.getFeedList().get(i2).setAweme(aweme2);
                    }
                }
                CommerceHybridResponse commerceHybridResponse3 = ((C1030780coz) this.mData).LIZIZ;
                if (commerceHybridResponse3 != null && (pageData3 = commerceHybridResponse3.getPageData()) != null) {
                    CommerceHybridResponse commerceHybridResponse4 = c1030780coz.LIZIZ;
                    if (commerceHybridResponse4 != null && (pageData4 = commerceHybridResponse4.getPageData()) != null) {
                        hasMore = pageData4.getHasMore();
                    } else {
                        hasMore = false;
                    }
                    pageData3.setHasMore(hasMore);
                }
                CommerceHybridResponse commerceHybridResponse5 = ((C1030780coz) this.mData).LIZIZ;
                if (commerceHybridResponse5 != null && (pageData = commerceHybridResponse5.getPageData()) != null) {
                    CommerceHybridResponse commerceHybridResponse6 = c1030780coz.LIZIZ;
                    if (commerceHybridResponse6 != null && (pageData2 = commerceHybridResponse6.getPageData()) != null) {
                        cursor = pageData2.getCursor();
                    }
                    pageData.setCursor(cursor);
                }
                this.a++;
                int listQueryType2 = getListQueryType();
                if (listQueryType2 != 1) {
                    if (listQueryType2 != 2) {
                        if (listQueryType2 == 4 && (commerceHybridResponse = ((C1030780coz) this.mData).LIZIZ) != null && (feedList4 = commerceHybridResponse.getFeedList()) != null) {
                            feedList4.addAll(commerceHybridResponse2.getFeedList());
                            return;
                        }
                        return;
                    }
                    CommerceHybridResponse commerceHybridResponse7 = ((C1030780coz) this.mData).LIZIZ;
                    if (commerceHybridResponse7 == null || (feedList3 = commerceHybridResponse7.getFeedList()) == null) {
                        return;
                    }
                    feedList3.addAll(commerceHybridResponse2.getFeedList());
                    return;
                }
                CommerceHybridResponse commerceHybridResponse8 = ((C1030780coz) this.mData).LIZIZ;
                if (commerceHybridResponse8 != null && (feedList2 = commerceHybridResponse8.getFeedList()) != null) {
                    feedList2.clear();
                }
                CommerceHybridResponse commerceHybridResponse9 = ((C1030780coz) this.mData).LIZIZ;
                if (commerceHybridResponse9 == null || (feedList = commerceHybridResponse9.getFeedList()) == null) {
                    return;
                }
                feedList.addAll(commerceHybridResponse2.getFeedList());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0cp3] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0cp2] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, X.0coz] */
    public C1030800cp1(CommerceHybridRequestParams commerceHybridRequestParams, JSONObject jSONObject) throws JSONException {
        String strOptString;
        CommerceHybridRequestParams commerceHybridRequestParams2 = new CommerceHybridRequestParams(commerceHybridRequestParams.getSceneId(), commerceHybridRequestParams.getBlockName(), commerceHybridRequestParams.getRecEntranceId(), commerceHybridRequestParams.getRecRelated(), commerceHybridRequestParams.getRecPageName(), Integer.valueOf(this.a), 0, 6, commerceHybridRequestParams.getRecFilters(), commerceHybridRequestParams.getRequestId(), commerceHybridRequestParams.getEntranceType(), commerceHybridRequestParams.getIds(), null);
        this.d = commerceHybridRequestParams2;
        ?? c1030780coz = new C1030780coz();
        c1030780coz.LIZ = new C1030830cp4();
        CommerceHybridResponse commerceHybridResponse = new CommerceHybridResponse();
        HybridRespPageData hybridRespPageData = new HybridRespPageData();
        hybridRespPageData.setHasMore(true);
        commerceHybridResponse.setPageData(hybridRespPageData);
        c1030780coz.LIZIZ = commerceHybridResponse;
        this.mData = c1030780coz;
        if (jSONObject != null && (strOptString = jSONObject.optString("ecom_scene_id")) != null && strOptString.length() > 0) {
            JSONObject jSONObjectLJ = C1027390cjW.LJ(jSONObject.optString("entrance_info"));
            jSONObjectLJ = jSONObjectLJ == null ? new JSONObject() : jSONObjectLJ;
            jSONObjectLJ.put("ecom_scene_id", strOptString);
            commerceHybridRequestParams2.setMetaParam(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ))));
        }
    }
}
