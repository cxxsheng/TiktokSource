package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iRQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246810iRQ {

    @SerializedName("max_called_times")
    public final int LIZ;

    @SerializedName("time_interval")
    public final long LIZIZ;

    @SerializedName("max_store_size")
    public final int LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    @SerializedName("guard_range")
    public final C027V LJ;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1246810iRQ) {
            return CheckNpe.checkEqual(((C1246810iRQ) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrequencyConfig:%s,%s,%s,%s,%s", LJ());
    }

    public final C027V LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZIZ;
    }

    public C1246810iRQ() {
        this(10, TimeUnit.MINUTES.toMillis(1L), 100, "", new C027V(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()));
    }

    public C1246810iRQ(int i, long j, int i2, String str, C027V c027v) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = c027v;
    }
}
