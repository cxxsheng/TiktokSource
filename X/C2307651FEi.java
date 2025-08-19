package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1FEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307651FEi {

    @SerializedName("exit_mode")
    public final int LIZ;

    @SerializedName("exit_min_duration")
    public final int LIZIZ;

    @SerializedName("repeat_count")
    public final int LIZJ;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2307651FEi) {
            return CheckNpe.checkEqual(((C2307651FEi) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LottieRepeatConfigParams:%s,%s,%s", LJ());
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C2307651FEi() {
        this(0, 45, -1);
    }

    public final boolean LIZ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if (this.LIZJ < 0) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if (this.LIZJ == 0) {
            return true;
        }
        return false;
    }

    public C2307651FEi(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
