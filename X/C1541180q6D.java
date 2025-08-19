package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0q6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541180q6D {

    @SerializedName("experiment_settings")
    public final C1540860q5h LIZ;

    @SerializedName("old_web_settings")
    public final C418501dE LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1541180q6D) {
            return CheckNpe.checkEqual(((C1541180q6D) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletSettings:%s,%s", LIZIZ());
    }

    public final C1540860q5h LIZ() {
        return this.LIZ;
    }

    public final C418501dE LIZJ() {
        return this.LIZIZ;
    }

    public C1541180q6D() {
        this(new C1540860q5h(false, false, true, false, true, true, false, false, false, true, true, true, true, true, true, true), new C418501dE(null));
    }

    public C1541180q6D(C1540860q5h c1540860q5h, C418501dE c418501dE) {
        this.LIZ = c1540860q5h;
        this.LIZIZ = c418501dE;
    }
}
