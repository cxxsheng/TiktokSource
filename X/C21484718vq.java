package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21484718vq {

    @SerializedName("id")
    public final long LIZ;

    @SerializedName("owner_id")
    public final long LIZIZ;

    @SerializedName("enter_from_merge")
    public final String LIZJ;

    @SerializedName("enter_method")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21484718vq)) {
            return false;
        }
        C21484718vq c21484718vq = (C21484718vq) obj;
        return this.LIZ == c21484718vq.LIZ && this.LIZIZ == c21484718vq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21484718vq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21484718vq.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoom(id=");
        sb.append(this.LIZ);
        sb.append(", ownerId=");
        sb.append(this.LIZIZ);
        sb.append(", enterFromMerge=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C21484718vq() {
        this(0L, 0L, "ad_link_goldtask", "ad_incentive");
    }

    public final boolean LJ() {
        if (this.LIZ > 0) {
            return true;
        }
        return false;
    }

    public C21484718vq(long j, long j2, String str, String str2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
