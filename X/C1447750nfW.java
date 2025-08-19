package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447750nfW {

    @SerializedName("enable_restart")
    public final boolean LIZ;

    @SerializedName("use_last_frame")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1447750nfW) {
            return CheckNpe.checkEqual(((C1447750nfW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiProcessConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C1447750nfW() {
        this(false, false);
    }

    public C1447750nfW(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
