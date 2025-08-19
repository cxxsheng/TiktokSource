package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0jIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279860jIj {

    @SerializedName("enable_on_cold")
    public final boolean LIZ;

    @SerializedName("enable_on_non_cold")
    public final boolean LIZIZ;

    @SerializedName("at_front")
    public final boolean LIZJ;

    @SerializedName("timeout")
    public final long LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1279860jIj) {
            return CheckNpe.checkEqual(((C1279860jIj) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopViewInsertFrameConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public C1279860jIj() {
        this(false, false, false, 30L);
    }

    public C1279860jIj(boolean z, boolean z2, boolean z3, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
    }
}
