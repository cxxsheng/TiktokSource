package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993030bq6 {

    @SerializedName("scheme")
    public final String LIZ;

    @SerializedName("initData")
    public final String LIZIZ;

    @SerializedName("reuse")
    public boolean LIZJ;

    @SerializedName("isDarkMode")
    public boolean LIZLLL;

    @SerializedName("currentLocationCity")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C993030bq6)) {
            return false;
        }
        C993030bq6 c993030bq6 = (C993030bq6) obj;
        return Intrinsics.areEqual(this.LIZ, c993030bq6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c993030bq6.LIZIZ) && this.LIZJ == c993030bq6.LIZJ && this.LIZLLL == c993030bq6.LIZLLL && Intrinsics.areEqual(this.LJ, c993030bq6.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharkDitoDataModel(scheme=");
        sb.append(this.LIZ);
        sb.append(", initData=");
        sb.append(this.LIZIZ);
        sb.append(", reuse=");
        sb.append(this.LIZJ);
        sb.append(", isDarkMode=");
        sb.append(this.LIZLLL);
        sb.append(", currentLocationCity=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C993030bq6(String str, String str2, boolean z, boolean z2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str3;
    }
}
