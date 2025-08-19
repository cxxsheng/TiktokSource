package com.bytedance.android.ec.model.playback;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ReplayCards implements Serializable {

    @SerializedName("product_replay_cards")
    public final List<ReplayCard> productReplayCards;

    @SerializedName("product_replay_cnt")
    public final int productReplayCnt;

    @SerializedName("products")
    public final List<ProductIndex> productsWithIndex;

    public final List<ReplayCard> getProductReplayCards() {
        return this.productReplayCards;
    }

    public final int getProductReplayCnt() {
        return this.productReplayCnt;
    }

    public final List<ProductIndex> getProductsWithIndex() {
        return this.productsWithIndex;
    }
}
