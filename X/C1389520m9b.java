package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389520m9b {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("text_moment")
    public final String LIZIZ;

    @SerializedName("private_account_text")
    public final String LIZJ;

    @SerializedName("short_text")
    public final String LIZLLL;

    @SerializedName("icon_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389520m9b)) {
            return false;
        }
        C1389520m9b c1389520m9b = (C1389520m9b) obj;
        return Intrinsics.areEqual(this.LIZ, c1389520m9b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1389520m9b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1389520m9b.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1389520m9b.LIZLLL) && Intrinsics.areEqual(this.LJ, c1389520m9b.LJ);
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
        sb.append("GeneralStruct(text=");
        sb.append(this.LIZ);
        sb.append(", textMoment=");
        sb.append(this.LIZIZ);
        sb.append(", privateAccountText=");
        sb.append(this.LIZJ);
        sb.append(", shortText=");
        sb.append(this.LIZLLL);
        sb.append(", iconUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1389520m9b() {
        this("", null, "", "", "");
    }

    public C1389520m9b(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
