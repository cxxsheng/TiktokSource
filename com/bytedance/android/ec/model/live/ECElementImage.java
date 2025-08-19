package com.bytedance.android.ec.model.live;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECElementImage {

    @SerializedName("image")
    public final ECUrlModel LIZ;

    @SerializedName("radius")
    public final int LIZIZ;

    @SerializedName("bubble")
    public final ECElementBubble LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECElementImage)) {
            return false;
        }
        ECElementImage eCElementImage = (ECElementImage) obj;
        return Intrinsics.areEqual(this.LIZ, eCElementImage.LIZ) && this.LIZIZ == eCElementImage.LIZIZ && Intrinsics.areEqual(this.LIZJ, eCElementImage.LIZJ);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (((eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31) + this.LIZIZ) * 31;
        ECElementBubble eCElementBubble = this.LIZJ;
        return iHashCode + (eCElementBubble != null ? eCElementBubble.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECElementImage(image=");
        sb.append(this.LIZ);
        sb.append(", radius=");
        sb.append(this.LIZIZ);
        sb.append(", bubble=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECElementBubble getBubble() {
        return this.LIZJ;
    }

    public final ECUrlModel getImage() {
        return this.LIZ;
    }

    public final int getRadius() {
        return this.LIZIZ;
    }

    public ECElementImage() {
        this(null, 0, null);
    }

    public ECElementImage(ECUrlModel eCUrlModel, int i, ECElementBubble eCElementBubble) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = i;
        this.LIZJ = eCElementBubble;
    }
}
