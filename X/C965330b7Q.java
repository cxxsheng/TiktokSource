package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965330b7Q {

    @SerializedName("msg_type")
    public int LIZ;

    @SerializedName("msg_sub_type")
    public int LIZIZ;

    @SerializedName("cur_day_showed_times")
    public int LIZJ;

    @SerializedName("total_show_times")
    public int LIZLLL;

    @SerializedName("daily_showed_times")
    public Map<String, Integer> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965330b7Q)) {
            return false;
        }
        C965330b7Q c965330b7Q = (C965330b7Q) obj;
        return this.LIZ == c965330b7Q.LIZ && this.LIZIZ == c965330b7Q.LIZIZ && this.LIZJ == c965330b7Q.LIZJ && this.LIZLLL == c965330b7Q.LIZLLL && Intrinsics.areEqual(this.LJ, c965330b7Q.LJ);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Map<String, Integer> map = this.LJ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgShowedTimes(msgType=");
        sb.append(this.LIZ);
        sb.append(", msgSubType=");
        sb.append(this.LIZIZ);
        sb.append(", curDayShowedTimes=");
        sb.append(this.LIZJ);
        sb.append(", totalShowTimes=");
        sb.append(this.LIZLLL);
        sb.append(", dailyShowedTimes=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965330b7Q() {
        this(0, 0, 0, 0, new LinkedHashMap());
    }

    public C965330b7Q(int i, int i2, int i3, int i4, Map<String, Integer> map) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = map;
    }
}
