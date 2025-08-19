package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b00, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960730b00 {

    @SerializedName("use_blur")
    public final boolean LIZ;

    @SerializedName("enlarge_btn")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960730b00) {
            return CheckNpe.checkEqual(((C960730b00) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrCallLayoutOpt$Config:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public C960730b00() {
        this(false, true);
    }

    public C960730b00(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
