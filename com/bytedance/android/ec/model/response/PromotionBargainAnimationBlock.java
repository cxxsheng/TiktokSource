package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PromotionBargainAnimationBlock implements Serializable {

    @SerializedName("block_param")
    public final Map<String, String> blockParam;

    @SerializedName("image_list")
    public final List<ECUrlModel> imageList;

    public final PromotionBargainAnimationBlock copy(List<? extends ECUrlModel> list, Map<String, String> map) {
        return new PromotionBargainAnimationBlock(list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionBargainAnimationBlock)) {
            return false;
        }
        PromotionBargainAnimationBlock promotionBargainAnimationBlock = (PromotionBargainAnimationBlock) obj;
        return Intrinsics.areEqual(this.imageList, promotionBargainAnimationBlock.imageList) && Intrinsics.areEqual(this.blockParam, promotionBargainAnimationBlock.blockParam);
    }

    public int hashCode() {
        List<ECUrlModel> list = this.imageList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, String> map = this.blockParam;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionBargainAnimationBlock(imageList=");
        sb.append(this.imageList);
        sb.append(", blockParam=");
        sb.append(this.blockParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getBlockParam() {
        return this.blockParam;
    }

    public final List<ECUrlModel> getImageList() {
        return this.imageList;
    }

    public PromotionBargainAnimationBlock() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PromotionBargainAnimationBlock(List<? extends ECUrlModel> list, Map<String, String> map) {
        this.imageList = list;
        this.blockParam = map;
    }
}
