package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kG3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316640kG3 {

    @SerializedName("main_title")
    public final String LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("enter_text")
    public final String LIZJ;

    @SerializedName("exit_text")
    public final String LIZLLL;

    @SerializedName("later_remind_text")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1316640kG3)) {
            return false;
        }
        C1316640kG3 c1316640kG3 = (C1316640kG3) obj;
        return Intrinsics.areEqual(this.LIZ, c1316640kG3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1316640kG3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1316640kG3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1316640kG3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1316640kG3.LJ);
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
        sb.append("MaskStyle(mainTitle=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", enterText=");
        sb.append(this.LIZJ);
        sb.append(", exitText=");
        sb.append(this.LIZLLL);
        sb.append(", laterRemindText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1316640kG3() {
        this(null, null, null, null, null);
    }

    public C1316640kG3(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
