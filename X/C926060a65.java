package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a65, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926060a65 {

    @SerializedName("is_open")
    public boolean LIZ;

    @SerializedName("can_log")
    public boolean LIZIZ;

    @SerializedName("delay_time")
    public long LIZJ;

    @SerializedName("trigger_type")
    public List<String> LIZLLL;

    @SerializedName("feed_trigger")
    public boolean LJ;

    @SerializedName("first_feed_delay")
    public long LJFF;

    @SerializedName("other_feed_delay")
    public long LJI;

    @SerializedName("max_trigger_times")
    public int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C926060a65)) {
            return false;
        }
        C926060a65 c926060a65 = (C926060a65) obj;
        return this.LIZ == c926060a65.LIZ && this.LIZIZ == c926060a65.LIZIZ && this.LIZJ == c926060a65.LIZJ && Intrinsics.areEqual(this.LIZLLL, c926060a65.LIZLLL) && this.LJ == c926060a65.LJ && this.LJFF == c926060a65.LJFF && this.LJI == c926060a65.LJI && this.LJII == c926060a65.LJII;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        int i2 = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i3 = (((i + i2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode = (i3 + (list == null ? 0 : list.hashCode())) * 31;
        int i4 = this.LJ ? 1231 : 1237;
        long j2 = this.LJFF;
        int i5 = (((iHashCode + i4) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJI;
        return ((i5 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewWidgetPreloadConfig(isOpen=");
        sb.append(this.LIZ);
        sb.append(", canLog=");
        sb.append(this.LIZIZ);
        sb.append(", delayTime=");
        sb.append(this.LIZJ);
        sb.append(", triggerType=");
        sb.append(this.LIZLLL);
        sb.append(", feedTriggerSwitch=");
        sb.append(this.LJ);
        sb.append(", firstFeedDelay=");
        sb.append(this.LJFF);
        sb.append(", otherFeedDelay=");
        sb.append(this.LJI);
        sb.append(", maxTriggerTimes=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LJII;
    }

    public final long LJFF() {
        return this.LJI;
    }

    public final List<String> LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public C926060a65() {
        this(false, true, 2000L, null, false, 500L, 1000L, 3);
    }

    public C926060a65(boolean z, boolean z2, long j, List<String> list, boolean z3, long j2, long j3, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = list;
        this.LJ = z3;
        this.LJFF = j2;
        this.LJI = j3;
        this.LJII = i;
    }
}
