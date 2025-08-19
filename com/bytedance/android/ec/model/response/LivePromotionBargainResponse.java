package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LivePromotionBargainResponse extends ECApiData implements Serializable {

    @SerializedName("bargain_success")
    public final InstantBargainSuccess bargainSuccess;

    public final LivePromotionBargainResponse copy(InstantBargainSuccess instantBargainSuccess) {
        return new LivePromotionBargainResponse(instantBargainSuccess);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LivePromotionBargainResponse) && Intrinsics.areEqual(this.bargainSuccess, ((LivePromotionBargainResponse) obj).bargainSuccess);
    }

    public int hashCode() {
        InstantBargainSuccess instantBargainSuccess = this.bargainSuccess;
        if (instantBargainSuccess == null) {
            return 0;
        }
        return instantBargainSuccess.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePromotionBargainResponse(bargainSuccess=");
        sb.append(this.bargainSuccess);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InstantBargainSuccess getBargainSuccess() {
        return this.bargainSuccess;
    }

    public LivePromotionBargainResponse() {
        this(null);
    }

    public LivePromotionBargainResponse(InstantBargainSuccess instantBargainSuccess) {
        this.bargainSuccess = instantBargainSuccess;
    }
}
