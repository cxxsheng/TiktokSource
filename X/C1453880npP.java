package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0npP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453880npP {

    @SerializedName("live_first_duration")
    public final long LIZ;

    @SerializedName("live_second_duration")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1453880npP) {
            return CheckNpe.checkEqual(((C1453880npP) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorRoomPerfConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C1453880npP() {
        this(5L, 120L);
    }

    public C1453880npP(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
