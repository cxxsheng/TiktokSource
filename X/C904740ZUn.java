package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904740ZUn {

    @SerializedName("enable_check_abnormal")
    public boolean LIZ;

    @SerializedName("check_abnormal_previewing_limit")
    public boolean LIZIZ;

    @SerializedName("add_stop_room_detach_surface")
    public boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C904740ZUn) {
            return CheckNpe.checkEqual(((C904740ZUn) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewSurfaceCheckConfig:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C904740ZUn() {
        this(true, true, true);
    }

    public C904740ZUn(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
