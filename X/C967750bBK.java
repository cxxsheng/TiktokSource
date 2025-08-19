package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967750bBK {

    @SerializedName("pre_request")
    public final C8211032o LIZ;

    @SerializedName("channel")
    public final String LIZIZ;

    @SerializedName("bundle")
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967750bBK)) {
            return false;
        }
        C967750bBK c967750bBK = (C967750bBK) obj;
        return Intrinsics.areEqual(this.LIZ, c967750bBK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967750bBK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967750bBK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c967750bBK.LIZLLL);
    }

    public final int hashCode() {
        C8211032o c8211032o = this.LIZ;
        int iHashCode = (c8211032o == null ? 0 : c8211032o.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImPetElfFireEachData(preRequest=");
        sb.append(this.LIZ);
        sb.append(", channel=");
        sb.append(this.LIZIZ);
        sb.append(", bundle=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public C967750bBK() {
        this(null, null, null, null);
    }

    public C967750bBK(C8211032o c8211032o, String str, String str2, String str3) {
        this.LIZ = c8211032o;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
