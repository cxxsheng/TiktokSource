package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C783202ux {

    @SerializedName("search_show_directly_magnifier_scene_list")
    public final Set<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C783202ux) && Intrinsics.areEqual(this.LIZ, ((C783202ux) obj).LIZ);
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
        sb.append("SearchShowDirectlyMagnifierEntranceScene(enterFromList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public C783202ux() {
        this(null);
    }

    public C783202ux(Set<String> set) {
        this.LIZ = set;
    }
}
