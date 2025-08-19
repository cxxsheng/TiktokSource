package X;

import com.amap.api.col.s.cj;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LS0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LS0 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("fps")
    public final int LIZIZ;

    @SerializedName(cj.k)
    public final int LIZJ;

    @SerializedName("split_byte_count")
    public final int LIZLLL;

    @SerializedName("buffer_time")
    public final int LJ;

    @SerializedName("fake_anim_step")
    public final int LJFF;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LS0) {
            return CheckNpe.checkEqual(((C0LS0) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiMarkdownTypingOptConfig:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public C0LS0() {
        this(false, 30, 10, 3, 1000, 12);
    }

    public C0LS0(boolean z, int i, int i2, int i3, int i4, int i5) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
    }
}
