package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CombinationStruct implements Serializable {

    @SerializedName("combination_id")
    public final String combinationId;

    @SerializedName("image")
    public final ECUrlModel image;

    @SerializedName("image_hot_area")
    public final List<HotArea> imageHotAreas;

    public final CombinationStruct copy(ECUrlModel eCUrlModel, String str, List<HotArea> list) {
        return new CombinationStruct(eCUrlModel, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombinationStruct)) {
            return false;
        }
        CombinationStruct combinationStruct = (CombinationStruct) obj;
        return Intrinsics.areEqual(this.image, combinationStruct.image) && Intrinsics.areEqual(this.combinationId, combinationStruct.combinationId) && Intrinsics.areEqual(this.imageHotAreas, combinationStruct.imageHotAreas);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.image;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.combinationId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<HotArea> list = this.imageHotAreas;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombinationStruct(image=");
        sb.append(this.image);
        sb.append(", combinationId=");
        sb.append(this.combinationId);
        sb.append(", imageHotAreas=");
        sb.append(this.imageHotAreas);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCombinationId() {
        return this.combinationId;
    }

    public final ECUrlModel getImage() {
        return this.image;
    }

    public final List<HotArea> getImageHotAreas() {
        return this.imageHotAreas;
    }

    public CombinationStruct() {
        this(null, null, null);
    }

    public CombinationStruct(ECUrlModel eCUrlModel, String str, List<HotArea> list) {
        this.image = eCUrlModel;
        this.combinationId = str;
        this.imageHotAreas = list;
    }
}
