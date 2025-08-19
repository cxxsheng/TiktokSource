package com.bytedance.android.ec.model.response.anchorv3;

import X.C0DA1;
import X.C1971707hA;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PromotionProductPrivilegesStruct implements Serializable {
    public static final C0DA1 Companion = new Object() { // from class: X.0DA1
    };

    @SerializedName("activities")
    public PromotionProductActivitiesStruct activities;

    @SerializedName("banners")
    public List<PromotionProductBannerStruct> banners;

    @SerializedName("brand_promise")
    public final PromotionBrandPromiseStruct brandPromise;

    @SerializedName("choose_panel")
    public final PromotionProductChoosePanel choosePanel;

    @SerializedName("coupons")
    public PromotionProductCouponsStruct coupons;

    @SerializedName("exclusive")
    public final PromotionExclusiveStruct exclusive;

    @SerializedName("extra_log")
    public final String extraInfo;

    @SerializedName("installment")
    public PromotionProductInstallmentStruct installment;

    @SerializedName("labels")
    public List<PromotionProductBannerStruct> labels;

    @SerializedName("logistics")
    public PromotionProductLogisticsStruct logistics;

    @SerializedName("newbee_service")
    public final PromotionNewbeeServiceStruct newbeeService;

    @SerializedName("privilege_first_area_info")
    public final PromotionProductPrivilegesFirstAreaStruct privilegeFirstAreaInfo;

    @SerializedName("services")
    public final List<PromotionProductServiceStruct> services;
    public transient List<? extends JSONObject> tagInfoShowList;

    @SerializedName("tags")
    public List<PromotionProductBannerStruct> tags;

    public final PromotionProductActivitiesStruct getActivities() {
        return this.activities;
    }

    public final List<PromotionProductBannerStruct> getBanners() {
        return this.banners;
    }

    public final PromotionBrandPromiseStruct getBrandPromise() {
        return this.brandPromise;
    }

    public final PromotionProductChoosePanel getChoosePanel() {
        return this.choosePanel;
    }

    public final PromotionProductCouponsStruct getCoupons() {
        return this.coupons;
    }

    public final PromotionExclusiveStruct getExclusive() {
        return this.exclusive;
    }

    public final String getExtraInfo() {
        return this.extraInfo;
    }

    public final PromotionProductInstallmentStruct getInstallment() {
        return this.installment;
    }

    public final List<PromotionProductBannerStruct> getLabels() {
        return this.labels;
    }

    public final PromotionProductLogisticsStruct getLogistics() {
        return this.logistics;
    }

    public final PromotionNewbeeServiceStruct getNewbeeService() {
        return this.newbeeService;
    }

    public final PromotionProductPrivilegesFirstAreaStruct getPrivilegeFirstAreaInfo() {
        return this.privilegeFirstAreaInfo;
    }

    public final List<PromotionProductServiceStruct> getServices() {
        return this.services;
    }

    public final List<PromotionProductBannerStruct> getTags() {
        return this.tags;
    }

    public final List<JSONObject> getTagInfoShowList() {
        if (this.tagInfoShowList == null) {
            this.tagInfoShowList = getAllTagsInfo();
        }
        return this.tagInfoShowList;
    }

    public final List<JSONObject> getAllTagsInfo() {
        Set<String> setKeySet;
        ArrayList arrayList = new ArrayList();
        Map<String, String> extraInfoMap = getExtraInfoMap();
        if (extraInfoMap != null && (setKeySet = extraInfoMap.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                List<JSONObject> tagsInfo = getTagsInfo((String) it.next());
                if (tagsInfo != null) {
                    arrayList.addAll(tagsInfo);
                }
            }
        }
        return arrayList;
    }

    public final Map<String, String> getExtraInfoMap() {
        String str = this.extraInfo;
        if (str != null) {
            try {
                return (Map) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<Map<String, ? extends String>>() { // from class: X.01id
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.mo.res4.anc.pro86", "gexima", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public final List<String> getTagCodeList() {
        ArrayList arrayList = new ArrayList();
        List<JSONObject> tagInfoShowList = getTagInfoShowList();
        if (tagInfoShowList != null) {
            Iterator<T> it = tagInfoShowList.iterator();
            while (it.hasNext()) {
                String strOptString = ((JSONObject) it.next()).optString("tag_code");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    public final void setActivities(PromotionProductActivitiesStruct promotionProductActivitiesStruct) {
        this.activities = promotionProductActivitiesStruct;
    }

    public final void setBanners(List<PromotionProductBannerStruct> list) {
        this.banners = list;
    }

    public final void setCoupons(PromotionProductCouponsStruct promotionProductCouponsStruct) {
        this.coupons = promotionProductCouponsStruct;
    }

    public final void setInstallment(PromotionProductInstallmentStruct promotionProductInstallmentStruct) {
        this.installment = promotionProductInstallmentStruct;
    }

    public final void setLabels(List<PromotionProductBannerStruct> list) {
        this.labels = list;
    }

    public final void setLogistics(PromotionProductLogisticsStruct promotionProductLogisticsStruct) {
        this.logistics = promotionProductLogisticsStruct;
    }

    public final void setTags(List<PromotionProductBannerStruct> list) {
        this.tags = list;
    }

    public final List<JSONObject> getTagsInfo(String key) {
        JSONObject jSONObjectOrNull;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, String> extraInfoMap = getExtraInfoMap();
        List list = null;
        if (extraInfoMap != null && (str = extraInfoMap.get(key)) != null) {
            try {
                list = (List) GsonProtectorUtils.fromJson(new Gson(), str, new TypeToken<List<? extends C1971707hA>>() { // from class: X.0894
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.mo.res4.anc.pro86", "gtag1i", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strLIZ = ((C1971707hA) it.next()).LIZ();
                if (strLIZ != null && (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(strLIZ)) != null) {
                    arrayList.add(jSONObjectOrNull);
                }
            }
        }
        return arrayList;
    }
}
