package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917530ZsK {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_game_landscape")
    public final boolean LIZIZ;

    @SerializedName("using_habit_ohr")
    public final boolean LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C917530ZsK) {
            return CheckNpe.checkEqual(((C917530ZsK) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LivePreviewOHROptConfig:%s,%s,%s", LIZJ());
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

    public C917530ZsK() {
        this(false, false, false);
    }

    public C917530ZsK(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
