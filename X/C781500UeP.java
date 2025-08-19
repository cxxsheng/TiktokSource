package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781500UeP {

    @SerializedName("switch")
    public final boolean LIZ;

    @SerializedName("all_strategy")
    public final boolean LIZIZ;

    @SerializedName("strategy")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781500UeP) {
            return CheckNpe.checkEqual(((C781500UeP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskPageAnrOptData:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C781500UeP() {
        this(false, false, 0);
    }

    public C781500UeP(boolean z, boolean z2, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
    }
}
