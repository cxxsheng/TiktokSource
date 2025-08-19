package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965630b7u {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("version")
    public final String LIZIZ;

    @SerializedName("type")
    public final int LIZJ;

    @SerializedName("status")
    public final int LIZLLL;

    @SerializedName("file_type")
    public final String LJ;

    @SerializedName("file_url")
    public final C964670b6M LJFF;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C965630b7u) {
            return CheckNpe.checkEqual(((C965630b7u) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CakeCook:%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final C964670b6M LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C965630b7u() {
        this(null, null, 0, 1, null, null);
    }

    public C965630b7u(String str, String str2, int i, int i2, String str3, C964670b6M c964670b6M) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str3;
        this.LJFF = c964670b6M;
    }
}
