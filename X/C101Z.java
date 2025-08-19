package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101Z, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C101Z {

    @SerializedName("data")
    public final String LIZ;

    @SerializedName("data_type")
    public final String LIZIZ;

    @SerializedName("verification_result")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C101Z)) {
            return false;
        }
        C101Z c101z = (C101Z) obj;
        return Intrinsics.areEqual(this.LIZ, c101z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c101z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c101z.LIZJ);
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
        sb.append("ServerTranscodeResponse(data=");
        sb.append(this.LIZ);
        sb.append(", dataType=");
        sb.append(this.LIZIZ);
        sb.append(", verificationResult=");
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

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C101Z() {
        this(null, null, null);
    }

    public C101Z(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
