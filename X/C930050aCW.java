package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930050aCW {

    @SerializedName("storeId")
    public long LIZ;

    @SerializedName("shopId")
    public long LIZIZ;

    @SerializedName("address")
    public C930010aCS LIZJ;

    @SerializedName("itemID")
    public long LIZLLL;

    @SerializedName("authorID")
    public long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C930050aCW)) {
            return false;
        }
        C930050aCW c930050aCW = (C930050aCW) obj;
        return this.LIZ == c930050aCW.LIZ && this.LIZIZ == c930050aCW.LIZIZ && Intrinsics.areEqual(this.LIZJ, c930050aCW.LIZJ) && this.LIZLLL == c930050aCW.LIZLLL && this.LJ == c930050aCW.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        C930010aCS c930010aCS = this.LIZJ;
        int iHashCode = c930010aCS == null ? 0 : c930010aCS.hashCode();
        long j3 = this.LIZLLL;
        long j4 = this.LJ;
        return ((((i2 + iHashCode) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreQuery(storeId=");
        sb.append(this.LIZ);
        sb.append(", shopId=");
        sb.append(this.LIZIZ);
        sb.append(", address=");
        sb.append(this.LIZJ);
        sb.append(", itemId=");
        sb.append(this.LIZLLL);
        sb.append(", authorId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C930050aCW() {
        this(0L, 0L, null, 0L, 0L);
    }

    public C930050aCW(long j, long j2, C930010aCS c930010aCS, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = c930010aCS;
        this.LIZLLL = j3;
        this.LJ = j4;
    }
}
