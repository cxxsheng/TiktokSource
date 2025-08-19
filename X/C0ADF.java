package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADF {

    @SerializedName("prefix_text")
    public final String LIZ;

    @SerializedName("expire_time")
    public final long LIZIZ;

    @SerializedName("suffix_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADF)) {
            return false;
        }
        C0ADF c0adf = (C0ADF) obj;
        return Intrinsics.areEqual(this.LIZ, c0adf.LIZ) && this.LIZIZ == c0adf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0adf.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CountDownInfo(prefixText=");
        sb.append(this.LIZ);
        sb.append(", expireTime=");
        sb.append(this.LIZIZ);
        sb.append(", suffixText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ADF() {
        this(null, -1L, null);
    }

    public C0ADF(String str, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
    }
}
