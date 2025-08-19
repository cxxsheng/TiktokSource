package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19905912nm {

    @SerializedName("first_show_position")
    public final int LIZ;

    @SerializedName("succeeding_show_position")
    public final int LIZIZ;

    @SerializedName("succeeding_show_days_off")
    public final int LIZJ;

    @SerializedName("show_max_count")
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19905912nm) {
            return CheckNpe.checkEqual(((C19905912nm) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppListPermissionExprStrategy:%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C19905912nm() {
        this(-1, -1, 99999, 0);
    }

    public C19905912nm(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
