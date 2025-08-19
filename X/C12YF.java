package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12YF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12YF {

    @SerializedName("play_duration")
    public final long LIZ;

    @SerializedName("max_count_totoal")
    public final long LIZIZ;

    @SerializedName("max_count_daily")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12YF) {
            return CheckNpe.checkEqual(((C12YF) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MiniBackAlertValue:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public C12YF() {
        this(30L, 2L, 1L);
    }

    public C12YF(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
