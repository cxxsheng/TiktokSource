package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967780bBN {

    @SerializedName("min_version")
    public final long LIZ;

    @SerializedName("channel")
    public final String LIZIZ;

    @SerializedName("bundle")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967780bBN)) {
            return false;
        }
        C967780bBN c967780bBN = (C967780bBN) obj;
        return this.LIZ == c967780bBN.LIZ && Intrinsics.areEqual(this.LIZIZ, c967780bBN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967780bBN.LIZJ);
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
        sb.append("PrefetchRenderNode(minVersion=");
        sb.append(this.LIZ);
        sb.append(", channel=");
        sb.append(this.LIZIZ);
        sb.append(", bundle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public C967780bBN() {
        this(Long.MAX_VALUE, null, null);
    }

    public C967780bBN(long j, String str, String str2) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
