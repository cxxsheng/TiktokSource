package com.bytedance.android.ec.model.live;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ECPromotionListTopData extends ECApiData implements Serializable {

    @SerializedName("interaction")
    public final List<ECPromotionInterationData> interactionV1;

    @SerializedName("list_top_interaction")
    public final List<ECPromotionInterationData> interactionV2;

    public final ECPromotionListTopData copy(List<ECPromotionInterationData> list, List<ECPromotionInterationData> list2) {
        return new ECPromotionListTopData(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPromotionListTopData)) {
            return false;
        }
        ECPromotionListTopData eCPromotionListTopData = (ECPromotionListTopData) obj;
        return Intrinsics.areEqual(this.interactionV1, eCPromotionListTopData.interactionV1) && Intrinsics.areEqual(this.interactionV2, eCPromotionListTopData.interactionV2);
    }

    public int hashCode() {
        List<ECPromotionInterationData> list = this.interactionV1;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ECPromotionInterationData> list2 = this.interactionV2;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPromotionListTopData(interactionV1=");
        sb.append(this.interactionV1);
        sb.append(", interactionV2=");
        sb.append(this.interactionV2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECPromotionInterationData> getInteractionV1() {
        return this.interactionV1;
    }

    public final List<ECPromotionInterationData> getInteractionV2() {
        return this.interactionV2;
    }

    public ECPromotionListTopData() {
        this(null, null);
    }

    public final List<ECPromotionInterationData> getInteractionData(boolean z) {
        if (z) {
            return this.interactionV2;
        }
        return this.interactionV1;
    }

    public ECPromotionListTopData(List<ECPromotionInterationData> list, List<ECPromotionInterationData> list2) {
        this.interactionV1 = list;
        this.interactionV2 = list2;
    }
}
