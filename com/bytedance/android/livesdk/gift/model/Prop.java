package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.PropSummary")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class Prop extends FlexModelBase<IProp> implements IProp {

    @SerializedName("banner")
    public BannerInRoom banner;

    @SerializedName("count")
    public int count;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("diamond")
    public long diamond;

    @SerializedName("diamond_icon")
    public ImageModel diamondLabel;

    @SerializedName("expire_description")
    public String expireDescription;

    @SerializedName("gift")
    public Gift gift;

    @IgnoreProtoFieldCheck
    @SerializedName("guide_url")
    public String guideUrl;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("prop_def_id")
    public long id;

    @SerializedName("is_aweme_free_gift")
    public long isAwemeFreeGift;

    @SerializedName("is_displayed_on_panel")
    public boolean isDisplayedOnPanel;

    @SerializedName("label_icon")
    public ImageModel labelIcon;

    @SerializedName("manual")
    public String manual;

    @SerializedName("name")
    public String name;

    @SerializedName("next_expire")
    public long nextExpire;
    public long nowTimeDiff;

    @SerializedName("primary_effect_id")
    public long primaryEffectId;

    @SerializedName("prop_def_sub_type")
    public long propDefSubType;

    @SerializedName("prop_description")
    public String propDescription;

    @SerializedName("prop_def_type")
    public long propType;

    @SerializedName("reddot_tip")
    public boolean reddotTip;

    @SerializedName("ref_id")
    public String refId;

    @SerializedName("scheme_url")
    public String schemeUrl;

    @SerializedName("set_gray")
    public boolean setGray;

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public BannerInRoom getBanner() {
        return this.banner;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public int getCount() {
        return this.count;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public long getDiamond() {
        return this.diamond;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public IImageModel getDiamondLabel() {
        return this.diamondLabel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public IGift getGift() {
        return this.gift;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public IImageModel getIcon() {
        return this.icon;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public long getId() {
        return this.id;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public IImageModel getLabelIcon() {
        return this.labelIcon;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public String getName() {
        return this.name;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public long getNextExpire() {
        return this.nextExpire;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public long getNowTimeDiff() {
        return this.nowTimeDiff;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public long getPrimaryEffectId() {
        return this.primaryEffectId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public long getPropDefSubType() {
        return this.propDefSubType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public long getPropType() {
        return this.propType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public boolean getReddotTip() {
        return this.reddotTip;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public boolean getSetGray() {
        return this.setGray;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public long isAwemeFreeGift() {
        return this.isAwemeFreeGift;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public boolean isDisplayedOnPanel() {
        return this.isDisplayedOnPanel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public String getDescription() {
        String str = this.description;
        if (str != null) {
            return str;
        }
        return "";
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public String getExpiredException() {
        String str = this.expireDescription;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public String getManual() {
        String str = this.manual;
        if (str != null) {
            return str;
        }
        return "";
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public String getPropDescription() {
        String str = this.propDescription;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public String getRefId() {
        String str = this.refId;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public String getSchemeUrl() {
        String str = this.schemeUrl;
        if (str != null) {
            return str;
        }
        return "";
    }

    public Prop() {
        super(IProp.class);
        this.gift = new Gift();
        this.propType = 0L;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public void setCount(int i) {
        this.count = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public void setExpiredException(String str) {
        this.expireDescription = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public void setNowTimeDiff(long j) {
        this.nowTimeDiff = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public void setPropDescription(String str) {
        this.propDescription = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public void setRefId(String str) {
        this.refId = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IProp
    public void setSetGray(boolean z) {
        this.setGray = z;
    }

    public static Prop newInstance(Prop prop) {
        Prop prop2 = new Prop();
        if (prop == null) {
            return prop2;
        }
        prop2.primaryEffectId = prop.primaryEffectId;
        prop2.nextExpire = prop.nextExpire;
        prop2.description = prop.description;
        prop2.id = prop.id;
        prop2.manual = prop.manual;
        prop2.guideUrl = prop.guideUrl;
        prop2.diamond = prop.diamond;
        prop2.reddotTip = prop.reddotTip;
        prop2.icon = prop.icon;
        prop2.count = prop.count;
        prop2.name = prop.name;
        prop2.gift = prop.gift;
        prop2.labelIcon = prop.labelIcon;
        prop2.diamondLabel = prop.diamondLabel;
        prop2.isAwemeFreeGift = prop.isAwemeFreeGift;
        prop2.nowTimeDiff = prop.nowTimeDiff;
        prop2.schemeUrl = prop.schemeUrl;
        prop2.isDisplayedOnPanel = prop.isDisplayedOnPanel;
        prop2.setGray = prop.setGray;
        prop2.propDescription = prop.propDescription;
        prop2.expireDescription = prop.expireDescription;
        prop2.propDefSubType = prop.propDefSubType;
        prop2.propType = prop.propType;
        return prop2;
    }
}
