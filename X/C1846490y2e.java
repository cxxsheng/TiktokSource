package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0y2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846490y2e {

    @SerializedName("panel_higher")
    public final boolean LIZ;

    @SerializedName("postscript_higher")
    public final boolean LIZIZ;

    @SerializedName("postscript_input_opt")
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1846490y2e) {
            return CheckNpe.checkEqual(((C1846490y2e) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMSharePanelPostScriptUIOpt$Config:%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C1846490y2e() {
        this(false, false, false);
    }

    public C1846490y2e(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
