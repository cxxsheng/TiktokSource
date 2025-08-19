package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2175108Xi {

    @SerializedName("desc")
    public final String LIZ;

    @SerializedName("module_type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2175108Xi)) {
            return false;
        }
        C2175108Xi c2175108Xi = (C2175108Xi) obj;
        return Intrinsics.areEqual(this.LIZ, c2175108Xi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2175108Xi.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcJumpPoiRateData(desc=");
        sb.append(this.LIZ);
        sb.append(", moduleType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C2175108Xi() {
        this(null, null);
    }

    public C2175108Xi(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
