package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C491201ox {

    @SerializedName("match_regex")
    public final List<String> LIZ;

    @SerializedName("block_regex")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C491201ox)) {
            return false;
        }
        C491201ox c491201ox = (C491201ox) obj;
        return Intrinsics.areEqual(this.LIZ, c491201ox.LIZ) && Intrinsics.areEqual(this.LIZIZ, c491201ox.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECStoreJsbPolicyRule(matchRegex=");
        sb.append(this.LIZ);
        sb.append(", blockRegex=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C491201ox() {
        this(null, null);
    }

    public C491201ox(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
