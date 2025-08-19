package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vQZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746000vQZ {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("enable_light_load")
    public final int LIZIZ;

    @SerializedName("enable_cell_ui_optimize")
    public final int LIZJ;

    @SerializedName("scroll_threshold")
    public final int LIZLLL;

    @SerializedName("enable_cache_optimize")
    public final int LJ;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1746000vQZ) {
            return CheckNpe.checkEqual(((C1746000vQZ) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMBulletScrollFpsOptimizeConfig:%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public C1746000vQZ() {
        this(0, 0, 0, 0, 0);
    }

    public C1746000vQZ(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
