package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15C6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15C6 {

    @SerializedName("enable_size_write_disk")
    public final boolean LIZ;

    @SerializedName("enable_finalize_write_disk")
    public final boolean LIZIZ;

    @SerializedName("enable_error_report")
    public final boolean LIZJ;

    @SerializedName("enable_remove_action")
    public final boolean LIZLLL;

    @SerializedName("enable_json_write_to_disk")
    public boolean LJ;

    @SerializedName("enable_pb_write_to_disk")
    public boolean LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15C6) {
            return CheckNpe.checkEqual(((C15C6) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeManagerABConfigV2:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public C15C6() {
        this(false, false, false, false, false, false);
    }

    public C15C6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
