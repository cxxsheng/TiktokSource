package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408310Fsw {

    @SerializedName("item_id")
    public final String LIZ;

    @SerializedName("item_type")
    public final int LIZIZ;

    @SerializedName("extra_info")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408310Fsw)) {
            return false;
        }
        C408310Fsw c408310Fsw = (C408310Fsw) obj;
        return Intrinsics.areEqual(this.LIZ, c408310Fsw.LIZ) && this.LIZIZ == c408310Fsw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c408310Fsw.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CachedFollowFeed(itemId=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", extraInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C408310Fsw() {
        this(null, -1, null);
    }

    public C408310Fsw(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
