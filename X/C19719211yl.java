package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19719211yl {

    @SerializedName("max_time")
    public final long LIZ;

    @SerializedName("jump_check_time")
    public final long LIZIZ;

    @SerializedName("max_stack")
    public final int LIZJ;

    @SerializedName("max_scan_cnt")
    public final int LIZLLL;

    @SerializedName("scan_time")
    public final List<Long> LJ;

    @SerializedName("frequency_time")
    public final List<Long> LJFF;

    @SerializedName("scan_in_thread")
    public final boolean LJI;

    public final Object[] LJFF() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19719211yl) {
            return CheckNpe.checkEqual(((C19719211yl) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InstallFrequencyConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final List<Long> LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final List<Long> LJII() {
        return this.LJ;
    }

    public C19719211yl() {
        this(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 5000L, 10, 140, CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{1000L, 15000L}), CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{120000L, Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)}), false);
    }

    public C19719211yl(long j, long j2, int i, int i2, List<Long> scanTime, List<Long> frequencyTime, boolean z) {
        Intrinsics.checkNotNullParameter(scanTime, "scanTime");
        Intrinsics.checkNotNullParameter(frequencyTime, "frequencyTime");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = scanTime;
        this.LJFF = frequencyTime;
        this.LJI = z;
    }
}
