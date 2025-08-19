package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2004907mW {

    @SerializedName("global_switch")
    public final int LIZ;

    @SerializedName("exclude_component_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2004907mW)) {
            return false;
        }
        C2004907mW c2004907mW = (C2004907mW) obj;
        return this.LIZ == c2004907mW.LIZ && Intrinsics.areEqual(this.LIZIZ, c2004907mW.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuxOptimizeConfig(switch=");
        sb.append(this.LIZ);
        sb.append(", excludeComponentList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2004907mW() {
        this(2, null);
    }

    public C2004907mW(int i, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
