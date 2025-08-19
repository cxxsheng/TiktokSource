package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAJ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAJ {

    @SerializedName("data_hash")
    public final String LIZ;

    @SerializedName("body")
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AAJ)) {
            return false;
        }
        C0AAJ c0aaj = (C0AAJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0aaj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aaj.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeCombineRequestBody(dataHash=");
        sb.append(this.LIZ);
        sb.append(", body=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AAJ() {
        this(null, null);
    }

    public C0AAJ(String str, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
