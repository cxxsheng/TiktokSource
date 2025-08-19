package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1983007iz {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("top_unselected_title_gray")
    public final Integer LIZIZ;

    @SerializedName("bottom_unselected_title_gray")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1983007iz)) {
            return false;
        }
        C1983007iz c1983007iz = (C1983007iz) obj;
        return this.LIZ == c1983007iz.LIZ && Intrinsics.areEqual(this.LIZIZ, c1983007iz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1983007iz.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopUnselectedTitleGray(enable=");
        sb.append(this.LIZ);
        sb.append(", topUnselectedTitleGray=");
        sb.append(this.LIZIZ);
        sb.append(", bottomUnselectedTitleGray=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C1983007iz() {
        this(false, null, null);
    }

    public C1983007iz(boolean z, Integer num, Integer num2) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
