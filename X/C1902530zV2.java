package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zV2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902530zV2 {

    @SerializedName("element_type")
    public final int LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("text_color")
    public final String LIZJ;

    @SerializedName("avatar_url")
    public final String LIZLLL;

    @SerializedName("blank_width")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1902530zV2)) {
            return false;
        }
        C1902530zV2 c1902530zV2 = (C1902530zV2) obj;
        return this.LIZ == c1902530zV2.LIZ && Intrinsics.areEqual(this.LIZIZ, c1902530zV2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1902530zV2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1902530zV2.LIZLLL) && this.LJ == c1902530zV2.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractionElement(elementType=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(", avatarURL=");
        sb.append(this.LIZLLL);
        sb.append(", blankWidth=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1902530zV2() {
        this(0, null, null, null, 1);
    }

    public C1902530zV2(int i, String str, String str2, String str3, int i2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i2;
    }
}
