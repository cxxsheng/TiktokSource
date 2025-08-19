package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117760f5H {

    @SerializedName("city")
    public final String LIZ;

    @SerializedName("distinct")
    public final String LIZIZ;

    @SerializedName("street")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1117760f5H)) {
            return false;
        }
        C1117760f5H c1117760f5H = (C1117760f5H) obj;
        return Intrinsics.areEqual(this.LIZ, c1117760f5H.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1117760f5H.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1117760f5H.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Location(city=");
        sb.append(this.LIZ);
        sb.append(", distinct=");
        sb.append(this.LIZIZ);
        sb.append(", street=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1117760f5H() {
        this(null, null, null);
    }

    public C1117760f5H(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
