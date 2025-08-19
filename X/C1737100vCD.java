package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vCD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737100vCD {

    @SerializedName("msgTab")
    public final boolean LIZ;

    @SerializedName("enterConvFromPush")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1737100vCD) {
            return CheckNpe.checkEqual(((C1737100vCD) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImSnapFilePreciseOptExp$Config:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C1737100vCD() {
        this(false, false);
    }

    public C1737100vCD(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
