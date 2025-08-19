package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionBigSaleStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLogisticsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SellingPointInfoStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.detail.widget.InflowFeedServiceView;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.inflowsellingpoint.InFlowSellingPointAreaView;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338660D9h {
    public static final HashMap<String, Queue<View>> LIZ = new HashMap<>();
    public static final boolean LIZIZ = C337520D4x.LJ(C337520D4x.LIZIZ());

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24, types: [X.0D4v] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v14, types: [X.0D3G, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v17, types: [X.0D4a, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0D9n, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v20, types: [X.0Ckb, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v23, types: [X.0D9g, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v26, types: [X.0D9j, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v29, types: [X.0D9n, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v31, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v33, types: [com.bytedance.android.shopping.feed.widget.inflowsellingpoint.InFlowSellingPointAreaView] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v9, types: [X.0Cka, android.view.View] */
    public static View LIZ(PromotionProductStruct promotion, AnchorV3Param anchorV3Param, ProductFeedViewModel viewModel, C0DE8 anchorInflowFeedItem) {
        PageStyle pageStyle;
        PromotionProductAuthorEntriesStruct entryInfo;
        View viewPoll;
        View viewPoll2;
        List<PromotionProductServiceStruct> services;
        View viewPoll3;
        View viewPoll4;
        PromotionBigSaleStruct bigSaleInfo;
        C291100BMj c291100BMj;
        PromotionProductLogisticsStruct logistics;
        List<String> logisticText;
        String str;
        View viewPoll5;
        View viewPoll6;
        String str2;
        PromotionProductPrivilegesStruct privilegeInfo;
        View viewPoll7;
        List<PromotionProductBannerStruct> banners;
        PromotionProductBannerStruct promotionProductBannerStruct;
        Integer bannerType;
        View viewPoll8;
        PromotionProductActivitiesStruct activities;
        View viewPoll9;
        PromotionProductActivitiesStruct activities2;
        View viewPoll10;
        PageStyle pageStyle2;
        PromotionProductAuthorEntriesStruct entryInfo2;
        View viewPoll11;
        PromotionProductPrivilegesStruct privilegeInfo2;
        PromotionProductBaseStruct baseInfo;
        PromotionProductPrivilegesStruct privilegeInfo3;
        PromotionProductLogisticsStruct logistics2;
        List<String> logisticText2;
        String str3;
        View viewPoll12;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        ?? r3 = 0;
        View view = null;
        r3 = 0;
        r3 = 0;
        View view2 = null;
        View view3 = null;
        View view4 = null;
        View view5 = null;
        View view6 = null;
        View view7 = null;
        PromotionProductLogisticsStruct logistics3 = null;
        View view8 = null;
        List<SellingPointInfoStruct> sellingPointInfo = null;
        arrayList = null;
        ArrayList arrayList = null;
        View view9 = null;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        if (LIZIZ) {
            PromotionProductAuthorEntriesStruct entryInfo3 = promotion.getEntryInfo();
            if ((entryInfo3 != null && entryInfo3.getLeaderBoardEntry() != null) || (((privilegeInfo2 = promotion.getPrivilegeInfo()) != null && (logistics2 = privilegeInfo2.getLogistics()) != null && (logisticText2 = logistics2.getLogisticText()) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) logisticText2)) != null && str3.length() > 0) || (((baseInfo = promotion.getBaseInfo()) != null && baseInfo.getSellingPointInfo() != null) || ((privilegeInfo3 = promotion.getPrivilegeInfo()) != null && privilegeInfo3.getServices() != null)))) {
                if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                    Queue<View> queue = LIZ.get(InFlowSellingPointAreaView.class.getName());
                    if (queue != null) {
                        viewPoll12 = queue.poll();
                    } else {
                        viewPoll12 = null;
                    }
                    if (viewPoll12 instanceof InFlowSellingPointAreaView) {
                        view = viewPoll12;
                    }
                    r3 = (InFlowSellingPointAreaView) view;
                    if (r3 != 0) {
                        r3.LIZ(anchorInflowFeedItem, promotion, anchorV3Param);
                    }
                } else {
                    throw new IllegalStateException("only main thread can touch");
                }
            }
        } else {
            InnerFlowPageStyleDTO innerFlowPageStyleDTO = viewModel.z;
            if (innerFlowPageStyleDTO != null && (pageStyle2 = innerFlowPageStyleDTO.getPageStyle()) != null && pageStyle2.getWindowEntryPriority() == 2 && (entryInfo2 = promotion.getEntryInfo()) != null && entryInfo2.getShopEntry() != null) {
                if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                    Queue<View> queue2 = LIZ.get(C338720D9n.class.getName());
                    if (queue2 != null) {
                        viewPoll11 = queue2.poll();
                    } else {
                        viewPoll11 = null;
                    }
                    if (viewPoll11 instanceof C338720D9n) {
                        view2 = viewPoll11;
                    }
                    r3 = (C338720D9n) view2;
                    if (r3 != 0) {
                        r3.LIZ(promotion, anchorInflowFeedItem);
                        return r3;
                    }
                } else {
                    throw new IllegalStateException("only main thread can touch");
                }
            } else {
                PromotionProductPrivilegesStruct privilegeInfo4 = promotion.getPrivilegeInfo();
                if (privilegeInfo4 != null && (activities2 = privilegeInfo4.getActivities()) != null && activities2.getMfPromotionEvent() != null) {
                    if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                        Queue<View> queue3 = LIZ.get(C338680D9j.class.getName());
                        if (queue3 != null) {
                            viewPoll10 = queue3.poll();
                        } else {
                            viewPoll10 = null;
                        }
                        if (viewPoll10 instanceof C338680D9j) {
                            view3 = viewPoll10;
                        }
                        r3 = (C338680D9j) view3;
                        if (r3 != 0) {
                            r3.LIZ(promotion);
                            return r3;
                        }
                    } else {
                        throw new IllegalStateException("only main thread can touch");
                    }
                } else {
                    PromotionProductPrivilegesStruct privilegeInfo5 = promotion.getPrivilegeInfo();
                    if (privilegeInfo5 != null && (activities = privilegeInfo5.getActivities()) != null && activities.getPlatformTextActivity() != null && promotion.hasPlatformDiscountCoupon()) {
                        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                            Queue<View> queue4 = LIZ.get(C338650D9g.class.getName());
                            if (queue4 != null) {
                                viewPoll9 = queue4.poll();
                            } else {
                                viewPoll9 = null;
                            }
                            if (viewPoll9 instanceof C338650D9g) {
                                view4 = viewPoll9;
                            }
                            r3 = (C338650D9g) view4;
                            if (r3 != 0) {
                                r3.LIZ(promotion);
                                return r3;
                            }
                        } else {
                            throw new IllegalStateException("only main thread can touch");
                        }
                    } else {
                        PromotionProductExtraStruct extraInfo = promotion.getExtraInfo();
                        if (extraInfo != null && extraInfo.getCrossborderInfo() != null) {
                            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                                Queue<View> queue5 = LIZ.get(C326700Ckb.class.getName());
                                if (queue5 != null) {
                                    viewPoll8 = queue5.poll();
                                } else {
                                    viewPoll8 = null;
                                }
                                if (viewPoll8 instanceof C326700Ckb) {
                                    view5 = viewPoll8;
                                }
                                r3 = (C326700Ckb) view5;
                                if (r3 != 0) {
                                    r3.LIZ(promotion);
                                    return r3;
                                }
                            } else {
                                throw new IllegalStateException("only main thread can touch");
                            }
                        } else {
                            PromotionProductPrivilegesStruct privilegeInfo6 = promotion.getPrivilegeInfo();
                            if (privilegeInfo6 == null || privilegeInfo6.getBanners() == null || ((privilegeInfo = promotion.getPrivilegeInfo()) != null && (banners = privilegeInfo.getBanners()) != null && (promotionProductBannerStruct = (PromotionProductBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) banners)) != null && (bannerType = promotionProductBannerStruct.getBannerType()) != null && bannerType.intValue() == 4)) {
                                PromotionProductAuthorEntriesStruct entryInfo4 = promotion.getEntryInfo();
                                if (entryInfo4 != null && entryInfo4.getLeaderBoardEntry() != null) {
                                    if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                                        Queue<View> queue6 = LIZ.get(C0D3G.class.getName());
                                        if (queue6 != null) {
                                            viewPoll6 = queue6.poll();
                                        } else {
                                            viewPoll6 = null;
                                        }
                                        if (viewPoll6 instanceof C0D3G) {
                                            view7 = viewPoll6;
                                        }
                                        r3 = (C0D3G) view7;
                                        if (anchorInflowFeedItem.LJIJJLI) {
                                            str2 = "c3865.d58821";
                                        } else {
                                            str2 = "c4701.d20783";
                                        }
                                        if (r3 != 0) {
                                            PromotionProductAuthorEntriesStruct entryInfo5 = promotion.getEntryInfo();
                                            Intrinsics.checkNotNull(entryInfo5);
                                            ProductLeaderBoardEntryStruct leaderBoardEntry = entryInfo5.getLeaderBoardEntry();
                                            Intrinsics.checkNotNull(leaderBoardEntry);
                                            r3.D1(leaderBoardEntry, anchorV3Param, true, str2);
                                            return r3;
                                        }
                                    } else {
                                        throw new IllegalStateException("only main thread can touch");
                                    }
                                } else {
                                    PromotionProductPrivilegesStruct privilegeInfo7 = promotion.getPrivilegeInfo();
                                    if (privilegeInfo7 != null && (logistics = privilegeInfo7.getLogistics()) != null && (logisticText = logistics.getLogisticText()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) logisticText)) != null && str.length() > 0) {
                                        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                                            Queue<View> queue7 = LIZ.get(C337500D4v.class.getName());
                                            if (queue7 != null) {
                                                viewPoll5 = queue7.poll();
                                            } else {
                                                viewPoll5 = null;
                                            }
                                            if (!(viewPoll5 instanceof C337500D4v)) {
                                                viewPoll5 = null;
                                            }
                                            ?? r2 = (C337500D4v) viewPoll5;
                                            c291100BMj = r2;
                                            if (r2 != 0) {
                                                PromotionProductPrivilegesStruct privilegeInfo8 = promotion.getPrivilegeInfo();
                                                if (privilegeInfo8 != null) {
                                                    logistics3 = privilegeInfo8.getLogistics();
                                                }
                                                r2.LIZ(logistics3);
                                                c291100BMj = r2;
                                            }
                                        } else {
                                            throw new IllegalStateException("only main thread can touch");
                                        }
                                    } else {
                                        PromotionProductPrivilegesStruct privilegeInfo9 = promotion.getPrivilegeInfo();
                                        if (privilegeInfo9 != null && privilegeInfo9.getTags() != null) {
                                            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                                                Queue<View> queue8 = LIZ.get(C326690Cka.class.getName());
                                                if (queue8 != null) {
                                                    viewPoll4 = queue8.poll();
                                                } else {
                                                    viewPoll4 = null;
                                                }
                                                if (viewPoll4 instanceof C326690Cka) {
                                                    view8 = viewPoll4;
                                                }
                                                r3 = (C326690Cka) view8;
                                                if (r3 != 0) {
                                                    PromotionProductExtraStruct extraInfo2 = promotion.getExtraInfo();
                                                    if (extraInfo2 != null && (bigSaleInfo = extraInfo2.getBigSaleInfo()) != null) {
                                                        bigSaleInfo.getInBigSale();
                                                    }
                                                    r3.LIZ(promotion);
                                                    return r3;
                                                }
                                            } else {
                                                throw new IllegalStateException("only main thread can touch");
                                            }
                                        } else {
                                            PromotionProductBaseStruct baseInfo2 = promotion.getBaseInfo();
                                            if (baseInfo2 != null && baseInfo2.getSellingPointInfo() != null) {
                                                if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                                                    Queue<View> queue9 = LIZ.get(C291560BOd.class.getName());
                                                    if (queue9 != null) {
                                                        viewPoll3 = queue9.poll();
                                                    } else {
                                                        viewPoll3 = null;
                                                    }
                                                    if (!(viewPoll3 instanceof C291560BOd)) {
                                                        viewPoll3 = null;
                                                    }
                                                    C291100BMj c291100BMj2 = (C291100BMj) viewPoll3;
                                                    c291100BMj = c291100BMj2;
                                                    if (c291100BMj2 != null) {
                                                        PromotionProductBaseStruct baseInfo3 = promotion.getBaseInfo();
                                                        if (baseInfo3 != null) {
                                                            sellingPointInfo = baseInfo3.getSellingPointInfo();
                                                        }
                                                        c291100BMj2.LIZ(sellingPointInfo);
                                                        return c291100BMj2;
                                                    }
                                                } else {
                                                    throw new IllegalStateException("only main thread can touch");
                                                }
                                            } else {
                                                PromotionProductPrivilegesStruct privilegeInfo10 = promotion.getPrivilegeInfo();
                                                if (privilegeInfo10 != null && privilegeInfo10.getServices() != null) {
                                                    if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                                                        Queue<View> queue10 = LIZ.get(InflowFeedServiceView.class.getName());
                                                        if (queue10 != null) {
                                                            viewPoll2 = queue10.poll();
                                                        } else {
                                                            viewPoll2 = null;
                                                        }
                                                        if (!(viewPoll2 instanceof InflowFeedServiceView)) {
                                                            viewPoll2 = null;
                                                        }
                                                        C291100BMj c291100BMj3 = (C291100BMj) viewPoll2;
                                                        c291100BMj = c291100BMj3;
                                                        if (c291100BMj3 != null) {
                                                            PromotionProductPrivilegesStruct privilegeInfo11 = promotion.getPrivilegeInfo();
                                                            if (privilegeInfo11 != null && (services = privilegeInfo11.getServices()) != null) {
                                                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services, 10));
                                                                Iterator it = services.iterator();
                                                                while (it.hasNext()) {
                                                                    arrayList.add(((PromotionProductServiceStruct) it.next()).getTitle());
                                                                }
                                                            }
                                                            c291100BMj3.LIZ(arrayList);
                                                            return c291100BMj3;
                                                        }
                                                    } else {
                                                        throw new IllegalStateException("only main thread can touch");
                                                    }
                                                } else {
                                                    InnerFlowPageStyleDTO innerFlowPageStyleDTO2 = viewModel.z;
                                                    if (innerFlowPageStyleDTO2 != null && (pageStyle = innerFlowPageStyleDTO2.getPageStyle()) != null && pageStyle.getWindowEntryPriority() == 1 && (entryInfo = promotion.getEntryInfo()) != null && entryInfo.getShopEntry() != null) {
                                                        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                                                            Queue<View> queue11 = LIZ.get(C338720D9n.class.getName());
                                                            if (queue11 != null) {
                                                                viewPoll = queue11.poll();
                                                            } else {
                                                                viewPoll = null;
                                                            }
                                                            if (viewPoll instanceof C338720D9n) {
                                                                view9 = viewPoll;
                                                            }
                                                            r3 = (C338720D9n) view9;
                                                            if (r3 != 0) {
                                                                r3.LIZ(promotion, anchorInflowFeedItem);
                                                                return r3;
                                                            }
                                                        } else {
                                                            throw new IllegalStateException("only main thread can touch");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return c291100BMj;
                                }
                            } else if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                                Queue<View> queue12 = LIZ.get(C337290D4a.class.getName());
                                if (queue12 != null) {
                                    viewPoll7 = queue12.poll();
                                } else {
                                    viewPoll7 = null;
                                }
                                if (viewPoll7 instanceof C337290D4a) {
                                    view6 = viewPoll7;
                                }
                                r3 = (C337290D4a) view6;
                                if (r3 != 0) {
                                    r3.LIZ(promotion, anchorV3Param);
                                    return r3;
                                }
                            } else {
                                throw new IllegalStateException("only main thread can touch");
                            }
                        }
                    }
                }
            }
        }
        return r3;
    }
}
