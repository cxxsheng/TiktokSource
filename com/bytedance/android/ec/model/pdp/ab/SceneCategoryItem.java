package com.bytedance.android.ec.model.pdp.ab;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class SceneCategoryItem implements Serializable {

    @SerializedName("category_ids")
    public final List<Integer> categoryIds;

    @SerializedName("scene_ids")
    public final List<Integer> sceneIds;

    public final List<Integer> getCategoryIds() {
        return this.categoryIds;
    }

    public final List<Integer> getSceneIds() {
        return this.sceneIds;
    }

    public SceneCategoryItem() {
        this(null, null);
    }

    public SceneCategoryItem(List<Integer> list, List<Integer> list2) {
        this.sceneIds = list;
        this.categoryIds = list2;
    }

    public final boolean isMatched(Integer num, List<Integer> list) {
        List<Integer> list2;
        List<Integer> list3;
        if (num != null && list != null && (!list.isEmpty()) && (list2 = this.categoryIds) != null && (!list2.isEmpty()) && (list3 = this.sceneIds) != null && list3.contains(num)) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                Iterator<T> it2 = this.categoryIds.iterator();
                while (it2.hasNext()) {
                    if (iIntValue == ((Number) it2.next()).intValue()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
