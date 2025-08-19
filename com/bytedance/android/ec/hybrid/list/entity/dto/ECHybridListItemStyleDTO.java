package com.bytedance.android.ec.hybrid.list.entity.dto;

import X.C589810My0;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ECHybridListItemStyleDTO implements Serializable {
    public static final C589810My0 Companion = new Object() { // from class: X.0My0
    };

    @SerializedName("border_radius")
    public final Double borderRadius;

    @SerializedName("border_radius_list")
    public final List<Float> borderRadiusList;

    @SerializedName("border_radius_list_max_index")
    public final Integer borderRadiusListMaxIndex;

    public final Double getBorderRadius() {
        return this.borderRadius;
    }

    public final List<Float> getBorderRadiusList() {
        return this.borderRadiusList;
    }

    public final Integer getBorderRadiusListMaxIndex() {
        return this.borderRadiusListMaxIndex;
    }
}
