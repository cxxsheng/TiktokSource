package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NRB {

    @SerializedName("id")
    public final long LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("is_current")
    public final boolean LIZJ;

    @SerializedName("can_reverse")
    public final boolean LIZLLL;

    @SerializedName("default_sort")
    public final int LJ;

    @SerializedName("badge_info")
    public final C0NRA LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NRB)) {
            return false;
        }
        C0NRB c0nrb = (C0NRB) obj;
        return this.LIZ == c0nrb.LIZ && Intrinsics.areEqual(this.LIZIZ, c0nrb.LIZIZ) && this.LIZJ == c0nrb.LIZJ && this.LIZLLL == c0nrb.LIZLLL && this.LJ == c0nrb.LJ && Intrinsics.areEqual(this.LJFF, c0nrb.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        C0NRA c0nra = this.LJFF;
        return iHashCode + (c0nra == null ? 0 : c0nra.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreV2SortTypeDTO(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", isCurrent=");
        sb.append(this.LIZJ);
        sb.append(", canReverse=");
        sb.append(this.LIZLLL);
        sb.append(", defaultSort=");
        sb.append(this.LJ);
        sb.append(", badge=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0NRA LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public C0NRB() {
        this(0L, "", false, false, 0, null);
    }

    public C0NRB(long j, String name, boolean z, boolean z2, int i, C0NRA c0nra) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = j;
        this.LIZIZ = name;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = i;
        this.LJFF = c0nra;
    }
}
