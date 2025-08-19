package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0MO2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MO2 {

    @SerializedName("clean_res")
    public final boolean LIZ;

    @SerializedName("fix_color")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MO2) {
            return CheckNpe.checkEqual(((C0MO2) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImColorCardBugfixExp$Config:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C0MO2() {
        this(false, false);
    }

    public C0MO2(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
