package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235190i8g {

    @SerializedName("label_desc")
    public final int LIZ;

    @SerializedName("identify_scene")
    public final int LIZIZ;

    @SerializedName("initial_load")
    public final int LIZJ;

    @SerializedName("identify_all")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235190i8g) {
            return CheckNpe.checkEqual(((C1235190i8g) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerfSample:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1235190i8g() {
        this(0, 0, 0, 0);
    }

    public C1235190i8g(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
