package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.026u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5773026u {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("force_https")
    public final boolean LIZIZ;

    @SerializedName("domains_intercept")
    public final boolean LIZJ;

    @SerializedName("domains")
    public final List<String> LIZLLL;

    @SerializedName("host_strict_mode")
    public final boolean LJ;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5773026u) {
            return CheckNpe.checkEqual(((C5773026u) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxSecSettings$LynxSecConfig:%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final List<String> LJFF() {
        return this.LIZLLL;
    }

    public C5773026u() {
        this(false, false, false, new ArrayList(), false);
    }

    public C5773026u(boolean z, boolean z2, boolean z3, List<String> whiteList, boolean z4) {
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = whiteList;
        this.LJ = z4;
    }
}
