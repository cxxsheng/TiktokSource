package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C801202xr {

    @SerializedName("search_magnifier_entrance_scene_list")
    public final Set<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C801202xr) && Intrinsics.areEqual(this.LIZ, ((C801202xr) obj).LIZ);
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
        sb.append("SearchMagnifierEntranceScene(enterFromList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public C801202xr() {
        this(null);
    }

    public C801202xr(Set<String> set) {
        this.LIZ = set;
    }
}
