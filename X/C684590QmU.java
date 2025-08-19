package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684590QmU {

    @SerializedName("version")
    public final int LIZ;

    @SerializedName("max_times")
    public final int LIZIZ;

    @SerializedName("styles")
    public final Map<String, C0G2U> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C684590QmU) {
            return CheckNpe.checkEqual(((C684590QmU) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, C0G2U> LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C684590QmU(int i, int i2, Map<String, C0G2U> styles) {
        Intrinsics.checkNotNullParameter(styles, "styles");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = styles;
    }
}
