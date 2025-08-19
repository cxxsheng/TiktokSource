package com.bytedance.android.ec.model.live;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECElementAvatar {

    @SerializedName("avatar")
    public final ECUrlModel LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECElementAvatar) && Intrinsics.areEqual(this.LIZ, ((ECElementAvatar) obj).LIZ);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        if (eCUrlModel == null) {
            return 0;
        }
        return eCUrlModel.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECElementAvatar(image=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getImage() {
        return this.LIZ;
    }

    public ECElementAvatar() {
        this(null);
    }

    public ECElementAvatar(ECUrlModel eCUrlModel) {
        this.LIZ = eCUrlModel;
    }
}
