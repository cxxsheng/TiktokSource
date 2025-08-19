package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C801102xq {

    @SerializedName("search_magnifier_entrance_scene_black_list")
    public final Set<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C801102xq) && Intrinsics.areEqual(this.LIZ, ((C801102xq) obj).LIZ);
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
        sb.append("SearchMagnifierEntranceScene(blackList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public C801102xq() {
        this(null);
    }

    public C801102xq(Set<String> set) {
        this.LIZ = set;
    }
}
