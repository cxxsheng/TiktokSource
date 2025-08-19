package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19650811nj {

    @SerializedName("enable_anniex")
    public final boolean LIZ;

    @SerializedName("enable_async_jsb")
    public final boolean LIZIZ;

    @SerializedName("enable_opt_init_anniex")
    public final boolean LIZJ;

    @SerializedName("enable_async_preload_anniex")
    public final boolean LIZLLL;

    @SerializedName("enable_introduce_card_anniex")
    public final boolean LJ;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19650811nj) {
            return CheckNpe.checkEqual(((C19650811nj) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameCpAnnieXConfig:%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public C19650811nj() {
        this(false, false, false, false, false);
    }

    public C19650811nj(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
