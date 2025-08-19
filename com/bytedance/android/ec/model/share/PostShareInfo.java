package com.bytedance.android.ec.model.share;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PostShareInfo {
    public final Long LIZ = null;
    public final String LIZIZ = null;
    public final String LIZJ = null;
    public final String LIZLLL = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostShareInfo)) {
            return false;
        }
        PostShareInfo postShareInfo = (PostShareInfo) obj;
        return Intrinsics.areEqual(this.LIZ, postShareInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, postShareInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, postShareInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, postShareInfo.LIZLLL);
    }

    public int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostShareInfo(productId=");
        sb.append(this.LIZ);
        sb.append(", price=");
        sb.append(this.LIZIZ);
        sb.append(", sales=");
        sb.append(this.LIZJ);
        sb.append(", productTitle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPrice() {
        return this.LIZIZ;
    }

    public final Long getProductId() {
        return this.LIZ;
    }

    public final String getProductTitle() {
        return this.LIZLLL;
    }

    public final String getSales() {
        return this.LIZJ;
    }
}
