package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965440b7b {

    @SerializedName("level_by_from")
    public final Map<String, String> LIZ;

    @SerializedName("default_level")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965440b7b)) {
            return false;
        }
        C965440b7b c965440b7b = (C965440b7b) obj;
        return Intrinsics.areEqual(this.LIZ, c965440b7b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965440b7b.LIZIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggLevelConfig(levelFromMap=");
        sb.append(this.LIZ);
        sb.append(", defaultLevel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZ;
    }

    public C965440b7b() {
        this(null, null);
    }

    public C965440b7b(Map<String, String> map, String str) {
        this.LIZ = map;
        this.LIZIZ = str;
    }
}
