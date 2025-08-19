package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785240UkR {

    @SerializedName("module")
    public final String LIZ;

    @SerializedName("api_params")
    public final String LIZIZ;

    @SerializedName("data")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C785240UkR)) {
            return false;
        }
        C785240UkR c785240UkR = (C785240UkR) obj;
        return Intrinsics.areEqual(this.LIZ, c785240UkR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c785240UkR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c785240UkR.LIZJ);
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
        sb.append("NearbyC2AsyncUpdateModule(module=");
        sb.append(this.LIZ);
        sb.append(", apiParams=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C785240UkR() {
        this(null, null, null);
    }

    public C785240UkR(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
