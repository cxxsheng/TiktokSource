package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0lV5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364400lV5 {

    @SerializedName("disk")
    public final boolean LIZ;

    @SerializedName("need_refresh")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1364400lV5) {
            return CheckNpe.checkEqual(((C1364400lV5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMShareGetConvSyncExp$Config:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1364400lV5() {
        this(false, false);
    }

    public C1364400lV5(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
