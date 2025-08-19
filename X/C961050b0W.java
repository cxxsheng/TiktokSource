package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961050b0W {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_cold_start_fetch")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961050b0W) {
            return CheckNpe.checkEqual(((C961050b0W) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMDisableActionConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C961050b0W() {
        this(false, false);
    }

    public C961050b0W(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
