package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1991807kP {

    @SerializedName("cinema_offline_cache_size")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1991807kP) {
            return CheckNpe.checkEqual(((C1991807kP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletTabOptimizeStrategy:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C1991807kP() {
        this(12);
    }

    public C1991807kP(int i) {
        this.LIZ = i;
    }
}
