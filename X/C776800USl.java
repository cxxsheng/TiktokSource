package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776800USl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("io_max_size")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776800USl) {
            return CheckNpe.checkEqual(((C776800USl) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DispatcherLancetExp$CoreConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C776800USl() {
        this(false, 64);
    }

    public C776800USl(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
