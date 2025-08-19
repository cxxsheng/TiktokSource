package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0yHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855750yHa {
    public transient boolean LIZ;

    @SerializedName("identity_id")
    public String LIZIZ = "";

    @SerializedName("quota")
    public int LIZJ;

    @SerializedName("used_quota")
    public int LIZLLL;

    @SerializedName("invite_quota")
    public int LJ;

    @SerializedName("already_invite_quota")
    public int LJFF;

    @SerializedName("new_quota")
    public int LJI;

    @SerializedName("quota_update_time")
    public long LJII;

    @SerializedName("identity_last_update_time")
    public long LJIIIIZZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZJ() {
        int i;
        if (this.LIZ || (i = this.LIZJ) == 0 || i - this.LIZLLL > 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (this.LIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = ((((((((((i * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        long j = this.LJII;
        int i3 = (i2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIIIIZZ;
        return i3 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final boolean LIZLLL(boolean z) {
        int i;
        if (this.LIZ) {
            return true;
        }
        if (z) {
            i = this.LIZJ;
        } else {
            i = 0;
        }
        if ((i + this.LJ) - this.LJFF > 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855750yHa)) {
            return false;
        }
        C1855750yHa c1855750yHa = (C1855750yHa) obj;
        if (this.LIZ == c1855750yHa.LIZ && this.LIZJ == c1855750yHa.LIZJ && this.LIZLLL == c1855750yHa.LIZLLL && this.LJ == c1855750yHa.LJ && this.LJFF == c1855750yHa.LJFF && this.LJI == c1855750yHa.LJI && this.LJII == c1855750yHa.LJII && this.LJIIIIZZ == c1855750yHa.LJIIIIZZ) {
            return true;
        }
        return false;
    }
}
