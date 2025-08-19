package X;

import X.C404280FmR;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969310bDq<T extends C404280FmR> {

    @SerializedName("scene_config")
    public final Map<String, List<T>> LIZ;

    @SerializedName("common_low_config")
    public final List<T> LIZIZ;

    @SerializedName("common_high_config")
    public final List<T> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969310bDq)) {
            return false;
        }
        C969310bDq c969310bDq = (C969310bDq) obj;
        return Intrinsics.areEqual(this.LIZ, c969310bDq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969310bDq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969310bDq.LIZJ);
    }

    public final int hashCode() {
        Map<String, List<T>> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<T> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<T> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiMapConfig(sceneConfig=");
        sb.append(this.LIZ);
        sb.append(", commonLowConfig=");
        sb.append(this.LIZIZ);
        sb.append(", commonHighConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<T> LIZ() {
        return this.LIZJ;
    }

    public final List<T> LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<T>> LIZJ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C969310bDq(Map<String, ? extends List<? extends T>> map, List<? extends T> list, List<? extends T> list2) {
        this.LIZ = map;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
