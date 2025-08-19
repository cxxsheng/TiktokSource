package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959270axe {

    @SerializedName("enable_force_insert")
    public final boolean LIZ;

    @SerializedName("check_force_insert_param")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959270axe) {
            return CheckNpe.checkEqual(((C959270axe) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLLocalForceInsertConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C959270axe() {
        this(false, true);
    }

    public C959270axe(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
