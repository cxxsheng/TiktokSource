package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PR {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("data")
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01PR)) {
            return false;
        }
        C01PR c01pr = (C01PR) obj;
        return Intrinsics.areEqual(this.LIZ, c01pr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01pr.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLifeActionParams(type=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C01PR() {
        this(null, null);
    }

    public C01PR(String str, Map<String, Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
