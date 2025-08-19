package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412090Fz2 {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final Map<String, String> LIZ;

    @SerializedName("version_url")
    public final Map<String, C412120Fz5> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412090Fz2)) {
            return false;
        }
        C412090Fz2 c412090Fz2 = (C412090Fz2) obj;
        return Intrinsics.areEqual(this.LIZ, c412090Fz2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412090Fz2.LIZIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, C412120Fz5> map2 = this.LIZIZ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZstdDictConfig(path=");
        sb.append(this.LIZ);
        sb.append(", versionUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public final Map<String, C412120Fz5> LIZIZ() {
        return this.LIZIZ;
    }

    public C412090Fz2() {
        this(null, null);
    }

    public C412090Fz2(Map<String, String> map, Map<String, C412120Fz5> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
