package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0T11, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T11 {

    @SerializedName("ifstandard")
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T11) {
            return CheckNpe.checkEqual(((C0T11) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectTextEffectExtra:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C0T11() {
        this(false, false);
    }

    public C0T11(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
