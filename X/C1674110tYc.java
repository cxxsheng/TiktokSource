package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674110tYc {

    @SerializedName("add_show_and_load_info_in_native")
    public boolean LIZ;

    @SerializedName("pass_show_and_load_info_to_lynx")
    public boolean LIZIZ;

    @SerializedName("pass_business_info")
    public boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1674110tYc) {
            return CheckNpe.checkEqual(((C1674110tYc) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AlienCardTrackAddParamConfig$Config:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C1674110tYc() {
        this(true, true, true);
    }

    public C1674110tYc(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
