package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795660V2z {

    @SerializedName("sec_oper_staff_user_id")
    public final String LIZ;

    @SerializedName("has_password")
    public final int LIZIZ;

    @SerializedName("mobile")
    public final String LIZJ;

    @SerializedName("relation_mobile_country_code")
    public final int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C795660V2z) {
            return CheckNpe.checkEqual(((C795660V2z) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OperatorUserInfo:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public C795660V2z() {
        this("", -1, "", 86);
    }

    public C795660V2z(String secOperatorUserId, int i, String mobile, int i2) {
        Intrinsics.checkNotNullParameter(secOperatorUserId, "secOperatorUserId");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        this.LIZ = secOperatorUserId;
        this.LIZIZ = i;
        this.LIZJ = mobile;
        this.LIZLLL = i2;
    }
}
