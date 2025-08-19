package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919630zwc {

    @SerializedName("first_page_size")
    public int LIZ;

    @SerializedName("page_size")
    public int LIZIZ;

    @SerializedName("prefetch_distance")
    public int LIZJ;

    @SerializedName("first_render_count")
    public int LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919630zwc) {
            return CheckNpe.checkEqual(((C1919630zwc) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveLocalLifeShelfPagingSize$PageSizeConfig:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C1919630zwc() {
        this(20, 20, 10, 8);
    }

    public C1919630zwc(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
