package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0g4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155870g4k {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final List<String> LIZ;

    @SerializedName("enable_prefetch")
    public final Boolean LIZIZ;

    @SerializedName("enable_preload")
    public final Boolean LIZJ;

    @SerializedName("enable_code_cache")
    public final Boolean LIZLLL;

    @SerializedName("enable_optimization")
    public final Boolean LJ;

    @SerializedName("enable_animation")
    public final Boolean LJFF;

    @SerializedName("enable_sound")
    public final Boolean LJI;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1155870g4k) {
            return CheckNpe.checkEqual(((C1155870g4k) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContainerOptimizationAbRule:%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LJ() {
        return this.LIZ;
    }

    public C1155870g4k() {
        this(null, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
    }

    public C1155870g4k(List<String> list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6) {
        this.LIZ = list;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
        this.LJ = bool4;
        this.LJFF = bool5;
        this.LJI = bool6;
    }
}
