package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ImageComponent implements Serializable {

    @SerializedName("combination_jump")
    public final CombinationJumpStruct combinationJump;

    @SerializedName("combination_struct")
    public final CombinationStruct combinationStruct;

    public final ImageComponent copy(CombinationStruct combinationStruct, CombinationJumpStruct combinationJumpStruct) {
        return new ImageComponent(combinationStruct, combinationJumpStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageComponent)) {
            return false;
        }
        ImageComponent imageComponent = (ImageComponent) obj;
        return Intrinsics.areEqual(this.combinationStruct, imageComponent.combinationStruct) && Intrinsics.areEqual(this.combinationJump, imageComponent.combinationJump);
    }

    public int hashCode() {
        CombinationStruct combinationStruct = this.combinationStruct;
        int iHashCode = (combinationStruct == null ? 0 : combinationStruct.hashCode()) * 31;
        CombinationJumpStruct combinationJumpStruct = this.combinationJump;
        return iHashCode + (combinationJumpStruct != null ? combinationJumpStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageComponent(combinationStruct=");
        sb.append(this.combinationStruct);
        sb.append(", combinationJump=");
        sb.append(this.combinationJump);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CombinationJumpStruct getCombinationJump() {
        return this.combinationJump;
    }

    public final CombinationStruct getCombinationStruct() {
        return this.combinationStruct;
    }

    public ImageComponent() {
        this(null, null);
    }

    public ImageComponent(CombinationStruct combinationStruct, CombinationJumpStruct combinationJumpStruct) {
        this.combinationStruct = combinationStruct;
        this.combinationJump = combinationJumpStruct;
    }
}
