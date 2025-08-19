package com.bytedance.android.ec.model.event;

import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public final class AddShopCartSuccessEvent {
    public final String addCartNextSchema;
    public String cartId;
    public final List<CartNumWithBusinessLine> cartNumWithBusinessLine;
    public final float[] clickViewLoc;
    public final String comboId;
    public final String comboNum;
    public final int count;
    public final String from;
    public boolean isFromPdpActionChain;
    public final Boolean isSchemaOpen;
    public final Integer liveAddCartSourcePage;
    public final String productId;
    public final String promotionId;
    public final Integer sceneType;
    public final String skuImage;
    public final Integer standardAddToastType;
    public final Map<String, Object> supermarketPopExtraParams;

    public final String getAddCartNextSchema() {
        return this.addCartNextSchema;
    }

    public final String getCartId() {
        return this.cartId;
    }

    public final List<CartNumWithBusinessLine> getCartNumWithBusinessLine() {
        return this.cartNumWithBusinessLine;
    }

    public final float[] getClickViewLoc() {
        return this.clickViewLoc;
    }

    public final String getComboId() {
        return this.comboId;
    }

    public final String getComboNum() {
        return this.comboNum;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getFrom() {
        return this.from;
    }

    public final Integer getLiveAddCartSourcePage() {
        return this.liveAddCartSourcePage;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final Integer getSceneType() {
        return this.sceneType;
    }

    public final String getSkuImage() {
        return this.skuImage;
    }

    public final Integer getStandardAddToastType() {
        return this.standardAddToastType;
    }

    public final Map<String, Object> getSupermarketPopExtraParams() {
        return this.supermarketPopExtraParams;
    }

    public final boolean isFromPdpActionChain() {
        return this.isFromPdpActionChain;
    }

    public final Boolean isSchemaOpen() {
        return this.isSchemaOpen;
    }

    public final void setCartId(String str) {
        this.cartId = str;
    }

    public final void setFromPdpActionChain(boolean z) {
        this.isFromPdpActionChain = z;
    }

    public AddShopCartSuccessEvent(int i, String str, Integer num, String str2, List<CartNumWithBusinessLine> list, String str3, String str4, String str5, Map<String, ? extends Object> map, Integer num2, String str6, Boolean bool, float[] fArr, Integer num3, String str7, boolean z, String str8) {
        this.count = i;
        this.skuImage = str;
        this.sceneType = num;
        this.productId = str2;
        this.cartNumWithBusinessLine = list;
        this.comboId = str3;
        this.comboNum = str4;
        this.from = str5;
        this.supermarketPopExtraParams = map;
        this.liveAddCartSourcePage = num2;
        this.promotionId = str6;
        this.isSchemaOpen = bool;
        this.clickViewLoc = fArr;
        this.standardAddToastType = num3;
        this.addCartNextSchema = str7;
        this.isFromPdpActionChain = z;
        this.cartId = str8;
    }
}
