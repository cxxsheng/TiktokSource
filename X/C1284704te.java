package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1284704te {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("action")
    public final Integer LIZIZ;

    @SerializedName("close_days")
    public final Integer LIZJ;

    @SerializedName("toast")
    public final String LIZLLL;

    @SerializedName("is_selected_by_default")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1284704te)) {
            return false;
        }
        C1284704te c1284704te = (C1284704te) obj;
        return Intrinsics.areEqual(this.LIZ, c1284704te.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1284704te.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1284704te.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1284704te.LIZLLL) && Intrinsics.areEqual(this.LJ, c1284704te.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Options(text=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", closeDays=");
        sb.append(this.LIZJ);
        sb.append(", toast=");
        sb.append(this.LIZLLL);
        sb.append(", isSelectedByDefault=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LJ;
    }

    public C1284704te() {
        this(null, null, null, null, Boolean.FALSE);
    }

    public C1284704te(String str, Integer num, Integer num2, String str2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = str2;
        this.LJ = bool;
    }
}
