package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324200CgZ {

    @SerializedName("left_margin")
    public final Float LIZ;

    @SerializedName("right_margin")
    public final Float LIZIZ;

    @SerializedName("top_margin")
    public final Float LIZJ;

    @SerializedName("bottom_margin")
    public final Float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C324200CgZ)) {
            return false;
        }
        C324200CgZ c324200CgZ = (C324200CgZ) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c324200CgZ.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c324200CgZ.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c324200CgZ.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c324200CgZ.LIZLLL);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LIZLLL;
        return iHashCode3 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarginStyle(leftMargin=");
        sb.append(this.LIZ);
        sb.append(", rightMargin=");
        sb.append(this.LIZIZ);
        sb.append(", topMargin=");
        sb.append(this.LIZJ);
        sb.append(", bottomMargin=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZLLL;
    }

    public final Float LIZIZ() {
        return this.LIZ;
    }

    public final Float LIZJ() {
        return this.LIZIZ;
    }

    public final Float LIZLLL() {
        return this.LIZJ;
    }

    public C324200CgZ() {
        this(null, null, null, null);
    }

    public C324200CgZ(Float f, Float f2, Float f3, Float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
