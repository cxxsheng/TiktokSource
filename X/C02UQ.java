package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02UQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02UQ {

    @SerializedName("to")
    public final String LIZ;

    @SerializedName("from")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02UQ)) {
            return false;
        }
        C02UQ c02uq = (C02UQ) obj;
        return Intrinsics.areEqual(this.LIZ, c02uq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02uq.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UltimateUpdateParams(to=");
        sb.append(this.LIZ);
        sb.append(", from=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C02UQ(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
