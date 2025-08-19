package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0a53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925420a53 {

    @SerializedName("enable_scroll")
    public final boolean LIZ;

    @SerializedName("must_scroll")
    public final boolean LIZIZ;

    @SerializedName("swipe_away_immediately")
    public final boolean LIZJ;

    @SerializedName("wait_duration_with_element")
    public final int LIZLLL;

    @SerializedName("wait_duration_without_element")
    public final int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C925420a53) {
            return CheckNpe.checkEqual(((C925420a53) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewAutoScrollNextConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public C925420a53() {
        this(false, false, false, 3, 1);
    }

    public C925420a53(boolean z, boolean z2, boolean z3, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
