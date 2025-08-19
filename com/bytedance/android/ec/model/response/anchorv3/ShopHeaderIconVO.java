package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopHeaderIconVO {
    public static final Companion Companion = new Companion();
    public ECUrlModel iconUrl;
    public String type;

    public final ECUrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getType() {
        return this.type;
    }

    public final void setIconUrl(ECUrlModel eCUrlModel) {
        this.iconUrl = eCUrlModel;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public static final class Companion {
        public final ShopHeaderIconVO transFormShopHeaderIconDTO(ShopHeaderIconDTO dto) {
            Intrinsics.checkNotNullParameter(dto, "dto");
            ShopHeaderIconVO shopHeaderIconVO = new ShopHeaderIconVO();
            shopHeaderIconVO.setType(dto.getType());
            shopHeaderIconVO.setIconUrl(dto.getIconUrl());
            return shopHeaderIconVO;
        }
    }
}
