package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C805602yZ {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("config")
    public final Map<String, C797402xF> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C805602yZ)) {
            return false;
        }
        C805602yZ c805602yZ = (C805602yZ) obj;
        return this.LIZ == c805602yZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c805602yZ.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<String, C797402xF> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PartialRefreshBean(enable=");
        sb.append(this.LIZ);
        sb.append(", itemConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Map<String, C797402xF> LIZIZ() {
        return this.LIZIZ;
    }

    public C805602yZ() {
        this(0, new LinkedHashMap());
    }

    public C805602yZ(int i, Map<String, C797402xF> map) {
        this.LIZ = i;
        this.LIZIZ = map;
    }
}
