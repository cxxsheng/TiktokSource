package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bU2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979350bU2 {

    @SerializedName("data_key")
    public String LIZ;

    @SerializedName("data_value")
    public String LIZIZ;

    @SerializedName("data_source")
    public String LIZJ;

    @SerializedName("data_type")
    public String LIZLLL;

    @SerializedName("realtime_data_key")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C979350bU2)) {
            return false;
        }
        C979350bU2 c979350bU2 = (C979350bU2) obj;
        return Intrinsics.areEqual(this.LIZ, c979350bU2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c979350bU2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c979350bU2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c979350bU2.LIZLLL) && Intrinsics.areEqual(this.LJ, c979350bU2.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskDataConfigParams(data_key=");
        sb.append(this.LIZ);
        sb.append(", data_value=");
        sb.append(this.LIZIZ);
        sb.append(", data_source=");
        sb.append(this.LIZJ);
        sb.append(", data_type=");
        sb.append(this.LIZLLL);
        sb.append(", realtime_data_key=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C979350bU2() {
        this(null, null, null, null, null);
    }

    public C979350bU2(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
