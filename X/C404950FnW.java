package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404950FnW {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("log_extra")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404950FnW) {
            return CheckNpe.checkEqual(((C404950FnW) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FpsMonitorManagerConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C404950FnW() {
        this(false, false);
    }

    public C404950FnW(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
