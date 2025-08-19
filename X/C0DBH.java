package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParamKt;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.bytedance.android.shopping.feed.model.GuessULikeAdData;
import com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse;
import com.bytedance.android.shopping.feed.repository.api.InnerGuessULikeApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0DBH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DBH {
    public final AnchorV3Param LIZ;
    public final MutableLiveData<InflowGuessFeedResponse> LIZIZ;
    public final MutableLiveData<InflowGuessFeedResponse> LIZJ;
    public boolean LIZLLL;

    public final void LIZ() {
        String shopId;
        String enterFrom;
        String strEncode;
        Observable<InflowGuessFeedResponse> observableSubscribeOn;
        Observable<InflowGuessFeedResponse> observableObserveOn;
        String strJoinToString$default;
        if (!this.LIZLLL && !C0DAA.LIZ(this.LIZ) && !C0DAC.LIZ(this.LIZ)) {
            String strLIZ = C0DFD.LIZ(this.LIZ.getRequestParam().getAggParams(), true, true);
            InnerGuessULikeApi.LIZ.getClass();
            InnerGuessULikeApi innerGuessULikeApi = C340230DFi.LIZIZ;
            if (innerGuessULikeApi != null) {
                String productId = this.LIZ.getProductId();
                String str = "";
                if (productId == null) {
                    productId = "";
                }
                String strLIZ2 = C08EJ.LIZ();
                String strLJ = C0DAK.LJ(this.LIZ.getRequestParam().getMetaParam());
                if (strLJ == null) {
                    strLJ = "";
                }
                String authorId = this.LIZ.getAuthorId();
                String authorOpenId = this.LIZ.getAuthorOpenId();
                ECAnchorV3ExtraData anchorV3ExtraData = this.LIZ.getAnchorV3ExtraData();
                if (anchorV3ExtraData != null) {
                    shopId = anchorV3ExtraData.getShopId();
                } else {
                    shopId = null;
                }
                String videoId = this.LIZ.getVideoId();
                String strLIZ3 = C0DC7.LIZ();
                ECLogExtraData logExtraData = this.LIZ.getLogExtraData();
                if (logExtraData != null) {
                    enterFrom = logExtraData.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                Long firstCategoryId = this.LIZ.getFirstCategoryId();
                String firstCategoryName = this.LIZ.getFirstCategoryName();
                Long frontCategoryId = this.LIZ.getFrontCategoryId();
                String frontCategoryName = this.LIZ.getFrontCategoryName();
                if (strLIZ == null) {
                    strEncode = null;
                } else {
                    strEncode = URLEncoder.encode(strLIZ, Charsets.UTF_8.name());
                }
                boolean zIsAds = this.LIZ.getRequestParam().isAds();
                boolean zIsStar = this.LIZ.getRequestParam().isStar();
                List<String> goodPriceParam = this.LIZ.getRequestParam().getGoodPriceParam();
                if (goodPriceParam != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(goodPriceParam, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                    str = strJoinToString$default;
                }
                Observable<InflowGuessFeedResponse> observableFetchRecommendData = innerGuessULikeApi.fetchRecommendData(productId, 6, 1, "product_flow_page", 0, strLIZ2, "", "from_internal_feed", 7, strLJ, authorId, authorOpenId, shopId, videoId, strLIZ3, enterFrom, null, 0, frontCategoryId, frontCategoryName, firstCategoryId, firstCategoryName, strEncode, zIsStar, zIsAds, str);
                if (observableFetchRecommendData != null && (observableSubscribeOn = observableFetchRecommendData.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    observableObserveOn.subscribe(new Observer<InflowGuessFeedResponse>() { // from class: X.0DBJ
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            this.a.LIZLLL = true;
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            C0DBH c0dbh = this.a;
                            c0dbh.LIZLLL = false;
                            c0dbh.LIZIZ.setValue(null);
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(InflowGuessFeedResponse inflowGuessFeedResponse) {
                            String shopId2;
                            Observable<InflowGuessFeedResponse> observableSubscribeOn2;
                            Observable<InflowGuessFeedResponse> observableObserveOn2;
                            String id;
                            String rawData;
                            Promotion promotionLJFF;
                            PromotionProductStruct promotionInfo;
                            PromotionProductBaseStruct baseInfo;
                            List<ECUrlModel> images;
                            ECUrlModel eCUrlModel;
                            String firstUrl;
                            InflowGuessFeedResponse resp = inflowGuessFeedResponse;
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            this.a.getClass();
                            C0DE8 c0de8 = (C0DE8) CollectionsKt___CollectionsKt.firstOrNull((List) resp.getFeedItemAnchors());
                            String enterFrom2 = null;
                            if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (images = baseInfo.getImages()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images)) != null && (firstUrl = eCUrlModel.getFirstUrl()) != null) {
                                C1886380z4z c1886380z4z = new C1886380z4z("ec_goods_feed", "ec_goods_feed_banner");
                                List<String> listLJII = C0DCA.LJII();
                                Intrinsics.checkNotNullParameter(listLJII, "<this>");
                                c1886380z4z.recordBizCategory("ec_goods_feed_enable_preconnect", Integer.valueOf(!listLJII.isEmpty() ? 1 : 0));
                                ImageExtensionsKt.LJJIFFI(null, null, c1886380z4z, firstUrl, null, null, null, null, true);
                            }
                            this.a.LIZIZ.setValue(resp);
                            if (AnchorV3PromotionRequestParamKt.isAdRequest(this.a.LIZ.getRequestParam())) {
                                C0DFD.LIZIZ(resp.getFeedItemAnchors().size());
                                for (C0DE8 c0de82 : resp.getFeedItemAnchors()) {
                                    GuessULikeAdData guessULikeAdDataLIZ = c0de82.LIZ();
                                    if (guessULikeAdDataLIZ != null) {
                                        rawData = guessULikeAdDataLIZ.getRawData();
                                    } else {
                                        rawData = null;
                                    }
                                    c0de82.LJIILLIIL = C0DA2.LIZ(rawData);
                                }
                                return;
                            }
                            List<C0DE8> feedItemAnchors = resp.getFeedItemAnchors();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(feedItemAnchors, 10));
                            for (C0DE8 c0de83 : feedItemAnchors) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(c0de83.LJIIIZ());
                                sb.append('_');
                                Promotion promotionLJFF2 = c0de83.LJFF();
                                if (promotionLJFF2 != null) {
                                    id = promotionLJFF2.getId();
                                } else {
                                    id = null;
                                }
                                sb.append(id);
                                arrayList.add(StringBuilderCache.release(sb));
                            }
                            String strLIZIZ = C492101p6.LIZIZ(arrayList);
                            final C0DBH c0dbh = this.a;
                            c0dbh.getClass();
                            InnerGuessULikeApi.LIZ.getClass();
                            InnerGuessULikeApi innerGuessULikeApi2 = C340230DFi.LIZIZ;
                            if (innerGuessULikeApi2 != null) {
                                String productId2 = c0dbh.LIZ.getProductId();
                                String str2 = "";
                                if (productId2 == null) {
                                    productId2 = "";
                                }
                                String strLIZ4 = C08EJ.LIZ();
                                String strLJ2 = C0DAK.LJ(c0dbh.LIZ.getRequestParam().getMetaParam());
                                if (strLJ2 != null) {
                                    str2 = strLJ2;
                                }
                                String authorId2 = c0dbh.LIZ.getAuthorId();
                                String authorOpenId2 = c0dbh.LIZ.getAuthorOpenId();
                                ECAnchorV3ExtraData anchorV3ExtraData2 = c0dbh.LIZ.getAnchorV3ExtraData();
                                if (anchorV3ExtraData2 != null) {
                                    shopId2 = anchorV3ExtraData2.getShopId();
                                } else {
                                    shopId2 = null;
                                }
                                String videoId2 = c0dbh.LIZ.getVideoId();
                                ECLogExtraData logExtraData2 = c0dbh.LIZ.getLogExtraData();
                                if (logExtraData2 != null) {
                                    enterFrom2 = logExtraData2.getEnterFrom();
                                }
                                Observable<InflowGuessFeedResponse> observableFetchResourceCard = innerGuessULikeApi2.fetchResourceCard(productId2, 6, 1, "product_flow_page", 0, strLIZ4, "", "from_internal_feed", 7, str2, authorId2, authorOpenId2, shopId2, videoId2, 1, strLIZIZ, enterFrom2, 0, null, null);
                                if (observableFetchResourceCard != null && (observableSubscribeOn2 = observableFetchResourceCard.subscribeOn(Schedulers.io())) != null && (observableObserveOn2 = observableSubscribeOn2.observeOn(AndroidSchedulers.mainThread())) != null) {
                                    observableObserveOn2.subscribe(new Observer<InflowGuessFeedResponse>() { // from class: X.0DBI
                                        @Override // io.reactivex.Observer
                                        public final void onSubscribe(Disposable disposable) {
                                            Intrinsics.checkNotNullParameter(disposable, "disposable");
                                        }

                                        @Override // io.reactivex.Observer
                                        public final void onComplete() {
                                            c0dbh.LIZLLL = false;
                                        }

                                        @Override // io.reactivex.Observer
                                        public final void onError(Throwable error) {
                                            Intrinsics.checkNotNullParameter(error, "error");
                                            c0dbh.LIZJ.setValue(null);
                                        }

                                        @Override // io.reactivex.Observer
                                        public final void onNext(InflowGuessFeedResponse resp2) {
                                            Intrinsics.checkNotNullParameter(resp2, "resp");
                                            c0dbh.LIZJ.setValue(resp2);
                                        }
                                    });
                                }
                            }
                            String fullPageMonitorName = this.a.LIZ.getFullPageMonitorName();
                            C0E5M c0e5m = C0E5M.LIZ;
                            InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(fullPageMonitorName);
                            if (interfaceC338530D8u != null) {
                                interfaceC338530D8u.LIZ("guess_u_like_api_end");
                            }
                            InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(fullPageMonitorName);
                            if (interfaceC338530D8u2 != null) {
                                interfaceC338530D8u2.LIZ("guess_u_like_render_start");
                            }
                        }
                    });
                }
            }
        }
    }

    public C0DBH(AnchorV3Param anchorV3Param) {
        Intrinsics.checkNotNullParameter(anchorV3Param, "anchorV3Param");
        this.LIZ = anchorV3Param;
        this.LIZIZ = new MutableLiveData<>();
        this.LIZJ = new MutableLiveData<>();
    }
}
