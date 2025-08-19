package com.bytedance.android.live.browser.jsbridge.base;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes8.dex */
public final class GiftMessageBoardLinkmicParamModel implements IParamModel {

    @SerializedName("userId")
    public String LIZ;

    @SerializedName("secUserId")
    public String LIZIZ;

    @SerializedName("isActive")
    public Boolean LIZJ;

    @SerializedName("isSubscriber")
    public Boolean LIZLLL;

    @SerializedName("inRoom")
    public Boolean LJ;

    @SerializedName("messageBoardId")
    public String LJFF;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LJI;

    @SerializedName("giftId")
    public String LJII;

    @SerializedName("giftMoney")
    public Integer LJIIIIZZ;

    public final String getContent() {
        return this.LJI;
    }

    public final String getGiftId() {
        return this.LJII;
    }

    public final Integer getGiftMoney() {
        return this.LJIIIIZZ;
    }

    public final Boolean getInRoom() {
        return this.LJ;
    }

    public final String getMessageBoardId() {
        return this.LJFF;
    }

    public final String getSecUserId() {
        return this.LIZIZ;
    }

    public final String getUserId() {
        return this.LIZ;
    }

    public final Boolean isActive() {
        return this.LIZJ;
    }

    public final Boolean isSubscriber() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
