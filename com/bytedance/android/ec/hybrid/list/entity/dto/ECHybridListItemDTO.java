package com.bytedance.android.ec.hybrid.list.entity.dto;

import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.ModelTransformer;
import com.bytedance.android.ec.hybrid.list.entity.ECItemOperationType;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECHybridListItemDTO implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("actions")
    public List<ECHybridListItemAction> actions;

    @SerializedName("auto_play")
    public final int autoPlay;

    @SerializedName("auto_play_duration")
    public final Integer autoPlayDuration;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final ECNAMallCardExtra extra;

    @SerializedName("insert_card_auto_play")
    public final boolean insertCardAutoPlay;

    @SerializedName("insert_orientation")
    public final String insertOrientation;

    @SerializedName("insert_original_position")
    public final Integer insertOriginalPosition;

    @SerializedName("insert_position")
    public final Integer insertPosition;

    @SerializedName("item_data")
    public String itemData;

    @SerializedName("item_data_encode")
    public final JsonElement itemDataDecode;

    @SerializedName("item_digest")
    public final ECItemCardDigest itemDigest;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("item_lynx_card_extra_data")
    public final ECItemLynxCardExtraData itemLynxCardExtraData;

    @SerializedName("item_style")
    public final ECHybridListItemStyleDTO itemStyle;

    @SerializedName("item_type")
    public Integer itemType;

    @SerializedName("item_operation_paths")
    public List<String> operationPaths;

    @SerializedName("item_operation_type")
    public ECItemOperationType operationType;
    public Integer originItemType;
    public String recommendInfoFromChunked;

    @SerializedName("span_size")
    public Integer spanSize;

    @SerializedName("ssr_config")
    public final SSRConfig ssrConfig;

    @SerializedName("track_data")
    public ECTrackDataDTO trackData;

    public final List<ECHybridListItemAction> getActions() {
        return this.actions;
    }

    public final int getAutoPlay() {
        return this.autoPlay;
    }

    public final Integer getAutoPlayDuration() {
        return this.autoPlayDuration;
    }

    public final ECNAMallCardExtra getExtra() {
        return this.extra;
    }

    public final boolean getInsertCardAutoPlay() {
        return this.insertCardAutoPlay;
    }

    public final String getInsertOrientation() {
        return this.insertOrientation;
    }

    public final Integer getInsertOriginalPosition() {
        return this.insertOriginalPosition;
    }

    public final Integer getInsertPosition() {
        return this.insertPosition;
    }

    public final String getItemData() {
        return this.itemData;
    }

    public final JsonElement getItemDataDecode() {
        return this.itemDataDecode;
    }

    public final ECItemCardDigest getItemDigest() {
        return this.itemDigest;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final ECItemLynxCardExtraData getItemLynxCardExtraData() {
        return this.itemLynxCardExtraData;
    }

    public final ECHybridListItemStyleDTO getItemStyle() {
        return this.itemStyle;
    }

    public final Integer getItemType() {
        return this.itemType;
    }

    public final List<String> getOperationPaths() {
        return this.operationPaths;
    }

    public final ECItemOperationType getOperationType() {
        return this.operationType;
    }

    public final Integer getOriginItemType() {
        return this.originItemType;
    }

    public final String getRecommendInfoFromChunked() {
        return this.recommendInfoFromChunked;
    }

    public final Integer getSpanSize() {
        return this.spanSize;
    }

    public final SSRConfig getSsrConfig() {
        return this.ssrConfig;
    }

    public final ECTrackDataDTO getTrackData() {
        return this.trackData;
    }

    public final void setActions(List<ECHybridListItemAction> list) {
        this.actions = list;
    }

    public final void setItemData(String str) {
        this.itemData = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setItemType(Integer num) {
        this.itemType = num;
    }

    public final void setOperationPaths(List<String> list) {
        this.operationPaths = list;
    }

    public final void setOperationType(ECItemOperationType eCItemOperationType) {
        this.operationType = eCItemOperationType;
    }

    public final void setOriginItemType(Integer num) {
        this.originItemType = num;
    }

    public final void setRecommendInfoFromChunked(String str) {
        this.recommendInfoFromChunked = str;
    }

    public final void setSpanSize(Integer num) {
        this.spanSize = num;
    }

    public final void setTrackData(ECTrackDataDTO eCTrackDataDTO) {
        this.trackData = eCTrackDataDTO;
    }

    public static final class Companion {
        public static Object LIZ(Integer num, String str) {
            Object objModelTransform;
            if (num == null || str == null) {
                return null;
            }
            ECHybridListEngine.Companion companion = ECHybridListEngine.Companion;
            int iIntValue = num.intValue();
            companion.getClass();
            ModelTransformer modelTransformer = ECHybridListEngine.LJIJJLI.get(Integer.valueOf(iIntValue));
            if (modelTransformer != null && (objModelTransform = modelTransformer.modelTransform(str)) != null) {
                return objModelTransform;
            }
            return str;
        }

        /* JADX WARN: Removed duplicated region for block: B:112:0x0251  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x0268  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x028c  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01d8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO LIZIZ(com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO r11, java.lang.String r12, boolean r13, X.C589820My1 r14) {
            /*
                Method dump skipped, instructions count: 684
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO.Companion.LIZIZ(com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO, java.lang.String, boolean, X.0My1):com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO");
        }
    }
}
