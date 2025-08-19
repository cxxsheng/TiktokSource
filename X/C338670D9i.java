package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338670D9i {
    public static View LIZ(Context context, PromotionProductStruct promotion, AnchorV3Param anchorV3Param, C0DE8 anchorInflowFeedItem, ProductFeedViewModel viewModel) {
        PageStyle pageStyle;
        PromotionProductAuthorEntriesStruct entryInfo;
        List<PromotionProductServiceStruct> services;
        List<PromotionProductServiceStruct> services2;
        PromotionProductServiceStruct promotionProductServiceStruct;
        Integer serviceType;
        List<PromotionProductServiceStruct> services3;
        PromotionProductServiceStruct promotionProductServiceStruct2;
        PromotionBigSaleStruct bigSaleInfo;
        PromotionProductLogisticsStruct logistics;
        List<String> logisticText;
        String str;
        String str2;
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductBannerStruct> banners;
        PromotionProductBannerStruct promotionProductBannerStruct;
        Integer bannerType;
        PromotionProductActivitiesStruct activities;
        PromotionProductActivitiesStruct activities2;
        PageStyle pageStyle2;
        PromotionProductAuthorEntriesStruct entryInfo2;
        PromotionProductPrivilegesStruct privilegeInfo2;
        PromotionProductBaseStruct baseInfo;
        PromotionProductPrivilegesStruct privilegeInfo3;
        PromotionProductLogisticsStruct logistics2;
        List<String> logisticText2;
        String str3;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        C10718040z c10718040z = null;
        c10718040z = null;
        c10718040z = null;
        PromotionProductLogisticsStruct logistics3 = null;
        List<SellingPointInfoStruct> sellingPointInfo = null;
        arrayList = null;
        ArrayList arrayList = null;
        c10718040z = null;
        c10718040z = null;
        c10718040z = null;
        c10718040z = null;
        if (C338700D9l.LIZ) {
            PromotionProductAuthorEntriesStruct entryInfo3 = promotion.getEntryInfo();
            if ((entryInfo3 != null && entryInfo3.getLeaderBoardEntry() != null) || (((privilegeInfo2 = promotion.getPrivilegeInfo()) != null && (logistics2 = privilegeInfo2.getLogistics()) != null && (logisticText2 = logistics2.getLogisticText()) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) logisticText2)) != null && str3.length() > 0) || (((baseInfo = promotion.getBaseInfo()) != null && baseInfo.getSellingPointInfo() != null) || ((privilegeInfo3 = promotion.getPrivilegeInfo()) != null && privilegeInfo3.getServices() != null)))) {
                InFlowSellingPointAreaView inFlowSellingPointAreaView = new InFlowSellingPointAreaView(context, null, 6);
                inFlowSellingPointAreaView.LIZ(anchorInflowFeedItem, promotion, anchorV3Param);
                return inFlowSellingPointAreaView;
            }
        } else {
            InnerFlowPageStyleDTO innerFlowPageStyleDTO = viewModel.z;
            if (innerFlowPageStyleDTO != null && (pageStyle2 = innerFlowPageStyleDTO.getPageStyle()) != null && pageStyle2.getWindowEntryPriority() == 2 && (entryInfo2 = promotion.getEntryInfo()) != null && entryInfo2.getShopEntry() != null) {
                C338720D9n c338720D9n = new C338720D9n(context);
                c338720D9n.LIZ(promotion, anchorInflowFeedItem);
                return c338720D9n;
            }
            PromotionProductPrivilegesStruct privilegeInfo4 = promotion.getPrivilegeInfo();
            if (privilegeInfo4 != null && (activities2 = privilegeInfo4.getActivities()) != null && activities2.getMfPromotionEvent() != null) {
                C338680D9j c338680D9j = new C338680D9j(context);
                c338680D9j.LIZ(promotion);
                return c338680D9j;
            }
            PromotionProductPrivilegesStruct privilegeInfo5 = promotion.getPrivilegeInfo();
            if (privilegeInfo5 != null && (activities = privilegeInfo5.getActivities()) != null && activities.getPlatformTextActivity() != null && promotion.hasPlatformDiscountCoupon()) {
                C338650D9g c338650D9g = new C338650D9g(context);
                c338650D9g.LIZ(promotion);
                return c338650D9g;
            }
            PromotionProductExtraStruct extraInfo = promotion.getExtraInfo();
            if (extraInfo != null && extraInfo.getCrossborderInfo() != null) {
                C326700Ckb c326700Ckb = new C326700Ckb(context);
                c326700Ckb.LIZ(promotion);
                return c326700Ckb;
            }
            PromotionProductPrivilegesStruct privilegeInfo6 = promotion.getPrivilegeInfo();
            if (privilegeInfo6 == null || privilegeInfo6.getBanners() == null || ((privilegeInfo = promotion.getPrivilegeInfo()) != null && (banners = privilegeInfo.getBanners()) != null && (promotionProductBannerStruct = (PromotionProductBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) banners)) != null && (bannerType = promotionProductBannerStruct.getBannerType()) != null && bannerType.intValue() == 4)) {
                PromotionProductAuthorEntriesStruct entryInfo4 = promotion.getEntryInfo();
                if (entryInfo4 != null && entryInfo4.getLeaderBoardEntry() != null) {
                    if (anchorInflowFeedItem.LJIJJLI) {
                        str2 = "c3865.d58821";
                    } else {
                        str2 = "c4701.d20783";
                    }
                    C0D3G c0d3g = new C0D3G(context, null, 0);
                    PromotionProductAuthorEntriesStruct entryInfo5 = promotion.getEntryInfo();
                    Intrinsics.checkNotNull(entryInfo5);
                    ProductLeaderBoardEntryStruct leaderBoardEntry = entryInfo5.getLeaderBoardEntry();
                    Intrinsics.checkNotNull(leaderBoardEntry);
                    c0d3g.D1(leaderBoardEntry, anchorV3Param, true, str2);
                    return c0d3g;
                }
                PromotionProductPrivilegesStruct privilegeInfo7 = promotion.getPrivilegeInfo();
                if (privilegeInfo7 != null && (logistics = privilegeInfo7.getLogistics()) != null && (logisticText = logistics.getLogisticText()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) logisticText)) != null && str.length() > 0) {
                    C337500D4v c337500D4v = new C337500D4v(context);
                    PromotionProductPrivilegesStruct privilegeInfo8 = promotion.getPrivilegeInfo();
                    if (privilegeInfo8 != null) {
                        logistics3 = privilegeInfo8.getLogistics();
                    }
                    c337500D4v.LIZ(logistics3);
                    return c337500D4v;
                }
                PromotionProductPrivilegesStruct privilegeInfo9 = promotion.getPrivilegeInfo();
                if (privilegeInfo9 != null && privilegeInfo9.getTags() != null) {
                    C326690Cka c326690Cka = new C326690Cka(context);
                    PromotionProductExtraStruct extraInfo2 = promotion.getExtraInfo();
                    if (extraInfo2 != null && (bigSaleInfo = extraInfo2.getBigSaleInfo()) != null) {
                        bigSaleInfo.getInBigSale();
                    }
                    c326690Cka.LIZ(promotion);
                    return c326690Cka;
                }
                PromotionProductBaseStruct baseInfo2 = promotion.getBaseInfo();
                if (baseInfo2 != null && baseInfo2.getSellingPointInfo() != null) {
                    C291560BOd c291560BOd = new C291560BOd(context);
                    PromotionProductBaseStruct baseInfo3 = promotion.getBaseInfo();
                    if (baseInfo3 != null) {
                        sellingPointInfo = baseInfo3.getSellingPointInfo();
                    }
                    c291560BOd.LIZ(sellingPointInfo);
                    return c291560BOd;
                }
                PromotionProductPrivilegesStruct privilegeInfo10 = promotion.getPrivilegeInfo();
                if (privilegeInfo10 != null && (services2 = privilegeInfo10.getServices()) != null && (promotionProductServiceStruct = (PromotionProductServiceStruct) CollectionsKt___CollectionsKt.firstOrNull((List) services2)) != null && (serviceType = promotionProductServiceStruct.getServiceType()) != null && serviceType.intValue() == 11) {
                    c10718040z = new C10718040z(context);
                    PromotionProductPrivilegesStruct privilegeInfo11 = promotion.getPrivilegeInfo();
                    if (privilegeInfo11 != null && (services3 = privilegeInfo11.getServices()) != null && (promotionProductServiceStruct2 = (PromotionProductServiceStruct) CollectionsKt___CollectionsKt.firstOrNull((List) services3)) != null) {
                        ECFrescoHelper.bindImage(c10718040z.a, promotionProductServiceStruct2.getIcon());
                        c10718040z.b.setText(promotionProductServiceStruct2.getSubtitle());
                        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                        String subtitleTextColor = promotionProductServiceStruct2.getSubtitleTextColor();
                        eCColorUtils.getClass();
                        Integer numLIZIZ = ECColorUtils.LIZIZ(subtitleTextColor);
                        if (numLIZIZ != null) {
                            c10718040z.b.setTextColor(numLIZIZ.intValue());
                            return c10718040z;
                        }
                    }
                } else {
                    PromotionProductPrivilegesStruct privilegeInfo12 = promotion.getPrivilegeInfo();
                    if (privilegeInfo12 != null && privilegeInfo12.getServices() != null) {
                        InflowFeedServiceView inflowFeedServiceView = new InflowFeedServiceView(context, null, 6);
                        PromotionProductPrivilegesStruct privilegeInfo13 = promotion.getPrivilegeInfo();
                        if (privilegeInfo13 != null && (services = privilegeInfo13.getServices()) != null) {
                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(services, 10));
                            Iterator<T> it = services.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((PromotionProductServiceStruct) it.next()).getTitle());
                            }
                        }
                        inflowFeedServiceView.LIZ(arrayList);
                        return inflowFeedServiceView;
                    }
                    InnerFlowPageStyleDTO innerFlowPageStyleDTO2 = viewModel.z;
                    if (innerFlowPageStyleDTO2 != null && (pageStyle = innerFlowPageStyleDTO2.getPageStyle()) != null && pageStyle.getWindowEntryPriority() == 1 && (entryInfo = promotion.getEntryInfo()) != null && entryInfo.getShopEntry() != null) {
                        C338720D9n c338720D9n2 = new C338720D9n(context);
                        c338720D9n2.LIZ(promotion, anchorInflowFeedItem);
                        return c338720D9n2;
                    }
                }
            } else {
                C337290D4a c337290D4a = new C337290D4a(context);
                c337290D4a.LIZ(promotion, anchorV3Param);
                return c337290D4a;
            }
        }
        return c10718040z;
    }
}
