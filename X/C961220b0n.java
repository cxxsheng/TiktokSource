package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961220b0n {

    @SerializedName("cnt_card_render_stuck_times_interval")
    public final long LIZ;

    @SerializedName("cnt_card_render_text_stuck_times_interval")
    public final long LIZIZ;

    @SerializedName("stuck_duration_interval")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961220b0n) {
            return CheckNpe.checkEqual(((C961220b0n) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiMonitorStuckConfig:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C961220b0n() {
        this(600L, 600L, 600L);
    }

    public C961220b0n(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
