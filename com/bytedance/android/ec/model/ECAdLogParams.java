package com.bytedance.android.ec.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECAdLogParams implements Serializable {
    public final String enableCommonAdTrack;
    public final Integer isFromAd;

    public final ECAdLogParams copy(Integer num, String str) {
        return new ECAdLogParams(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAdLogParams)) {
            return false;
        }
        ECAdLogParams eCAdLogParams = (ECAdLogParams) obj;
        return Intrinsics.areEqual(this.isFromAd, eCAdLogParams.isFromAd) && Intrinsics.areEqual(this.enableCommonAdTrack, eCAdLogParams.enableCommonAdTrack);
    }

    public int hashCode() {
        Integer num = this.isFromAd;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.enableCommonAdTrack;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAdLogParams(isFromAd=");
        sb.append(this.isFromAd);
        sb.append(", enableCommonAdTrack=");
        sb.append(this.enableCommonAdTrack);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnableCommonAdTrack() {
        return this.enableCommonAdTrack;
    }

    public final Integer isFromAd() {
        return this.isFromAd;
    }

    public ECAdLogParams() {
        this(0, null);
    }

    public ECAdLogParams(Integer num, String str) {
        this.isFromAd = num;
        this.enableCommonAdTrack = str;
    }
}
