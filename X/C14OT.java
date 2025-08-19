package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14OT, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OT {

    @SerializedName("home_sidebar_entrance_reddot_disable")
    public final boolean LIZ;

    @SerializedName("home_sidebar_entrance_numdot_disable")
    public final boolean LIZIZ;

    @SerializedName("home_sidebar_entrance_bubble_disable")
    public final boolean LIZJ;

    @SerializedName("home_sidebar_entrance_view_disable")
    public final boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14OT) {
            return CheckNpe.checkEqual(((C14OT) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarEntryConfig$EntryConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C14OT() {
        this(false, false, false, false);
    }

    public C14OT(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
