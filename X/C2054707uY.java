package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07uY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2054707uY {

    @SerializedName("rule_key")
    public final String LIZ;

    @SerializedName("rule_value")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2054707uY)) {
            return false;
        }
        C2054707uY c2054707uY = (C2054707uY) obj;
        return Intrinsics.areEqual(this.LIZ, c2054707uY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2054707uY.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterRule(ruleKey=");
        sb.append(this.LIZ);
        sb.append(", ruleValue=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C2054707uY() {
        this(null, null);
    }

    public C2054707uY(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
