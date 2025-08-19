package X;

import com.bytedance.android.sdk.bdticketguard.TicketGuardApiKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0VoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813060VoD {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("ticket")
    public final String LIZIZ;

    @SerializedName("ts_sign")
    public final String LIZJ;

    @SerializedName("ts_sign_ree")
    public final String LIZLLL;

    @SerializedName("cert")
    public final String LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813060VoD) {
            return CheckNpe.checkEqual(((C813060VoD) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TicketDataBean:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final C0VZV LJI() {
        return new C0VZV(this.LIZ, this.LIZIZ, GsonProtectorUtils.toJson(TicketGuardApiKt.LIZ(), new C813120VoJ(this.LIZJ, this.LIZLLL)), this.LJ);
    }

    public C813060VoD(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
