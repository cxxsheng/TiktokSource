package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980850bWS {

    @SerializedName("top_card_type")
    public int LIZ;

    @SerializedName("task_config")
    public AtomicTaskConfig LIZIZ;

    @SerializedName("diamond_offline_type")
    public Integer LIZJ;

    @SerializedName("half_screen_animation_limit")
    public final int LIZLLL;

    @SerializedName("frequency_data")
    public final FrequencyInfo LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C980850bWS)) {
            return false;
        }
        C980850bWS c980850bWS = (C980850bWS) obj;
        return this.LIZ == c980850bWS.LIZ && Intrinsics.areEqual(this.LIZIZ, c980850bWS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c980850bWS.LIZJ) && this.LIZLLL == c980850bWS.LIZLLL && Intrinsics.areEqual(this.LJ, c980850bWS.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        AtomicTaskConfig atomicTaskConfig = this.LIZIZ;
        int iHashCode = (i + (atomicTaskConfig == null ? 0 : atomicTaskConfig.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL) * 31;
        FrequencyInfo frequencyInfo = this.LJ;
        return iHashCode2 + (frequencyInfo != null ? frequencyInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiamondControlInfo(topCardType=");
        sb.append(this.LIZ);
        sb.append(", atomicTaskConfig=");
        sb.append(this.LIZIZ);
        sb.append(", diamondOfflineType=");
        sb.append(this.LIZJ);
        sb.append(", halfScreenAnimEnable=");
        sb.append(this.LIZLLL);
        sb.append(", frequencyData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AtomicTaskConfig LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final FrequencyInfo LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C980850bWS() {
        this(-1, null, -1, -1, null);
    }

    public C980850bWS(int i, AtomicTaskConfig atomicTaskConfig, Integer num, int i2, FrequencyInfo frequencyInfo) {
        this.LIZ = i;
        this.LIZIZ = atomicTaskConfig;
        this.LIZJ = num;
        this.LIZLLL = i2;
        this.LJ = frequencyInfo;
    }
}
