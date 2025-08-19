package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718510uiE {

    @SerializedName("landing_type")
    public final int LIZ;

    @SerializedName("landing_count")
    public final int LIZIZ;

    @SerializedName("version")
    public final int LIZJ;

    @SerializedName("landing_time")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1718510uiE) {
            return CheckNpe.checkEqual(((C1718510uiE) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandingInfo:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C1718510uiE() {
        this(0, 100000, 0, 1);
    }

    public C1718510uiE(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
