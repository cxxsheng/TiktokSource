package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0o3P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462560o3P {

    @SerializedName("enable_all")
    public final boolean LIZ;

    @SerializedName("enable_loki")
    public final boolean LIZIZ;

    @SerializedName("enable_plugin")
    public final boolean LIZJ;

    @SerializedName("enable_search")
    public final boolean LIZLLL;

    @SerializedName("accessibility_opt")
    public final boolean LJ;

    @SerializedName("enable_recent")
    public final boolean LJFF;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1462560o3P) {
            return CheckNpe.checkEqual(((C1462560o3P) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveStartInteractiveToolsConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public C1462560o3P() {
        this(false, false, false, false, true, false);
    }

    public C1462560o3P(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
