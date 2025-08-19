package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534600Kr9 {

    @SerializedName("formatted_info")
    public final String LIZ;

    @SerializedName("is_filtered")
    public final Boolean LIZIZ;

    @SerializedName("is_editable")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534600Kr9)) {
            return false;
        }
        C534600Kr9 c534600Kr9 = (C534600Kr9) obj;
        return Intrinsics.areEqual(this.LIZ, c534600Kr9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534600Kr9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534600Kr9.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormattedOutput(formattedInfo=");
        sb.append(this.LIZ);
        sb.append(", isFiltered=");
        sb.append(this.LIZIZ);
        sb.append(", isEditable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public C534600Kr9(String str, Boolean bool, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
    }
}
