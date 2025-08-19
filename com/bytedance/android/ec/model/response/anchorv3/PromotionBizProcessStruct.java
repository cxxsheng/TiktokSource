package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PromotionBizProcessStruct implements Serializable {

    @SerializedName("biz_type")
    public final long bizType;

    @SerializedName("entrance")
    public final PromotionEntranceStruct entrance;

    @SerializedName("process_node")
    public final List<ProcessNodeStruct> processNodes;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final PromotionBizProcessStruct copy(List<ProcessNodeStruct> list, String title, long j, PromotionEntranceStruct promotionEntranceStruct) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new PromotionBizProcessStruct(list, title, j, promotionEntranceStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionBizProcessStruct)) {
            return false;
        }
        PromotionBizProcessStruct promotionBizProcessStruct = (PromotionBizProcessStruct) obj;
        return Intrinsics.areEqual(this.processNodes, promotionBizProcessStruct.processNodes) && Intrinsics.areEqual(this.title, promotionBizProcessStruct.title) && this.bizType == promotionBizProcessStruct.bizType && Intrinsics.areEqual(this.entrance, promotionBizProcessStruct.entrance);
    }

    public int hashCode() {
        List<ProcessNodeStruct> list = this.processNodes;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.title.hashCode()) * 31;
        long j = this.bizType;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        PromotionEntranceStruct promotionEntranceStruct = this.entrance;
        return i + (promotionEntranceStruct != null ? promotionEntranceStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionBizProcessStruct(processNodes=");
        sb.append(this.processNodes);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", bizType=");
        sb.append(this.bizType);
        sb.append(", entrance=");
        sb.append(this.entrance);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getBizType() {
        return this.bizType;
    }

    public final PromotionEntranceStruct getEntrance() {
        return this.entrance;
    }

    public final List<ProcessNodeStruct> getProcessNodes() {
        return this.processNodes;
    }

    public final String getTitle() {
        return this.title;
    }

    public PromotionBizProcessStruct(List<ProcessNodeStruct> list, String title, long j, PromotionEntranceStruct promotionEntranceStruct) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.processNodes = list;
        this.title = title;
        this.bizType = j;
        this.entrance = promotionEntranceStruct;
    }
}
