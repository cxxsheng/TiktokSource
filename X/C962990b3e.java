package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962990b3e {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("allow_event_type")
    public List<String> LIZIZ;

    @SerializedName("debug_mode")
    public Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962990b3e)) {
            return false;
        }
        C962990b3e c962990b3e = (C962990b3e) obj;
        return Intrinsics.areEqual(this.LIZ, c962990b3e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c962990b3e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c962990b3e.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", allowEventTypes=");
        sb.append(this.LIZIZ);
        sb.append(", debugMode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C962990b3e() {
        this(0, null, 0);
    }

    public C962990b3e(Integer num, List<String> list, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = num2;
    }
}
