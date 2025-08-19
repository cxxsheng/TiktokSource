package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01RO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RO {

    @SerializedName("enable_main_thread_split")
    public final boolean LIZ;

    @SerializedName("main_thread_frame_limit")
    public final int LIZIZ;

    @SerializedName("enable_auto_release")
    public final boolean LIZJ;

    @SerializedName("auto_release_find_deep")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01RO) {
            return CheckNpe.checkEqual(((C01RO) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventBusLibOptConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C01RO() {
        this(false, 3, false, 3);
    }

    public C01RO(boolean z, int i, boolean z2, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = i2;
    }
}
