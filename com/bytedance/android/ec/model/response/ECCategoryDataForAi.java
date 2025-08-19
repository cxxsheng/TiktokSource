package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECCategoryDataForAi implements Serializable {

    @SerializedName("category_ids")
    public final List<Long> categoryIds;

    @SerializedName("leaf_category")
    public final String leafCategory;

    public final ECCategoryDataForAi copy(String str, List<Long> list) {
        return new ECCategoryDataForAi(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECCategoryDataForAi)) {
            return false;
        }
        ECCategoryDataForAi eCCategoryDataForAi = (ECCategoryDataForAi) obj;
        return Intrinsics.areEqual(this.leafCategory, eCCategoryDataForAi.leafCategory) && Intrinsics.areEqual(this.categoryIds, eCCategoryDataForAi.categoryIds);
    }

    public int hashCode() {
        String str = this.leafCategory;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Long> list = this.categoryIds;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCategoryDataForAi(leafCategory=");
        sb.append(this.leafCategory);
        sb.append(", categoryIds=");
        sb.append(this.categoryIds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> getCategoryIds() {
        return this.categoryIds;
    }

    public final String getLeafCategory() {
        return this.leafCategory;
    }

    public ECCategoryDataForAi() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public ECCategoryDataForAi(String str, List<Long> list) {
        this.leafCategory = str;
        this.categoryIds = list;
    }
}
