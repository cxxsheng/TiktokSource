package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iO8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244770iO8 {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("event_type")
    public String LIZIZ;

    @SerializedName("privacy_api_call_data")
    public C1244790iOA LIZJ;

    @SerializedName("client_invoke_time")
    public long LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244770iO8) {
            return CheckNpe.checkEqual(((C1244770iO8) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionData:%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final C1244790iOA LJ() {
        return this.LIZJ;
    }

    public C1244770iO8(String str, String str2, C1244790iOA c1244790iOA, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1244790iOA;
        this.LIZLLL = j;
    }
}
