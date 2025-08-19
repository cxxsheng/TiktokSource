package com.bytedance.android.ec.model;

import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ClickButtonParam implements Serializable {
    public final String authorId;
    public final boolean back2AnchorV3Page;
    public final List<PromotionDiscountLabel> discountLabels;
    public final String enterFrom;
    public final String entranceInfo;
    public final String groupId;
    public final String itemId;
    public final Map<String, String> logExtra;
    public final String marketingChannel;
    public final String metaParams;
    public final String productId;
    public final String promotionId;
    public final String promotionSource;
    public final String roomId;
    public final String schema;
    public final String secAuthorId;
    public final String shopId;
    public final List<SingleClickParam> singleClickParams;
    public final Map<String, String> trackAdditions;

    public final ClickButtonParam copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, String str12, String str13, Map<String, String> map, Map<String, String> map2, String entranceInfo, List<PromotionDiscountLabel> list, List<SingleClickParam> singleClickParams) {
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(singleClickParams, "singleClickParams");
        return new ClickButtonParam(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, z, str11, str12, str13, map, map2, entranceInfo, list, singleClickParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickButtonParam)) {
            return false;
        }
        ClickButtonParam clickButtonParam = (ClickButtonParam) obj;
        return Intrinsics.areEqual(this.productId, clickButtonParam.productId) && Intrinsics.areEqual(this.promotionId, clickButtonParam.promotionId) && Intrinsics.areEqual(this.promotionSource, clickButtonParam.promotionSource) && Intrinsics.areEqual(this.authorId, clickButtonParam.authorId) && Intrinsics.areEqual(this.secAuthorId, clickButtonParam.secAuthorId) && Intrinsics.areEqual(this.groupId, clickButtonParam.groupId) && Intrinsics.areEqual(this.shopId, clickButtonParam.shopId) && Intrinsics.areEqual(this.itemId, clickButtonParam.itemId) && Intrinsics.areEqual(this.metaParams, clickButtonParam.metaParams) && Intrinsics.areEqual(this.roomId, clickButtonParam.roomId) && this.back2AnchorV3Page == clickButtonParam.back2AnchorV3Page && Intrinsics.areEqual(this.schema, clickButtonParam.schema) && Intrinsics.areEqual(this.enterFrom, clickButtonParam.enterFrom) && Intrinsics.areEqual(this.marketingChannel, clickButtonParam.marketingChannel) && Intrinsics.areEqual(this.logExtra, clickButtonParam.logExtra) && Intrinsics.areEqual(this.trackAdditions, clickButtonParam.trackAdditions) && Intrinsics.areEqual(this.entranceInfo, clickButtonParam.entranceInfo) && Intrinsics.areEqual(this.discountLabels, clickButtonParam.discountLabels) && Intrinsics.areEqual(this.singleClickParams, clickButtonParam.singleClickParams);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promotionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.promotionSource;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.authorId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secAuthorId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.groupId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shopId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.itemId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.metaParams;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.roomId;
        int iHashCode10 = (((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31) + (this.back2AnchorV3Page ? 1231 : 1237)) * 31;
        String str11 = this.schema;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.enterFrom;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.marketingChannel;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Map<String, String> map = this.logExtra;
        int iHashCode14 = (iHashCode13 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.trackAdditions;
        int iHashCode15 = (((iHashCode14 + (map2 == null ? 0 : map2.hashCode())) * 31) + this.entranceInfo.hashCode()) * 31;
        List<PromotionDiscountLabel> list = this.discountLabels;
        return ((iHashCode15 + (list != null ? list.hashCode() : 0)) * 31) + this.singleClickParams.hashCode();
    }

    public String toString() {
        return "ClickButtonParam(productId=" + this.productId + ", promotionId=" + this.promotionId + ", promotionSource=" + this.promotionSource + ", authorId=" + this.authorId + ", secAuthorId=" + this.secAuthorId + ", groupId=" + this.groupId + ", shopId=" + this.shopId + ", itemId=" + this.itemId + ", metaParams=" + this.metaParams + ", roomId=" + this.roomId + ", back2AnchorV3Page=" + this.back2AnchorV3Page + ", schema=" + this.schema + ", enterFrom=" + this.enterFrom + ", marketingChannel=" + this.marketingChannel + ", logExtra=" + this.logExtra + ", trackAdditions=" + this.trackAdditions + ", entranceInfo=" + this.entranceInfo + ", discountLabels=" + this.discountLabels + ", singleClickParams=" + this.singleClickParams + ')';
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final boolean getBack2AnchorV3Page() {
        return this.back2AnchorV3Page;
    }

    public final List<PromotionDiscountLabel> getDiscountLabels() {
        return this.discountLabels;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final String getMarketingChannel() {
        return this.marketingChannel;
    }

    public final String getMetaParams() {
        return this.metaParams;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getPromotionSource() {
        return this.promotionSource;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final List<SingleClickParam> getSingleClickParams() {
        return this.singleClickParams;
    }

    public final Map<String, String> getTrackAdditions() {
        return this.trackAdditions;
    }

    public ClickButtonParam() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, "", null, CollectionsKt__CollectionsKt.emptyList());
    }

    public final JSONObject asJSONDescription() throws JSONException {
        String strJoinToString$default;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("product_id", this.productId);
        jSONObject.put("promotion_id", this.promotionId);
        jSONObject.put("promotion_source", this.promotionSource);
        jSONObject.put("author_id", this.authorId);
        jSONObject.put("sec_author_id", this.secAuthorId);
        jSONObject.put("group_id", this.groupId);
        jSONObject.put("shop_id", this.shopId);
        jSONObject.put("item_id", this.itemId);
        jSONObject.put("meta_params", this.metaParams);
        jSONObject.put("room_id", this.roomId);
        jSONObject.put("back2_anchor_v3_page", this.back2AnchorV3Page);
        jSONObject.put("schema", this.schema);
        jSONObject.put("enter_from", this.enterFrom);
        jSONObject.put("marketing_channel", this.marketingChannel);
        Map<String, String> map = this.logExtra;
        String strJoinToString$default2 = null;
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry.getKey());
                sb.append(entry.getValue());
                arrayList.add(StringBuilderCache.release(sb));
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObject.put("log_extra", strJoinToString$default);
        Map<String, String> map2 = this.trackAdditions;
        if (map2 != null) {
            ArrayList arrayList2 = new ArrayList(map2.size());
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(entry2.getKey());
                sb2.append(entry2.getValue());
                arrayList2.add(StringBuilderCache.release(sb2));
            }
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        jSONObject.put("track_additions", strJoinToString$default2);
        jSONObject.put("entrance_info", this.entranceInfo);
        return jSONObject;
    }

    public ClickButtonParam(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, String str12, String str13, Map<String, String> map, Map<String, String> map2, String entranceInfo, List<PromotionDiscountLabel> list, List<SingleClickParam> singleClickParams) {
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(singleClickParams, "singleClickParams");
        this.productId = str;
        this.promotionId = str2;
        this.promotionSource = str3;
        this.authorId = str4;
        this.secAuthorId = str5;
        this.groupId = str6;
        this.shopId = str7;
        this.itemId = str8;
        this.metaParams = str9;
        this.roomId = str10;
        this.back2AnchorV3Page = z;
        this.schema = str11;
        this.enterFrom = str12;
        this.marketingChannel = str13;
        this.logExtra = map;
        this.trackAdditions = map2;
        this.entranceInfo = entranceInfo;
        this.discountLabels = list;
        this.singleClickParams = singleClickParams;
    }
}
