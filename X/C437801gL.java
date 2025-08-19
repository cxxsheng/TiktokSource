package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C437801gL {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("hot_launch_duration_threshold")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C437801gL) {
            return CheckNpe.checkEqual(((C437801gL) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HotLaunchScene:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C437801gL() {
        this(false, 30000);
    }

    public C437801gL(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
