package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456980nuP {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("full_log")
    public final boolean LIZIZ;

    @SerializedName("filters")
    public final List<C1452850nnk> LIZJ;

    @SerializedName("legal_message")
    public final List<C01VT> LIZLLL;

    @SerializedName("ui_style")
    public final C1457000nuR LJ;

    @SerializedName("debug_front")
    public final boolean LJFF;

    @SerializedName("debug_message_window")
    public final boolean LJI;
    public final boolean LJII;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1456980nuP) {
            return CheckNpe.checkEqual(((C1456980nuP) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameNewFloatWindowConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final List<C1452850nnk> LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final List<C01VT> LJFF() {
        return this.LIZLLL;
    }

    public final C1457000nuR LJII() {
        return this.LJ;
    }

    public C1456980nuP() {
        this(false, false, new ArrayList(), new ArrayList(), new C1457000nuR(3, 0, 0L, new ArrayList(), new C1457010nuS(50, 30, 80), new C959320axj(228, BalanceExecutionNormalLow.ID)), false, false, false);
    }

    public C1456980nuP(boolean z, boolean z2, List<C1452850nnk> filters, List<C01VT> legalMessage, C1457000nuR uiStyle, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(legalMessage, "legalMessage");
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = filters;
        this.LIZLLL = legalMessage;
        this.LJ = uiStyle;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
    }
}
