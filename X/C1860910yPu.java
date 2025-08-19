package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860910yPu {

    @SerializedName("cache_valid_time_min")
    public final long LIZ;

    @SerializedName("cache_valid_time_max")
    public final long LIZIZ;

    @SerializedName("first_frame_duration")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1860910yPu) {
            return CheckNpe.checkEqual(((C1860910yPu) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnlineSayHelloUIJumpConfig:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C1860910yPu() {
        this(30000L, 60000L, PageSessionHandleDelay.DEFAULT);
    }

    public C1860910yPu(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
