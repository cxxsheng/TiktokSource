package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ezo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114370ezo {

    @SerializedName("start_short_length")
    public final int LIZ;

    @SerializedName("start_quality")
    public final int LIZIZ;

    @SerializedName("end_quality")
    public final int LIZJ;

    @SerializedName("inline_pic_size")
    public final int LIZLLL;

    @SerializedName("use_second_pass")
    public final boolean LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1114370ezo) {
            return CheckNpe.checkEqual(((C1114370ezo) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMInlineConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public C1114370ezo() {
        this(BalanceExecutionNormalLow.ID, 10, 100, 4096, true);
    }

    public C1114370ezo(int i, int i2, int i3, int i4, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = z;
    }
}
