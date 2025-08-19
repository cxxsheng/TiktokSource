package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967670bBC {

    @SerializedName("channel")
    public final String LIZ;

    @SerializedName("bundle")
    public final String LIZIZ;

    @SerializedName("version")
    public final long LIZJ;

    @SerializedName("size")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967670bBC)) {
            return false;
        }
        C967670bBC c967670bBC = (C967670bBC) obj;
        return Intrinsics.areEqual(this.LIZ, c967670bBC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967670bBC.LIZIZ) && this.LIZJ == c967670bBC.LIZJ && this.LIZLLL == c967670bBC.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardTag(channel=");
        sb.append(this.LIZ);
        sb.append(", bundle=");
        sb.append(this.LIZIZ);
        sb.append(", version=");
        sb.append(this.LIZJ);
        sb.append(", size=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C967670bBC(String str, String str2, long j, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = i;
    }
}
