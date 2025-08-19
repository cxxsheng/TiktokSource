package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C394001Yh {

    @SerializedName("enableNetworkMonitor")
    public boolean LIZ;

    @SerializedName("enableTTNetMonitor")
    public boolean LIZIZ;

    @SerializedName("enableOkHttpMonitor")
    public boolean LIZJ;

    @SerializedName("enableUrlConnectionMonitor")
    public boolean LIZLLL;

    @SerializedName("enableHttpClientMonitor")
    public boolean LJ;

    @SerializedName("enableWebMonitor")
    public boolean LJFF;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C394001Yh) {
            return CheckNpe.checkEqual(((C394001Yh) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetworkMonitorConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public C394001Yh() {
        this(true, true, true, true, true, true);
    }

    public C394001Yh(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
