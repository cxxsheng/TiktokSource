package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Fjh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319301Fjh {

    @SerializedName("open_in_morpheus")
    public boolean LIZ;

    @SerializedName("open_pre_download_trigger")
    public boolean LIZIZ;

    @SerializedName("open_in_prepare")
    public boolean LIZJ;

    @SerializedName("open_in_network_observer")
    public boolean LIZLLL;

    @SerializedName("open_in_background")
    public boolean LJ;

    @SerializedName("open_in_register")
    public boolean LJFF;

    @SerializedName("wait_pre_download_finish")
    public boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2319301Fjh) {
            return CheckNpe.checkEqual(((C2319301Fjh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreDownloadConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LJI;
    }

    public C2319301Fjh() {
        this(false, true, false, false, false, false, true);
    }

    public C2319301Fjh(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
    }
}
