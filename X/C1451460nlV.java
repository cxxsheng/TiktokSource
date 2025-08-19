package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451460nlV {

    @SerializedName("module")
    public final String LIZ;

    @SerializedName("enable_trace")
    public final boolean LIZIZ;

    @SerializedName("open_slardar")
    public final boolean LIZJ;

    @SerializedName("open_tea")
    public final boolean LIZLLL;

    @SerializedName("open_live_trace")
    public final boolean LJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1451460nlV) {
            return CheckNpe.checkEqual(((C1451460nlV) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TraceModuleConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public C1451460nlV(String module, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.LIZ = module;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
    }
}
