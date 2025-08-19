package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWA {

    @SerializedName("track_meta")
    public final Map<String, Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CWA) && Intrinsics.areEqual(this.LIZ, ((C0CWA) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MoreVideoExtraInfo(trackMeta=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZ;
    }

    public C0CWA() {
        this(null);
    }

    public C0CWA(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
