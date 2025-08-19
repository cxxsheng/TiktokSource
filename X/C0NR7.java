package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NR7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NR7 {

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
    public final C0NR9 LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NR7)) {
            return false;
        }
        C0NR7 c0nr7 = (C0NR7) obj;
        return this.LIZ == c0nr7.LIZ && Intrinsics.areEqual(this.LIZIZ, c0nr7.LIZIZ) && this.LIZJ == c0nr7.LIZJ && this.LIZLLL == c0nr7.LIZLLL && this.LJ == c0nr7.LJ && Intrinsics.areEqual(this.LJFF, c0nr7.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        C0NR9 c0nr9 = this.LJFF;
        return iHashCode + (c0nr9 == null ? 0 : c0nr9.hashCode());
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

    public final C0NR9 LIZ() {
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

    public C0NR7() {
        this(0L, "", false, false, 0, null);
    }

    public C0NR7(long j, String name, boolean z, boolean z2, int i, C0NR9 c0nr9) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = j;
        this.LIZIZ = name;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = i;
        this.LJFF = c0nr9;
    }
}
