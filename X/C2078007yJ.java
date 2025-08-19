package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2078007yJ {

    @SerializedName("high_priority_channels")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2078007yJ) && Intrinsics.areEqual(this.LIZ, ((C2078007yJ) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SifGeckoSettings(highPriorityChannels=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C2078007yJ() {
        this(null);
    }

    public C2078007yJ(List<String> list) {
        this.LIZ = list;
    }
}
