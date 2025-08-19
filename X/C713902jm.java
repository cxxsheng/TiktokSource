package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C713902jm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("main_thread_bind_big")
    public final boolean LIZIZ;

    @SerializedName("main_thread_priority")
    public final int LIZJ;

    @SerializedName("jit_thread_bind_big")
    public final boolean LIZLLL;

    @SerializedName("jit_thread_priority")
    public final int LJ;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C713902jm) {
            return CheckNpe.checkEqual(((C713902jm) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThreadOptV2Config:%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C713902jm() {
        this(false, false, 0, false, 0);
    }

    public C713902jm(boolean z, boolean z2, int i, boolean z3, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = i2;
    }
}
