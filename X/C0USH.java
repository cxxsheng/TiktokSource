package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USH {

    @SerializedName("not_click_count")
    public final int LIZ;

    @SerializedName("exit_days")
    public final int LIZIZ;

    @SerializedName("max_show_count")
    public final int LIZJ;

    @SerializedName("version")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USH) {
            return CheckNpe.checkEqual(((C0USH) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImIncentiveMessageTabIconAnimFreqConfig$IconFreqConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public C0USH() {
        this(3, 5, 20, 0);
    }

    public C0USH(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
