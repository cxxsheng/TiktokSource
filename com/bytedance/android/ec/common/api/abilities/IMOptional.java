package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class IMOptional {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMOptional)) {
            return false;
        }
        IMOptional iMOptional = (IMOptional) obj;
        return this.LIZ == iMOptional.LIZ && Intrinsics.areEqual(this.LIZIZ, iMOptional.LIZIZ) && Intrinsics.areEqual(this.LIZJ, iMOptional.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMOptional(promotionSource=");
        sb.append(this.LIZ);
        sb.append(", sourcePage=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterMethod() {
        return this.LIZJ;
    }

    public final long getPromotionSource() {
        return this.LIZ;
    }

    public final String getSourcePage() {
        return this.LIZIZ;
    }

    public IMOptional() {
        this(0L, null, null);
    }

    public IMOptional(long j, String str, String str2) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
