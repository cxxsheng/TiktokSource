package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338690D9k {
    public static final String LIZ(PromotionProductStruct promotionProductStruct) {
        List<PromotionProductServiceStruct> services;
        PromotionProductServiceStruct promotionProductServiceStruct;
        Integer serviceType;
        List<PromotionProductBannerStruct> tags;
        PromotionProductBannerStruct promotionProductBannerStruct;
        Integer bannerType;
        List<PromotionProductBannerStruct> banners;
        PromotionProductBannerStruct promotionProductBannerStruct2;
        Integer bannerType2;
        PromotionProductActivitiesStruct activities;
        PromotionProductActivitiesStruct activities2;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "<this>");
        PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
        List<PromotionProductBannerStruct> banners2 = null;
        if (privilegeInfo != null && (activities2 = privilegeInfo.getActivities()) != null && activities2.getMfPromotionEvent() != null) {
            return "daily_reduction";
        }
        PromotionProductPrivilegesStruct privilegeInfo2 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo2 != null && (activities = privilegeInfo2.getActivities()) != null && activities.getPlatformTextActivity() != null) {
            return "nice_stuff";
        }
        PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
        if (extraInfo != null && extraInfo.getCrossborderInfo() != null) {
            return "global";
        }
        PromotionProductPrivilegesStruct privilegeInfo3 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo3 != null) {
            banners2 = privilegeInfo3.getBanners();
        }
        if (banners2 != null) {
            PromotionProductPrivilegesStruct privilegeInfo4 = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo4 == null || (banners = privilegeInfo4.getBanners()) == null || (promotionProductBannerStruct2 = (PromotionProductBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) banners)) == null || (bannerType2 = promotionProductBannerStruct2.getBannerType()) == null) {
                return "";
            }
            if (bannerType2.intValue() == 14) {
                return "best_selected";
            }
            if (bannerType2.intValue() != 1) {
                return "";
            }
            return Constants.PHONE_BRAND;
        }
        PromotionProductPrivilegesStruct privilegeInfo5 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo5 != null && privilegeInfo5.getTags() != null) {
            PromotionProductPrivilegesStruct privilegeInfo6 = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo6 == null || (tags = privilegeInfo6.getTags()) == null || (promotionProductBannerStruct = (PromotionProductBannerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) tags)) == null || (bannerType = promotionProductBannerStruct.getBannerType()) == null || bannerType.intValue() != 7) {
                return "";
            }
            return "selected_product";
        }
        PromotionProductAuthorEntriesStruct entryInfo = promotionProductStruct.getEntryInfo();
        if (entryInfo != null && entryInfo.getLeaderBoardEntry() != null) {
            return "ranking_list";
        }
        PromotionProductBaseStruct baseInfo = promotionProductStruct.getBaseInfo();
        if (baseInfo != null && baseInfo.getSellingPointInfo() != null) {
            return "selling_point";
        }
        PromotionProductPrivilegesStruct privilegeInfo7 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo7 != null && (services = privilegeInfo7.getServices()) != null && (promotionProductServiceStruct = (PromotionProductServiceStruct) CollectionsKt___CollectionsKt.firstOrNull((List) services)) != null && (serviceType = promotionProductServiceStruct.getServiceType()) != null && serviceType.intValue() == 11) {
            return "secure_buy";
        }
        PromotionProductPrivilegesStruct privilegeInfo8 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo8 == null || privilegeInfo8.getServices() == null) {
            return "";
        }
        return "aftersale_information";
    }
}
