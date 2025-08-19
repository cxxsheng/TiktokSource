package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Mlb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C582120Mlb {

    @SerializedName("size_opt")
    public final boolean LIZ;

    @SerializedName("clarity_opt")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C582120Mlb) {
            return CheckNpe.checkEqual(((C582120Mlb) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ABMediaMessageCoverOpt$Config:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C582120Mlb() {
        this(false, false);
    }

    public C582120Mlb(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
