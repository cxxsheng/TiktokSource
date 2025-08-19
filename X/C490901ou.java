package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C490901ou {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_brand")
    public final boolean LIZIZ;

    @SerializedName("enable_soft")
    public final boolean LIZJ;

    @SerializedName("components")
    public final List<String> LIZLLL;

    @SerializedName("level")
    public final int LJ;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C490901ou) {
            return CheckNpe.checkEqual(((C490901ou) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdComponentPowerDowngradeItem:%s,%s,%s,%s,%s", LJFF());
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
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

    public final int LJ() {
        return this.LJ;
    }

    public C490901ou() {
        this(false, false, false, new ArrayList(), 3);
    }

    public C490901ou(boolean z, boolean z2, boolean z3, List<String> components, int i) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = components;
        this.LJ = i;
    }
}
