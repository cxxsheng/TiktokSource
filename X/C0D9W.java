package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.response.anchorv3.AuctionInfoStruct;
import com.bytedance.android.ec.model.response.anchorv3.CommonGirdleStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionCrossBorderStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionNewbeeServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBrandStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLink;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLogisticsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductServiceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductShopEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D9W, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9W {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJIIJ(String str) {
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str);
        if (jSONObjectOrNull == null) {
            return null;
        }
        return jSONObjectOrNull.optString("marketing_channel", null);
    }

    public static PromotionProductButtonStruct LJ(PromotionProductStruct promotionProductStruct) {
        List<PromotionProductButtonStruct> buyButtonInfos = promotionProductStruct.getBuyButtonInfos();
        PromotionProductButtonStruct promotionProductButtonStruct = null;
        if (buyButtonInfos != null && (!buyButtonInfos.isEmpty())) {
            promotionProductButtonStruct = buyButtonInfos.get(0);
        }
        return promotionProductButtonStruct;
    }

    public static String LJII(PromotionProductStruct promotionProductStruct) {
        PromotionProductExtraStruct extraInfo;
        if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && extraInfo.getProductVideo() != null) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static String LJIILL(PromotionProductStruct promotionProductStruct) {
        PromotionProductExtraStruct extraInfo;
        if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && Intrinsics.areEqual(extraInfo.getNeedCheck(), Boolean.FALSE)) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static String LJIILLIIL(PromotionProductStruct promotionProductStruct) {
        PromotionProductExtraStruct extraInfo;
        if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && extraInfo.getReplayInfo() != null) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static boolean LJIJ(PromotionProductStruct promotionProductStruct) {
        PromotionProductBaseStruct baseInfo;
        if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null && baseInfo.getProductKind() == 2) {
            return true;
        }
        return false;
    }

    public static String LJIJJ(PromotionProductStruct promotionProductStruct) {
        PromotionProductBaseStruct baseInfo;
        Long saleType;
        if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null && (saleType = baseInfo.getSaleType()) != null && saleType.longValue() == 1) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static boolean LJJI(ActivityVO activityVO) {
        Intrinsics.checkNotNullParameter(activityVO, "activityVO");
        if (activityVO.getActivityType() == 1 || activityVO.getActivityType() == 6 || activityVO.getActivityType() == 12) {
            return true;
        }
        return false;
    }

    public static String LJI(PromotionProductStruct promotionProductStruct) {
        PromotionProductExtraStruct extraInfo;
        PromotionCrossBorderStruct crossborderInfo;
        Integer customsClearType;
        if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && (crossborderInfo = extraInfo.getCrossborderInfo()) != null && (customsClearType = crossborderInfo.getCustomsClearType()) != null) {
            if (customsClearType.intValue() == 1) {
                return "BBC";
            }
            if (customsClearType.intValue() == 2) {
                return "BC";
            }
            if (customsClearType.intValue() == 3) {
                return "CC";
            }
            return "";
        }
        return "";
    }

    public static String LJIIJJI(PromotionProductStruct promotionProductStruct) {
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (coupons = privilegeInfo.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null) {
            for (Object obj : discountLabels) {
                if (((PromotionDiscountLabel) obj).getType() == 100) {
                    if (obj != null) {
                        return "new_return_coupon_bag";
                    }
                    return "";
                }
            }
            return "";
        }
        return "";
    }

    public static Pair LJIILIIL(PromotionProductStruct promotionInfoStruct) {
        Object obj;
        PromotionProductActivitiesStruct activities;
        Intrinsics.checkNotNullParameter(promotionInfoStruct, "promotionInfoStruct");
        boolean zIsOnActivity = C339470DCk.LIZJ(promotionInfoStruct).isOnActivity();
        String str = ProfileManager.VERSION;
        if (!zIsOnActivity) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        PromotionProductPrivilegesStruct privilegeInfo = promotionInfoStruct.getPrivilegeInfo();
        if (privilegeInfo == null || (activities = privilegeInfo.getActivities()) == null || activities.getDepositPresaleActivity() == null) {
            PromotionProductBaseStruct baseInfo = promotionInfoStruct.getBaseInfo();
            if (baseInfo == null || baseInfo.getPreSellType() != 1) {
                str = "0";
            } else {
                str = "2";
            }
        }
        return new Pair(obj, str);
    }

    public static boolean LJIIZILJ(PromotionProductStruct promotionProductStruct) {
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductBannerStruct> banners;
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (banners = privilegeInfo.getBanners()) != null) {
            Iterator<T> it = banners.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Integer bannerType = ((PromotionProductBannerStruct) next).getBannerType();
                if (bannerType != null && bannerType.intValue() == 2) {
                    if (next != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String LJIJI(PromotionProductStruct promotionProductStruct) {
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductServiceStruct> services;
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (services = privilegeInfo.getServices()) != null) {
            for (Object obj : services) {
                Integer serviceType = ((PromotionProductServiceStruct) obj).getServiceType();
                if (serviceType != null && serviceType.intValue() == 19) {
                    if (obj != null) {
                        return "0";
                    }
                    return ProfileManager.VERSION;
                }
            }
            return ProfileManager.VERSION;
        }
        return ProfileManager.VERSION;
    }

    public static boolean LJIL(PromotionDiscountPrice promotionDiscountPrice) {
        Intrinsics.checkNotNullParameter(promotionDiscountPrice, "promotionDiscountPrice");
        if (promotionDiscountPrice.getMinPrice() != null && promotionDiscountPrice.getMaxPrice() != null && !Intrinsics.areEqual(promotionDiscountPrice.getMaxPrice(), promotionDiscountPrice.getMinPrice())) {
            return true;
        }
        return false;
    }

    public static ECUrlModel LIZJ(PromotionProductStruct promotionProductStruct) {
        List<PromotionProductBannerStruct> banners;
        Object next;
        Integer bannerType;
        PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo != null && (banners = privilegeInfo.getBanners()) != null) {
            Iterator<T> it = banners.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    PromotionProductBannerStruct promotionProductBannerStruct = (PromotionProductBannerStruct) next;
                    Integer bannerType2 = promotionProductBannerStruct.getBannerType();
                    if ((bannerType2 != null && bannerType2.intValue() == 1) || ((bannerType = promotionProductBannerStruct.getBannerType()) != null && bannerType.intValue() == 133)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PromotionProductBannerStruct promotionProductBannerStruct2 = (PromotionProductBannerStruct) next;
            if (promotionProductBannerStruct2 != null) {
                return promotionProductBannerStruct2.getIcon();
            }
        }
        return null;
    }

    public static String LIZLLL(PromotionProductStruct promotionProductStruct) {
        PromotionProductShopEntryStruct shopEntry;
        PromotionProductBrandStruct brandInfo;
        List<PromotionProductBannerStruct> banners;
        if (promotionProductStruct != null) {
            PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo != null && (banners = privilegeInfo.getBanners()) != null) {
                Iterator<T> it = banners.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Integer bannerType = ((PromotionProductBannerStruct) next).getBannerType();
                    if (bannerType != null && bannerType.intValue() == 1) {
                        if (next != null) {
                            return "2";
                        }
                    }
                }
            }
            PromotionProductAuthorEntriesStruct entryInfo = promotionProductStruct.getEntryInfo();
            if (entryInfo != null && (shopEntry = entryInfo.getShopEntry()) != null && (brandInfo = shopEntry.getBrandInfo()) != null && Intrinsics.areEqual(brandInfo.isBrandStore(), Boolean.TRUE)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "0";
    }

    public static String LJFF(PromotionProductStruct promotionProductStruct) {
        PromotionProductActivitiesStruct activities;
        PromotionProductActivitiesStruct activities2;
        AuctionInfoStruct auctionActivity;
        PromotionProductActivitiesStruct activities3;
        PromotionProductActivitiesStruct activities4;
        CommonGirdleStruct commonGirdle;
        PromotionProductActivitiesStruct activities5;
        Integer numValueOf = null;
        if (promotionProductStruct == null) {
            return null;
        }
        PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo != null && (activities5 = privilegeInfo.getActivities()) != null) {
            if (activities5.getSecKillActivity() != null) {
                return "shop";
            }
            if (promotionProductStruct == null) {
                return null;
            }
        }
        PromotionProductPrivilegesStruct privilegeInfo2 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo2 != null && (activities3 = privilegeInfo2.getActivities()) != null) {
            if (activities3.getCommonGirdle() != null) {
                PromotionProductPrivilegesStruct privilegeInfo3 = promotionProductStruct.getPrivilegeInfo();
                if (privilegeInfo3 != null && (activities4 = privilegeInfo3.getActivities()) != null && (commonGirdle = activities4.getCommonGirdle()) != null && commonGirdle.getType() == 160) {
                    return "platform";
                }
            } else if (promotionProductStruct == null) {
                return null;
            }
        }
        PromotionProductPrivilegesStruct privilegeInfo4 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo4 == null || (activities = privilegeInfo4.getActivities()) == null || activities.getAuctionActivity() == null) {
            return null;
        }
        PromotionProductPrivilegesStruct privilegeInfo5 = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo5 != null && (activities2 = privilegeInfo5.getActivities()) != null && (auctionActivity = activities2.getAuctionActivity()) != null) {
            numValueOf = Integer.valueOf(auctionActivity.getStatus());
        }
        return String.valueOf(numValueOf);
    }

    public static String LJIIIIZZ(PromotionProductStruct promotionProductStruct) {
        List<PromotionProductBannerStruct> banners;
        String logExtra;
        JSONObject jSONObjectOrNull;
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductBannerStruct> tags;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (tags = privilegeInfo.getTags()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tags, 10));
            Iterator<T> it = tags.iterator();
            while (it.hasNext()) {
                arrayList.add(((PromotionProductBannerStruct) it.next()).getTrackTag());
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
            if (listFilterNotNull != null) {
                linkedHashSet.addAll(listFilterNotNull);
            }
        }
        if (LJIIZILJ(promotionProductStruct)) {
            linkedHashSet.add("baseverified");
        }
        if (promotionProductStruct != null) {
            PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
            if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null) {
                String strOptString = jSONObjectOrNull.optString("label_name");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                linkedHashSet.addAll(StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            }
            PromotionProductPrivilegesStruct privilegeInfo2 = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo2 != null && (banners = privilegeInfo2.getBanners()) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(banners, 10));
                Iterator<T> it2 = banners.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((PromotionProductBannerStruct) it2.next()).getTrackTag());
                }
                List listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(arrayList2);
                if (listFilterNotNull2 != null) {
                    linkedHashSet.addAll(listFilterNotNull2);
                }
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046 A[PHI: r6 r7 r8 r9 r10 r11 r12 r13 r14 r15
      0x0046: PHI (r6v8 java.lang.Integer) = (r6v1 java.lang.Integer), (r6v9 java.lang.Integer) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r7v8 java.lang.String) = (r7v1 java.lang.String), (r7v9 java.lang.String) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r8v8 java.lang.String) = (r8v1 java.lang.String), (r8v9 java.lang.String) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r9v8 java.lang.String) = (r9v1 java.lang.String), (r9v9 java.lang.String) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r10v8 java.lang.String) = (r10v1 java.lang.String), (r10v9 java.lang.String) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r11v8 java.lang.String) = (r11v1 java.lang.String), (r11v9 java.lang.String) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r12v8 com.bytedance.android.ec.model.ECAdLogExtra) = (r12v1 com.bytedance.android.ec.model.ECAdLogExtra), (r12v9 com.bytedance.android.ec.model.ECAdLogExtra) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r13v8 com.bytedance.android.ec.model.ECBoltParam) = (r13v1 com.bytedance.android.ec.model.ECBoltParam), (r13v9 com.bytedance.android.ec.model.ECBoltParam) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r14v8 java.lang.String) = (r14v1 java.lang.String), (r14v9 java.lang.String) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r15v7 java.lang.String) = (r15v0 java.lang.String), (r15v8 java.lang.String) binds: [B:39:0x00a2, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5 A[PHI: r6 r7 r8 r9 r10 r11 r12 r13 r14 r15
      0x00a5: PHI (r6v2 java.lang.Integer) = (r6v1 java.lang.Integer), (r6v8 java.lang.Integer) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v8 java.lang.String) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v8 java.lang.String) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v8 java.lang.String) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v8 java.lang.String) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v8 java.lang.String) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r12v2 com.bytedance.android.ec.model.ECAdLogExtra) = (r12v1 com.bytedance.android.ec.model.ECAdLogExtra), (r12v8 com.bytedance.android.ec.model.ECAdLogExtra) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r13v2 com.bytedance.android.ec.model.ECBoltParam) = (r13v1 com.bytedance.android.ec.model.ECBoltParam), (r13v8 com.bytedance.android.ec.model.ECBoltParam) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v8 java.lang.String) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v7 java.lang.String) binds: [B:39:0x00a2, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa A[PHI: r6 r7 r8 r9 r10 r11 r12 r13 r14 r15 r16
      0x00aa: PHI (r6v3 java.lang.Integer) = (r6v2 java.lang.Integer), (r6v7 java.lang.Integer) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v7 java.lang.String) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v7 java.lang.String) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v7 java.lang.String) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r10v3 java.lang.String) = (r10v2 java.lang.String), (r10v7 java.lang.String) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r11v3 java.lang.String) = (r11v2 java.lang.String), (r11v7 java.lang.String) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r12v3 com.bytedance.android.ec.model.ECAdLogExtra) = (r12v2 com.bytedance.android.ec.model.ECAdLogExtra), (r12v7 com.bytedance.android.ec.model.ECAdLogExtra) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r13v3 com.bytedance.android.ec.model.ECBoltParam) = (r13v2 com.bytedance.android.ec.model.ECBoltParam), (r13v7 com.bytedance.android.ec.model.ECBoltParam) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r14v3 java.lang.String) = (r14v2 java.lang.String), (r14v7 java.lang.String) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v6 java.lang.String) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00aa: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v5 java.lang.String) binds: [B:42:0x00a7, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00af A[PHI: r6 r7 r8 r9 r10 r11 r12 r13 r14 r15 r16 r17
      0x00af: PHI (r6v4 java.lang.Integer) = (r6v3 java.lang.Integer), (r6v6 java.lang.Integer), (r6v6 java.lang.Integer) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v6 java.lang.String), (r7v6 java.lang.String) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v6 java.lang.String), (r8v6 java.lang.String) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r9v4 java.lang.String) = (r9v3 java.lang.String), (r9v6 java.lang.String), (r9v6 java.lang.String) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v6 java.lang.String), (r10v6 java.lang.String) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r11v4 java.lang.String) = (r11v3 java.lang.String), (r11v6 java.lang.String), (r11v6 java.lang.String) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r12v4 com.bytedance.android.ec.model.ECAdLogExtra) = 
      (r12v3 com.bytedance.android.ec.model.ECAdLogExtra)
      (r12v6 com.bytedance.android.ec.model.ECAdLogExtra)
      (r12v6 com.bytedance.android.ec.model.ECAdLogExtra)
     binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r13v4 com.bytedance.android.ec.model.ECBoltParam) = 
      (r13v3 com.bytedance.android.ec.model.ECBoltParam)
      (r13v6 com.bytedance.android.ec.model.ECBoltParam)
      (r13v6 com.bytedance.android.ec.model.ECBoltParam)
     binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r14v4 java.lang.String) = (r14v3 java.lang.String), (r14v6 java.lang.String), (r14v6 java.lang.String) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r15v3 java.lang.String) = (r15v2 java.lang.String), (r15v5 java.lang.String), (r15v5 java.lang.String) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r16v2 java.lang.String) = (r16v1 java.lang.String), (r16v4 java.lang.String), (r16v4 java.lang.String) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r17v1 java.lang.String) = (r17v0 java.lang.String), (r17v3 java.lang.String), (r17v3 java.lang.String) binds: [B:45:0x00ac, B:20:0x005e, B:22:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ec.model.order.ECOrderTrackerData LJJIFFI(com.bytedance.android.shopping.anchorv3.AnchorV3Param r21) {
        /*
            com.bytedance.android.ec.model.order.ECOrderTrackerData r3 = new com.bytedance.android.ec.model.order.ECOrderTrackerData
            if (r21 == 0) goto Lb1
            java.lang.String r4 = r21.getEntranceInfo()
            com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam r0 = r21.getRequestParam()
            if (r0 == 0) goto L14
            java.lang.String r5 = r0.getSourcePage()
            if (r5 != 0) goto L16
        L14:
            java.lang.String r5 = ""
        L16:
            if (r21 == 0) goto L98
            java.lang.Integer r6 = r21.getFollowStatus()
            java.lang.String r7 = r21.getAuthorId()
            java.lang.String r8 = r21.getSecAuthorId()
            java.lang.String r9 = r21.getVideoId()
            java.lang.String r10 = r21.getEComEntranceFrom()
            java.lang.String r11 = r21.getEnterMethod()
            com.bytedance.android.ec.model.ECAdLogExtra r12 = r21.getAdLogExtra()
            com.bytedance.android.ec.model.ECBoltParam r13 = r21.getBoltParam()
            java.lang.String r14 = r21.getApplyCouponIds()
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r0 = r21.getLogExtraData()
            if (r0 == 0) goto La1
            java.lang.String r15 = r0.getLabelNameFromLive()
        L46:
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r0 = r21.getLogExtraData()
            if (r0 == 0) goto La5
            java.lang.String r16 = r0.getBaseVerifiedCategory()
        L50:
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r0 = r21.getLogExtraData()
            if (r0 == 0) goto Laa
            java.lang.String r17 = r0.getLabelNameLive()
        L5a:
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r0 = r21.getLogExtraData()
            if (r0 == 0) goto Laf
            boolean r0 = X.C335550Cys.LIZJ(r0)
            r1 = 1
            if (r0 != r1) goto Laf
        L67:
            if (r21 == 0) goto L8f
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r0 = r21.getLogExtraData()
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.getV3EventsAdditions()
            if (r0 == 0) goto L8f
            org.json.JSONObject r0 = com.bytedance.android.ec.core.utils.StringExtensionsKt.toJSONObjectOrNull(r0)
            if (r0 == 0) goto L8f
            java.lang.String r2 = "card_status"
            java.lang.String r19 = r0.optString(r2)
        L81:
            java.lang.String r20 = r21.getRecommendInfo()
            java.lang.String r21 = r21.getAuthorOpenId()
        L89:
            r18 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r3
        L8f:
            r19 = 0
            if (r21 != 0) goto L81
            r20 = 0
            r21 = 0
            goto L89
        L98:
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
        La1:
            r15 = 0
            if (r21 == 0) goto La5
            goto L46
        La5:
            r16 = 0
            if (r21 == 0) goto Laa
            goto L50
        Laa:
            r17 = 0
            if (r21 == 0) goto Laf
            goto L5a
        Laf:
            r1 = 0
            goto L67
        Lb1:
            r4 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D9W.LJJIFFI(com.bytedance.android.shopping.anchorv3.AnchorV3Param):com.bytedance.android.ec.model.order.ECOrderTrackerData");
    }

    public static String LIZIZ(PromotionProductStruct promotionProductStruct, String str) {
        PromotionProductPrivilegesStruct privilegeInfo;
        List<PromotionProductBannerStruct> banners;
        Object next;
        String trackTag;
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (banners = privilegeInfo.getBanners()) != null) {
            Iterator<T> it = banners.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Integer bannerType = ((PromotionProductBannerStruct) next).getBannerType();
                    if (bannerType != null && bannerType.intValue() == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PromotionProductBannerStruct promotionProductBannerStruct = (PromotionProductBannerStruct) next;
            if (promotionProductBannerStruct != null && (trackTag = promotionProductBannerStruct.getTrackTag()) != null) {
                return trackTag;
            }
        }
        return str;
    }

    public static boolean LJJ(Long l, PromotionDiscountPrice promotionDiscountPrice) {
        Intrinsics.checkNotNullParameter(promotionDiscountPrice, "promotionDiscountPrice");
        Long minPrice = promotionDiscountPrice.getMinPrice();
        if (minPrice == null || l.longValue() <= minPrice.longValue() || minPrice.longValue() <= 0 || promotionDiscountPrice.getHeader().length() <= 0) {
            return false;
        }
        return true;
    }

    public static String LJIILJJIL(PromotionProductStruct promotionProductStruct, String str) throws JSONException {
        JSONObject jSONObjectLJIIZILJ;
        PromotionProductExtraStruct extraInfo;
        String trackExtra;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObject = null;
        if (str != null) {
            jSONObjectLJIIZILJ = C337620D5h.LJIIZILJ(str);
        } else {
            jSONObjectLJIIZILJ = null;
        }
        if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && (trackExtra = extraInfo.getTrackExtra()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(trackExtra)) != null) {
            jSONObjectOrNull.put("cart_track", String.valueOf(jSONObjectLJIIZILJ));
            if (jSONObjectLJIIZILJ != null) {
                jSONObjectOrNull.put("ecom_scene_id", jSONObjectLJIIZILJ.optString("ecom_scene_id"));
                jSONObjectOrNull.put("author_id", jSONObjectLJIIZILJ.optString("anchor_id"));
                jSONObjectOrNull.put("room_id", jSONObjectLJIIZILJ.optString("room_id"));
                jSONObjectOrNull.put("group_id", jSONObjectLJIIZILJ.optString("group_id"));
                jSONObjectOrNull.put("promotion_id", jSONObjectLJIIZILJ.optString("promotion_id"));
            }
            jSONObject = jSONObjectOrNull;
        }
        return String.valueOf(jSONObject);
    }

    public static String LJIIIZ(PromotionProductStruct promotionProductStruct, String str) {
        Set linkedHashSet;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductLogisticsStruct logistics;
        Integer arriveTime;
        String str2;
        List<PromotionProductBannerStruct> banners;
        PromotionNewbeeServiceStruct newbeeService;
        List<PromotionProductServiceStruct> services;
        String logExtra;
        JSONObject jSONObjectOrNull;
        PromotionProductPrivilegesStruct privilegeInfo2;
        List<PromotionProductBannerStruct> tags;
        List listSplit$default;
        if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (linkedHashSet = CollectionsKt___CollectionsKt.toMutableSet(listSplit$default)) == null) {
            linkedHashSet = new LinkedHashSet();
        }
        if (promotionProductStruct != null && (privilegeInfo2 = promotionProductStruct.getPrivilegeInfo()) != null && (tags = privilegeInfo2.getTags()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tags, 10));
            Iterator<T> it = tags.iterator();
            while (it.hasNext()) {
                arrayList.add(((PromotionProductBannerStruct) it.next()).getTrackTag());
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
            if (listFilterNotNull != null) {
                linkedHashSet.addAll(listFilterNotNull);
            }
        }
        if (LJIIZILJ(promotionProductStruct)) {
            linkedHashSet.add("baseverified");
        }
        if (promotionProductStruct != null) {
            PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
            if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null) {
                String strOptString = jSONObjectOrNull.optString("label_name");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                linkedHashSet.addAll(StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            }
            PromotionProductPrivilegesStruct privilegeInfo3 = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo3 != null && (newbeeService = privilegeInfo3.getNewbeeService()) != null && (services = newbeeService.getServices()) != null && (!services.isEmpty())) {
                linkedHashSet.add("newright");
            }
            PromotionProductPrivilegesStruct privilegeInfo4 = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo4 != null && (banners = privilegeInfo4.getBanners()) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(banners, 10));
                Iterator<T> it2 = banners.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((PromotionProductBannerStruct) it2.next()).getTrackTag());
                }
                List listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(arrayList2);
                if (listFilterNotNull2 != null) {
                    linkedHashSet.addAll(listFilterNotNull2);
                }
            }
        }
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (logistics = privilegeInfo.getLogistics()) != null && (arriveTime = logistics.getArriveTime()) != null) {
            int iIntValue = arriveTime.intValue();
            if (iIntValue != 4) {
                if (iIntValue != 5) {
                    str2 = "";
                } else {
                    str2 = "arrivetmr";
                }
            } else {
                str2 = "arrivetoday";
            }
            linkedHashSet.add(str2);
        }
        linkedHashSet.remove("");
        return CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static boolean LJIJJLI(Long l, PromotionDiscountPrice promotionDiscountPrice, Long l2) {
        Intrinsics.checkNotNullParameter(promotionDiscountPrice, "promotionDiscountPrice");
        if (l2 == null || l2.longValue() <= 0) {
            l2 = promotionDiscountPrice.getMinPrice();
        }
        if (l == null || l2 == null || l.longValue() <= l2.longValue() || l2.longValue() <= 0 || promotionDiscountPrice.getHeader().length() <= 0) {
            return false;
        }
        return true;
    }

    public static HashMap LIZ(HashMap map, ECOrderTrackerData trackerData, ProductPurchaseInfo purchaseInfo) {
        String passThroughEventData;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        Intrinsics.checkNotNullParameter(purchaseInfo, "purchaseInfo");
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        map2.putAll(map);
        if (trackerData.isFromFeedProductGuessULike() || ((passThroughEventData = purchaseInfo.getPassThroughEventData()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(passThroughEventData)) != null && Intrinsics.areEqual(jSONObjectOrNull.optString("module_label"), "guess_you_like_product") && jSONObjectOrNull.optBoolean("is_product_flow_page"))) {
            map2.put("ecom_group_type", "product_card");
        }
        return map2;
    }

    public static String LJIIL(PromotionProductStruct promotion, int i, boolean z) {
        PromotionProductLink links;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        if (i != 6) {
            List<PromotionProductButtonStruct> buyButtonInfos = promotion.getBuyButtonInfos();
            if (buyButtonInfos == null || !(!buyButtonInfos.isEmpty()) || (links = buyButtonInfos.get(0).getLinks()) == null) {
                return null;
            }
            return links.getH5Url();
        }
        List<PromotionProductButtonStruct> buyButtonInfos2 = promotion.getBuyButtonInfos();
        if (buyButtonInfos2 == null || buyButtonInfos2.size() < 2) {
            return null;
        }
        if (z) {
            PromotionProductLink links2 = buyButtonInfos2.get(0).getLinks();
            if (links2 == null) {
                return null;
            }
            return links2.getH5Url();
        }
        PromotionProductLink links3 = buyButtonInfos2.get(1).getLinks();
        if (links3 == null) {
            return null;
        }
        return links3.getH5Url();
    }
}
