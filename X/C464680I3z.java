package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0I3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464680I3z {

    @SerializedName("version_change_active")
    public final boolean LIZ;

    @SerializedName("background_change_active")
    public final boolean LIZIZ;

    @SerializedName("miui_image_optimize")
    public final boolean LIZJ;

    @SerializedName("background_time")
    public final long LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C464680I3z) {
            return CheckNpe.checkEqual(((C464680I3z) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetRefreshModel:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public C464680I3z() {
        this(false, false, false, 60L);
    }

    public C464680I3z(boolean z, boolean z2, boolean z3, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
    }
}
