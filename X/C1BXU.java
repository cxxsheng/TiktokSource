package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.1BXU, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BXU {

    @SerializedName("selected_dark_color")
    public final String LIZ;

    @SerializedName("selected_light_color")
    public final String LIZIZ;

    @SerializedName("unselected_dark_color")
    public final String LIZJ;

    @SerializedName("unselected_light_color")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BXU)) {
            return false;
        }
        C1BXU c1bxu = (C1BXU) obj;
        return Intrinsics.areEqual(this.LIZ, c1bxu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bxu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bxu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1bxu.LIZLLL);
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

    public C1BXU() {
        this(null, null, null, null);
    }

    public final boolean LJFF() {
        if (LJ(this.LIZ) && LJ(this.LIZIZ) && LJ(this.LIZJ) && LJ(this.LIZLLL)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ selected_dark_color: ");
        sb.append(this.LIZ);
        sb.append(" ,selected_light_color: ");
        sb.append(this.LIZIZ);
        sb.append(" ,unselected_dark_color: ");
        sb.append(this.LIZJ);
        sb.append(", unselected_light_color: ");
        sb.append(this.LIZLLL);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public static boolean LJ(String str) {
        if (str != null && str.length() == 9 && new Regex("#[A-Fa-f0-9]+").matches(str)) {
            return true;
        }
        return false;
    }

    public C1BXU(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
