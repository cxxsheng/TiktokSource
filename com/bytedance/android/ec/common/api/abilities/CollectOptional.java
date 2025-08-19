package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectOptional {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectOptional)) {
            return false;
        }
        CollectOptional collectOptional = (CollectOptional) obj;
        return this.LIZ == collectOptional.LIZ && Intrinsics.areEqual(this.LIZIZ, collectOptional.LIZIZ) && Intrinsics.areEqual(this.LIZJ, collectOptional.LIZJ) && Intrinsics.areEqual(this.LIZLLL, collectOptional.LIZLLL) && Intrinsics.areEqual(this.LJ, collectOptional.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectOptional(promotionSource=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", authorId=");
        sb.append(this.LIZJ);
        sb.append(", metaParam=");
        sb.append(this.LIZLLL);
        sb.append(", secAuthorId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.LIZJ;
    }

    public final String getItemId() {
        return this.LIZIZ;
    }

    public final String getMetaParam() {
        return this.LIZLLL;
    }

    public final long getPromotionSource() {
        return this.LIZ;
    }

    public final String getSecAuthorId() {
        return this.LJ;
    }

    public CollectOptional() {
        this(0L, "0", null, null, null);
    }

    public CollectOptional(long j, String itemId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZ = j;
        this.LIZIZ = itemId;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
