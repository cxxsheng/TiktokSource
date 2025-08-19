package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959680ayJ {

    @SerializedName("enable_asyn")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959680ayJ) {
            return CheckNpe.checkEqual(((C959680ayJ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VSearchImgCompressConfig:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C959680ayJ() {
        this(false);
    }

    public C959680ayJ(boolean z) {
        this.LIZ = z;
    }
}
