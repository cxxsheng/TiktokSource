package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12lS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19891512lS {

    @SerializedName("pre_play_num")
    public final int LIZ;

    @SerializedName("playing_num")
    public final int LIZIZ;

    @SerializedName("play_end_num")
    public final int LIZJ;

    @SerializedName("pre_play_attr_num")
    public final int LIZLLL;

    @SerializedName("playing_attr_num")
    public final int LJ;

    @SerializedName("play_end_attr_num")
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19891512lS) {
            return CheckNpe.checkEqual(((C19891512lS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExtAppLogConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public C19891512lS() {
        this(0, 0, 0, 1, 1, 1);
    }

    public C19891512lS(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
