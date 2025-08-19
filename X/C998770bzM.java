package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998770bzM {

    @SerializedName("action")
    public final int LIZ;

    @SerializedName("expiration")
    public final long LIZIZ;

    @SerializedName("state")
    public final int LIZJ;

    @SerializedName("in_nearby")
    public boolean LIZLLL;

    @SerializedName("from_cache")
    public boolean LJ;

    @SerializedName("last_error_msg")
    public String LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final void LJFF() {
        this.LJ = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C998770bzM) {
            return CheckNpe.checkEqual(((C998770bzM) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LifeServiceOfflineMsg:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C998770bzM() {
        this(0, 0L, 0);
    }

    public final void LJI(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJII(String str) {
        this.LJFF = str;
    }

    public C998770bzM(int i, long j, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
    }
}
