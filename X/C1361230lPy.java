package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361230lPy {

    @SerializedName("icon")
    public String LIZ;

    @SerializedName("conversation_id")
    public String LIZIZ;

    @SerializedName("name")
    public String LIZJ;

    @SerializedName("name_suffix")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1361230lPy)) {
            return false;
        }
        C1361230lPy c1361230lPy = (C1361230lPy) obj;
        return Intrinsics.areEqual(this.LIZ, c1361230lPy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1361230lPy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1361230lPy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1361230lPy.LIZLLL);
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
        sb.append("F2fGroupInfo(avatar=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", nameSuffix=");
        sb.append(this.LIZLLL);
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

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1361230lPy() {
        this(null, null, null, null);
    }

    public C1361230lPy(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
