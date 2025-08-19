package X;

import android.text.TextUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.response.anchorv3.BenefitComponent;
import com.bytedance.android.ec.model.response.anchorv3.CountryItemStruct;
import com.bytedance.android.ec.model.response.anchorv3.LogisticItemDTO;
import com.bytedance.android.ec.model.response.anchorv3.LogisticLineDTO;
import com.bytedance.android.ec.model.response.anchorv3.ProductTaxStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionBigSaleStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionBrandPromiseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionExclusiveStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionMarketFloor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionNewbeeChannelComponent;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCommentsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLogisticsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionReceiveAddrStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionShoppingGuideItemStruct;
import com.bytedance.android.shopping.anchorv3.anchorv3.repository.dto.PromotionProductHaiNanStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338810D9w {
    public static final C338820D9x LIZ(PromotionProductStruct promotionProductStruct) {
        List<String> logisticText;
        Integer fastDispatch;
        Long praiseRate;
        Long maxPrice;
        String header;
        ECUrlModel icon;
        Object objCreateFailure;
        PromotionNewbeeChannelComponent newbeeChannelInfo;
        String title;
        PromotionProductBaseStruct baseInfo;
        Long sales;
        String promotionSourceText;
        long jLongValue;
        boolean zBooleanValue;
        List<String> sellingPoints;
        PromotionProductPriceStruct productPrice;
        String header2;
        boolean z;
        C0A8S c0a8s;
        C2066207wP c2066207wP;
        C0AD3 c0ad3;
        PromotionReceiveAddrStruct receiveAddrInfo;
        ECUrlModel arriveIcon;
        Integer arriveTime;
        ECUrlModel prefixIcon;
        String middleText;
        boolean z2;
        ArrayList arrayList;
        List<PromotionShoppingGuideItemStruct> shoppingGuideAttr;
        String shoppingGuideSchema;
        PromotionBrandPromiseStruct brandPromise;
        BenefitComponent benefitComponent;
        PromotionExclusiveStruct exclusive;
        PromotionProductCouponsStruct coupons;
        PromotionProductLogisticsStruct logistics;
        List<LogisticLineDTO> logisticLines;
        ArrayList arrayList2;
        PromotionBigSaleStruct bigSaleInfo;
        PromotionProductLogisticsStruct logistics2;
        PromotionProductLogisticsStruct logistics3;
        PromotionProductLogisticsStruct logistics4;
        PromotionProductLogisticsStruct logistics5;
        PromotionProductLogisticsStruct logistics6;
        CountryItemStruct brandCountry;
        ProductTaxStruct taxInfo;
        PromotionProductHaiNanStruct.PurchaseQualificationStruct purchaseQualification;
        Boolean favorited;
        Long totalCount;
        Object additionModulesData;
        Map map;
        PromotionProductActivitiesStruct activities;
        PromotionMarketFloor platformTextActivity;
        PromotionProductLogisticsStruct logistics7;
        PromotionProductLogisticsStruct logistics8;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels;
        List<PromotionProductServiceStruct> services;
        String icon2;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "<this>");
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
        String str = "";
        if (privilegeInfo != null && (services = privilegeInfo.getServices()) != null) {
            for (PromotionProductServiceStruct promotionProductServiceStruct : services) {
                C0DA0 c0da0 = new C0DA0();
                if (promotionProductServiceStruct.getTitle() != null && (!TextUtils.isEmpty(r0))) {
                    promotionProductServiceStruct.getSubtitle();
                }
                String smallIcon = promotionProductServiceStruct.getSmallIcon();
                if (smallIcon != null && smallIcon.length() > 0) {
                    c0da0.LIZ = smallIcon;
                }
                String str2 = c0da0.LIZ;
                if ((str2 == null || str2.length() == 0) && (icon2 = promotionProductServiceStruct.getIcon()) != null && icon2.length() > 0) {
                    c0da0.LIZ = icon2;
                }
                Integer serviceType = promotionProductServiceStruct.getServiceType();
                if (serviceType != null) {
                    serviceType.intValue();
                }
                promotionProductServiceStruct.getShowOnTop();
                promotionProductServiceStruct.getSubtitleTextColor();
                arrayList3.add(c0da0);
            }
        }
        PromotionProductPrivilegesStruct privilegeInfo2 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo2 != null && (coupons2 = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons2.getDiscountLabels()) != null) {
            for (PromotionDiscountLabel promotionDiscountLabel : discountLabels) {
                arrayList4.add(new C2163008Sr(promotionDiscountLabel.getType(), promotionDiscountLabel.getTag(), promotionDiscountLabel.getTagHeader(), promotionDiscountLabel.getId(), 16));
            }
        }
        PromotionProductPrivilegesStruct privilegeInfo3 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo3 != null && (logistics8 = privilegeInfo3.getLogistics()) != null) {
            logisticText = logistics8.getLogisticText();
        } else {
            logisticText = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo4 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo4 != null && (logistics7 = privilegeInfo4.getLogistics()) != null) {
            fastDispatch = logistics7.getFastDispatch();
        } else {
            fastDispatch = null;
        }
        PromotionProductCommentsStruct commentInfo = promotionProductStruct.getCommentInfo();
        if (commentInfo != null) {
            praiseRate = commentInfo.getPraiseRate();
        } else {
            praiseRate = null;
        }
        Long lLJ = C0DAJ.LJ(promotionProductStruct.getProductPrice());
        PromotionProductPriceStruct productPrice2 = promotionProductStruct.getProductPrice();
        if (productPrice2 != null) {
            maxPrice = productPrice2.getMaxPrice();
        } else {
            maxPrice = null;
        }
        Long lLIZJ = C0DAJ.LIZJ(promotionProductStruct.getProductPrice());
        PromotionDiscountPrice promotionDiscountPriceLIZIZ = C0DAJ.LIZIZ(promotionProductStruct.getProductPrice());
        PromotionProductPriceStruct productPrice3 = promotionProductStruct.getProductPrice();
        if (productPrice3 != null) {
            header = productPrice3.getHeader();
        } else {
            header = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo5 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo5 != null && (activities = privilegeInfo5.getActivities()) != null && (platformTextActivity = activities.getPlatformTextActivity()) != null) {
            icon = platformTextActivity.getIcon();
        } else {
            icon = null;
        }
        try {
            PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
            if (extraInfo != null) {
                additionModulesData = extraInfo.getAdditionModulesData();
            } else {
                additionModulesData = null;
            }
            if (!(additionModulesData instanceof Map) || (map = (Map) additionModulesData) == null) {
                objCreateFailure = null;
            } else {
                Gson gson = new Gson();
                objCreateFailure = (PromotionProductHaiNanStruct) gson.fromJson(gson.toJson(map.get("hainan_info")), PromotionProductHaiNanStruct.class);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.de.vo.goo37", "tra25goo1ivo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        PromotionProductHaiNanStruct promotionProductHaiNanStruct = (PromotionProductHaiNanStruct) objCreateFailure;
        PromotionNewbeeChannelComponent newbeeChannelInfo2 = promotionProductStruct.getNewbeeChannelInfo();
        if (newbeeChannelInfo2 != null && newbeeChannelInfo2.getLocation() == 1) {
            newbeeChannelInfo = promotionProductStruct.getNewbeeChannelInfo();
        } else {
            newbeeChannelInfo = null;
        }
        PromotionProductBaseStruct baseInfo2 = promotionProductStruct.getBaseInfo();
        if (baseInfo2 == null || (title = baseInfo2.getTitle()) == null) {
            title = "";
        }
        PromotionProductBaseStruct baseInfo3 = promotionProductStruct.getBaseInfo();
        if ((baseInfo3 != null && Intrinsics.areEqual(baseInfo3.getHideSales(), Boolean.TRUE)) || (baseInfo = promotionProductStruct.getBaseInfo()) == null) {
            sales = null;
        } else {
            sales = baseInfo.getSales();
        }
        PromotionProductBaseStruct baseInfo4 = promotionProductStruct.getBaseInfo();
        if (baseInfo4 == null || (promotionSourceText = baseInfo4.getPromotionSourceText()) == null) {
            promotionSourceText = "";
        }
        PromotionProductCommentsStruct commentInfo2 = promotionProductStruct.getCommentInfo();
        if (commentInfo2 != null && (totalCount = commentInfo2.getTotalCount()) != null) {
            jLongValue = totalCount.longValue();
        } else {
            jLongValue = 0;
        }
        PromotionProductExtraStruct extraInfo2 = promotionProductStruct.getExtraInfo();
        if (extraInfo2 != null && (favorited = extraInfo2.getFavorited()) != null) {
            zBooleanValue = favorited.booleanValue();
        } else {
            zBooleanValue = false;
        }
        PromotionProductCommentsStruct commentInfo3 = promotionProductStruct.getCommentInfo();
        if (commentInfo3 != null) {
            sellingPoints = commentInfo3.getSellingPoints();
        } else {
            sellingPoints = null;
        }
        PromotionProductBaseStruct baseInfo5 = promotionProductStruct.getBaseInfo();
        if ((baseInfo5 != null && baseInfo5.isFindGood()) || (productPrice = promotionProductStruct.getProductPrice()) == null) {
            header2 = null;
        } else {
            header2 = productPrice.getHeader();
        }
        PromotionProductBaseStruct baseInfo6 = promotionProductStruct.getBaseInfo();
        if (baseInfo6 != null && baseInfo6.isFindGood()) {
            z = true;
        } else {
            z = false;
        }
        if (promotionProductHaiNanStruct != null && (purchaseQualification = promotionProductHaiNanStruct.getPurchaseQualification()) != null) {
            c0a8s = new C0A8S(purchaseQualification.getText(), purchaseQualification.getUrl());
        } else {
            c0a8s = null;
        }
        PromotionProductBaseStruct baseInfo7 = promotionProductStruct.getBaseInfo();
        if (baseInfo7 != null && (taxInfo = baseInfo7.getTaxInfo()) != null) {
            String text = taxInfo.getText();
            if (text == null) {
                text = "";
            }
            String url = taxInfo.getUrl();
            if (url != null) {
                str = url;
            }
            c2066207wP = new C2066207wP(text, str);
        } else {
            c2066207wP = null;
        }
        if (promotionProductHaiNanStruct != null && (brandCountry = promotionProductHaiNanStruct.getBrandCountry()) != null) {
            c0ad3 = new C0AD3(brandCountry.getIcon(), brandCountry.getCnName());
        } else {
            c0ad3 = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo6 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo6 != null && (logistics6 = privilegeInfo6.getLogistics()) != null) {
            receiveAddrInfo = logistics6.getReceiveAddrInfo();
        } else {
            receiveAddrInfo = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo7 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo7 != null && (logistics5 = privilegeInfo7.getLogistics()) != null) {
            arriveIcon = logistics5.getArriveIcon();
        } else {
            arriveIcon = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo8 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo8 != null && (logistics4 = privilegeInfo8.getLogistics()) != null) {
            arriveTime = logistics4.getArriveTime();
        } else {
            arriveTime = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo9 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo9 != null && (logistics3 = privilegeInfo9.getLogistics()) != null) {
            prefixIcon = logistics3.getPrefixIcon();
        } else {
            prefixIcon = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo10 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo10 != null && (logistics2 = privilegeInfo10.getLogistics()) != null) {
            middleText = logistics2.getMiddleText();
        } else {
            middleText = null;
        }
        C319240CWp c319240CWp = new C319240CWp(receiveAddrInfo, arriveIcon, arriveTime, prefixIcon, middleText);
        PromotionProductExtraStruct extraInfo3 = promotionProductStruct.getExtraInfo();
        if (extraInfo3 != null && (bigSaleInfo = extraInfo3.getBigSaleInfo()) != null && bigSaleInfo.getInBigSale()) {
            z2 = true;
        } else {
            z2 = false;
        }
        PromotionProductPrivilegesStruct privilegeInfo11 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo11 != null && (logistics = privilegeInfo11.getLogistics()) != null && (logisticLines = logistics.getLogisticLines()) != null) {
            int i = 10;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(logisticLines, 10));
            for (LogisticLineDTO logisticLineDTO : logisticLines) {
                List<LogisticItemDTO> logisticItems = logisticLineDTO.getLogisticItems();
                if (logisticItems != null) {
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(logisticItems, i));
                    for (LogisticItemDTO logisticItemDTO : logisticItems) {
                        arrayList2.add(new C319400CXf(logisticItemDTO.getItemType(), logisticItemDTO.getPic(), logisticItemDTO.getText(), logisticItemDTO.getFontColor(), logisticItemDTO.getFontType()));
                    }
                } else {
                    arrayList2 = null;
                }
                arrayList.add(new C425801eP(arrayList2, logisticLineDTO.getJumpUrl(), logisticLineDTO.getType()));
                i = 10;
            }
        } else {
            arrayList = null;
        }
        PromotionProductExtraStruct extraInfo4 = promotionProductStruct.getExtraInfo();
        if (extraInfo4 != null) {
            shoppingGuideAttr = extraInfo4.getShoppingGuideAttr();
        } else {
            shoppingGuideAttr = null;
        }
        PromotionProductExtraStruct extraInfo5 = promotionProductStruct.getExtraInfo();
        if (extraInfo5 != null) {
            shoppingGuideSchema = extraInfo5.getShoppingGuideSchema();
        } else {
            shoppingGuideSchema = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo12 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo12 != null) {
            brandPromise = privilegeInfo12.getBrandPromise();
        } else {
            brandPromise = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo13 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo13 != null && (coupons = privilegeInfo13.getCoupons()) != null) {
            benefitComponent = coupons.getBenefitComponent();
        } else {
            benefitComponent = null;
        }
        PromotionProductPrivilegesStruct privilegeInfo14 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo14 != null) {
            exclusive = privilegeInfo14.getExclusive();
        } else {
            exclusive = null;
        }
        return new C338820D9x(title, lLJ, maxPrice, lLIZJ, sales, icon, arrayList3, arrayList4, promotionSourceText, logisticText, fastDispatch, jLongValue, praiseRate, zBooleanValue, promotionDiscountPriceLIZIZ, sellingPoints, header2, z, c0a8s, c2066207wP, c0ad3, c319240CWp, z2, arrayList, shoppingGuideAttr, shoppingGuideSchema, brandPromise, benefitComponent, newbeeChannelInfo, exclusive, header);
    }
}
