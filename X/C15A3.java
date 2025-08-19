package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15A3, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15A3 {

    @SerializedName("disable_key")
    public final String LIZ;

    @SerializedName("disturb")
    public boolean LIZIZ;

    @SerializedName("show_name")
    public String LIZJ;

    @SerializedName("unsubscribe")
    public boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15A3) {
            return CheckNpe.checkEqual(((C15A3) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OfficialNoticeDisableConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final void LJFF(boolean z) {
        this.LIZIZ = z;
    }

    public final void LJI(boolean z) {
        this.LIZLLL = z;
    }

    public C15A3(String disableKay, boolean z, String name, boolean z2) {
        Intrinsics.checkNotNullParameter(disableKay, "disableKay");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = disableKay;
        this.LIZIZ = z;
        this.LIZJ = name;
        this.LIZLLL = z2;
    }
}
