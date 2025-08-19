package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2081507ys {

    @SerializedName("loop_delay_time")
    public final Long LIZ;

    @SerializedName("background_restore_time")
    public final Long LIZIZ;

    @SerializedName("host_by_scene")
    public final C415680GBn LIZJ;

    @SerializedName("enable")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2081507ys)) {
            return false;
        }
        C2081507ys c2081507ys = (C2081507ys) obj;
        return Intrinsics.areEqual(this.LIZ, c2081507ys.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2081507ys.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2081507ys.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2081507ys.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        C415680GBn c415680GBn = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c415680GBn == null ? 0 : c415680GBn.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreConnectConfig(loopFrequency=");
        sb.append(this.LIZ);
        sb.append(", backgroundRestoreThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", hostByScene=");
        sb.append(this.LIZJ);
        sb.append(", enable=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final C415680GBn LIZJ() {
        return this.LIZJ;
    }

    public C2081507ys() {
        this(null, null, null, null);
    }

    public final long LIZ() {
        return LJIIIIZZ(this, this.LIZIZ, 30000L, Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT));
    }

    public final long LJFF() {
        return LJIIIIZZ(this, this.LIZ, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 1000L);
    }

    public final long LIZLLL() {
        Long lLIZIZ;
        C2081407yr c2081407yrLIZ;
        C415680GBn c415680GBn = this.LIZJ;
        if (c415680GBn != null && (c2081407yrLIZ = c415680GBn.LIZ()) != null) {
            lLIZIZ = c2081407yrLIZ.LIZIZ();
        } else {
            lLIZIZ = null;
        }
        return LJIIIIZZ(this, lLIZIZ, 30000L, 0L);
    }

    public final long LJ() {
        Long lLIZJ;
        C2081407yr c2081407yrLIZ;
        C415680GBn c415680GBn = this.LIZJ;
        if (c415680GBn != null && (c2081407yrLIZ = c415680GBn.LIZ()) != null) {
            lLIZJ = c2081407yrLIZ.LIZJ();
        } else {
            lLIZJ = null;
        }
        return LJIIIIZZ(this, lLIZJ, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 0L);
    }

    public final Integer LJI() {
        C2081407yr c2081407yrLIZ;
        C415680GBn c415680GBn = this.LIZJ;
        if (c415680GBn != null && (c2081407yrLIZ = c415680GBn.LIZ()) != null) {
            return c2081407yrLIZ.LIZLLL();
        }
        return null;
    }

    public final List<String> LJII() {
        C2081407yr c2081407yrLIZ;
        C415680GBn c415680GBn = this.LIZJ;
        if (c415680GBn != null && (c2081407yrLIZ = c415680GBn.LIZ()) != null) {
            return c2081407yrLIZ.LJ();
        }
        return null;
    }

    public C2081507ys(Long l, Long l2, C415680GBn c415680GBn, Integer num) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = c415680GBn;
        this.LIZLLL = num;
    }

    public static long LJIIIIZZ(C2081507ys c2081507ys, Long l, long j, Long l2) {
        c2081507ys.getClass();
        if (l == null) {
            l = Long.valueOf(j);
        }
        if (l2 == null || l.longValue() > l2.longValue()) {
            l2 = l;
        }
        return l2.longValue();
    }
}
