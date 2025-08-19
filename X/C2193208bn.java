package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2193208bn {

    @SerializedName("startIndex")
    public final int LIZ;

    @SerializedName("tabKey")
    public final String LIZIZ;

    @SerializedName("tabName")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2193208bn)) {
            return false;
        }
        C2193208bn c2193208bn = (C2193208bn) obj;
        return this.LIZ == c2193208bn.LIZ && Intrinsics.areEqual(this.LIZIZ, c2193208bn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2193208bn.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleTabVO(startIndex=");
        sb.append(this.LIZ);
        sb.append(", tabKey=");
        sb.append(this.LIZIZ);
        sb.append(", tabName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C2193208bn() {
        this(0, null, null);
    }

    public C2193208bn(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
