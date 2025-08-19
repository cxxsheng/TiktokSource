package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806950VeM {

    @SerializedName("dialog_title")
    public final String LIZ;

    @SerializedName("dialog_content")
    public final String LIZIZ;

    @SerializedName("l_button_dialog")
    public final String LIZJ;

    @SerializedName("r_button_dialog")
    public final String LIZLLL;

    @SerializedName("button_dialog")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C806950VeM)) {
            return false;
        }
        C806950VeM c806950VeM = (C806950VeM) obj;
        return Intrinsics.areEqual(this.LIZ, c806950VeM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c806950VeM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c806950VeM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c806950VeM.LIZLLL) && Intrinsics.areEqual(this.LJ, c806950VeM.LJ);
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
        sb.append("LoginDialogText(title=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", leftButton=");
        sb.append(this.LIZJ);
        sb.append(", rightButton=");
        sb.append(this.LIZLLL);
        sb.append(", mainButton=");
        sb.append(this.LJ);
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
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C806950VeM() {
        this(null, null, null, null, null);
    }

    public C806950VeM(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
