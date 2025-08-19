package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b41, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963220b41 {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963220b41)) {
            return false;
        }
        C963220b41 c963220b41 = (C963220b41) obj;
        return Intrinsics.areEqual(this.LIZ, c963220b41.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963220b41.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PCConfigInfo(text=");
        sb.append(this.LIZ);
        sb.append(", schema=");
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

    public C963220b41() {
        this(null, null);
    }

    public C963220b41(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
