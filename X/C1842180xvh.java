package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842180xvh {

    @SerializedName("enable_insert")
    public final boolean LIZ;

    @SerializedName("insert_count")
    public final int LIZIZ;

    @SerializedName("insert_position")
    public final int LIZJ;

    @SerializedName("show_limit")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1842180xvh) {
            return CheckNpe.checkEqual(((C1842180xvh) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMIncentiveShareInsertConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public C1842180xvh() {
        this(true, 1, 5, 2);
    }

    public C1842180xvh(boolean z, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
