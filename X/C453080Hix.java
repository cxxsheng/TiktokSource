package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Hix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453080Hix {

    @SerializedName("metix_version_code_os13")
    public final long LIZ;

    @SerializedName("metix_version_code_os14")
    public final long LIZIZ;

    @SerializedName("sdk_version_code")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C453080Hix) {
            return CheckNpe.checkEqual(((C453080Hix) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OppoSeedingCardConfig:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C453080Hix() {
        this(13000000L, 14000000L, 33);
    }

    public C453080Hix(long j, long j2, int i) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
    }
}
