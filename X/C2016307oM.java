package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2016307oM {

    @SerializedName("rule_list")
    public final List<C383550Eu6> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2016307oM) && Intrinsics.areEqual(this.LIZ, ((C2016307oM) obj).LIZ);
    }

    public final int hashCode() {
        List<C383550Eu6> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(ruleList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C383550Eu6> LIZ() {
        return this.LIZ;
    }

    public C2016307oM() {
        this(null);
    }

    public C2016307oM(List<C383550Eu6> list) {
        this.LIZ = list;
    }
}
