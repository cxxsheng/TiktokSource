package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319950CZi {
    public final String LIZ;
    public final String LIZIZ;

    @SerializedName("delKeys")
    public final String LIZJ;

    @SerializedName("rewriteKeys")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319950CZi)) {
            return false;
        }
        C319950CZi c319950CZi = (C319950CZi) obj;
        return Intrinsics.areEqual(this.LIZ, c319950CZi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319950CZi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319950CZi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c319950CZi.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptReplaceSchemaConfig(host=");
        sb.append(this.LIZ);
        sb.append(", condition=");
        sb.append(this.LIZIZ);
        sb.append(", delKeys=");
        sb.append(this.LIZJ);
        sb.append(", rewriteKeys=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C319950CZi(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
