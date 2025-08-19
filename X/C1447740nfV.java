package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447740nfV {

    @SerializedName("enable_restart")
    public final boolean LIZ;

    @SerializedName("use_last_frame")
    public final boolean LIZIZ;

    @SerializedName("enable_normal")
    public final boolean LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1447740nfV) {
            return CheckNpe.checkEqual(((C1447740nfV) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameMultiProcessConfig:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C1447740nfV() {
        this(false, false, false);
    }

    public C1447740nfV(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
