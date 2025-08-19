package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0alY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951770alY {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay_method")
    public final String LIZIZ;

    @SerializedName("delay_threshold")
    public final long LIZJ;

    @SerializedName("delay_time")
    public final long LIZLLL;

    @SerializedName("enable_all")
    public final boolean LJ;

    @SerializedName("enable_components")
    public final List<String> LJFF;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C951770alY) {
            return CheckNpe.checkEqual(((C951770alY) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdFirstFrameDelayAB$Model:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C951770alY(boolean z, String method, long j, long j2, boolean z2, List<String> enableComponents) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(enableComponents, "enableComponents");
        this.LIZ = z;
        this.LIZIZ = method;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = z2;
        this.LJFF = enableComponents;
    }
}
