package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Uci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780450Uci {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("duration")
    public long LIZIZ;

    @SerializedName("acu_threshold")
    public long LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780450Uci) {
            return CheckNpe.checkEqual(((C780450Uci) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PSNoMessageMonitorConfig:%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C780450Uci() {
        this(true, 40L, 10L);
    }

    public C780450Uci(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
