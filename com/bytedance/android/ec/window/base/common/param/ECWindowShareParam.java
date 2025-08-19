package com.bytedance.android.ec.window.base.common.param;

import com.bytedance.android.ec.model.ECUrlModel;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECWindowShareParam implements Serializable {
    public ECUrlModel avatarMedium;
    public String nickName;
    public ECUrlModel shopLogo;
    public String shopName;

    public final ECUrlModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final ECUrlModel getShopLogo() {
        return this.shopLogo;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final void setAvatarMedium(ECUrlModel eCUrlModel) {
        this.avatarMedium = eCUrlModel;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setShopLogo(ECUrlModel eCUrlModel) {
        this.shopLogo = eCUrlModel;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }
}
