package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yCV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852600yCV {

    @SerializedName("enable_layout_preload")
    public final boolean LIZ;

    @SerializedName("enable_component_preload")
    public final boolean LIZIZ;

    @SerializedName("view_preload_num")
    public final int LIZJ;

    @SerializedName("component_preload_num")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1852600yCV) {
            return CheckNpe.checkEqual(((C1852600yCV) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnableSkylightVHRefactorPerformanceData:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C1852600yCV() {
        this(false, false, 5, 5);
    }

    public C1852600yCV(boolean z, boolean z2, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
