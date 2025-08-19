package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8338037l {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("page_key_info")
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8338037l)) {
            return false;
        }
        C8338037l c8338037l = (C8338037l) obj;
        return this.LIZ == c8338037l.LIZ && Intrinsics.areEqual(this.LIZIZ, c8338037l.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, String> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreReqConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", pageKeyMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZIZ;
    }

    public C8338037l() {
        this(false, null);
    }

    public C8338037l(boolean z, Map<String, String> map) {
        this.LIZ = z;
        this.LIZIZ = map;
    }
}
