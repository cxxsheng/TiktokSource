package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C805002yT {

    @SerializedName("smart_card_show_red_dot_list")
    public final Set<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C805002yT) && Intrinsics.areEqual(this.LIZ, ((C805002yT) obj).LIZ);
    }

    public final int hashCode() {
        Set<String> set = this.LIZ;
        if (set == null) {
            return 0;
        }
        return set.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSmartCardShowRedDotConfig(smartCardShowRedDotList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public C805002yT() {
        this(null);
    }

    public C805002yT(Set<String> set) {
        this.LIZ = set;
    }
}
