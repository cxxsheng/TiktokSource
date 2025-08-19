package com.bytedance.android.ec.model.pdp.ab;

import android.util.SparseBooleanArray;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class WireframeAbValue implements Serializable {

    @SerializedName("ab_value")
    public final int abValue;

    @SerializedName("category_ids")
    public final List<Integer> categoryIds;

    @SerializedName("frame_image")
    public final int frameImage;
    public final Lazy localCategoryMap$delegate;

    @SerializedName("scene_category")
    public final List<SceneCategoryItem> sceneCategory;

    @SerializedName("scene_ids")
    public final List<Integer> sceneIds;

    public final int getAbValue() {
        return this.abValue;
    }

    public final List<Integer> getCategoryIds() {
        return this.categoryIds;
    }

    public final int getFrameImage() {
        return this.frameImage;
    }

    public final List<SceneCategoryItem> getSceneCategory() {
        return this.sceneCategory;
    }

    public final List<Integer> getSceneIds() {
        return this.sceneIds;
    }

    public WireframeAbValue() {
        this(0, null, null, null, 0);
    }

    public final boolean isCategoryMatched(List<Integer> list) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((SparseBooleanArray) this.localCategoryMap$delegate.getValue()).get(((Number) it.next()).intValue())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public WireframeAbValue(int i, List<SceneCategoryItem> list, List<Integer> list2, List<Integer> list3, int i2) {
        this.abValue = i;
        this.sceneCategory = list;
        this.sceneIds = list2;
        this.categoryIds = list3;
        this.frameImage = i2;
        this.localCategoryMap$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 48));
    }
}
