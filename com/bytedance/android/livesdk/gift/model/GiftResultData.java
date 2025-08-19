package com.bytedance.android.livesdk.gift.model;

import X.C0AYD;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes39.dex */
public class GiftResultData extends FlexModelBase<IGiftResultData> implements IGiftResultData {

    @SerializedName("asset_effect_mix_info")
    public AssetEffectMixInfo assetEffectMixInfo;

    @SerializedName("buff_level")
    public int buffLevel;

    @SerializedName("combo_count")
    public long comboCount;

    @SerializedName("describe")
    public String describe;

    @SerializedName("display_text")
    public IText displayText;

    @SerializedName("gift_banner")
    public C0AYD giftBanner;

    @SerializedName("gift_extra")
    public IGiftExtraWrapper giftExtra;

    @SerializedName("gift_id")
    public long giftId;

    @SerializedName("gift_tip")
    public IGiftTip giftTip;

    @SerializedName("tray_info")
    public GiftTrayInfo giftTrayInfo;

    @SerializedName("group_count")
    public long groupCount;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("origin_gift_id")
    public long originGiftId;

    @SerializedName("repeat_count")
    public long repeatCount;

    @SerializedName("top_bar_text")
    public String topBarText;

    @SerializedName("tray_display_text")
    public IText trayDisplayText;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public AssetEffectMixInfo getAssetEffectMixInfo() {
        return this.assetEffectMixInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public int getBuffLevel() {
        return this.buffLevel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public long getComboCount() {
        return this.comboCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public String getDescribe() {
        return this.describe;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public IText getDisplayText() {
        return this.displayText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public C0AYD getGiftBanner() {
        return this.giftBanner;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public IGiftExtraWrapper getGiftExtra() {
        return this.giftExtra;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public long getGiftId() {
        return this.giftId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public IGiftTip getGiftTip() {
        return this.giftTip;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public GiftTrayInfo getGiftTrayInfo() {
        return this.giftTrayInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public long getGroupCount() {
        return this.groupCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public long getMsgId() {
        return this.msgId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public long getOriginGiftId() {
        return this.originGiftId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public long getRepeatCount() {
        return this.repeatCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public String getTopBarText() {
        return this.topBarText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftResultData
    public IText getTrayDisplayText() {
        return this.trayDisplayText;
    }

    public GiftResultData() {
        super(IGiftResultData.class);
    }
}
