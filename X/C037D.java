package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037D, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037D {

    @SerializedName("scenes")
    public final List<String> LIZ;

    @SerializedName("use_freq_control_rule_types")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037D)) {
            return false;
        }
        C037D c037d = (C037D) obj;
        return Intrinsics.areEqual(this.LIZ, c037d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c037d.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardAcceptBitSettings(scenes=");
        sb.append(this.LIZ);
        sb.append(", useFreqControlRuleTypes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C037D() {
        this(null, null);
    }

    public C037D(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
