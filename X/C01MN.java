package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MN {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("ability_white_list")
    public final Map<String, List<Integer>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01MN)) {
            return false;
        }
        C01MN c01mn = (C01MN) obj;
        return this.LIZ == c01mn.LIZ && Intrinsics.areEqual(this.LIZIZ, c01mn.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<String, List<Integer>> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardEntryAbilityControlConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", abilityWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<Integer>> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C01MN() {
        this(1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01MN(int i, Map<String, ? extends List<Integer>> map) {
        this.LIZ = i;
        this.LIZIZ = map;
    }
}
