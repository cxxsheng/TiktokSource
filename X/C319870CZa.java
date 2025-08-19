package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319870CZa {

    @SerializedName("text")
    public final Map<String, String> LIZ;

    @SerializedName("sticker")
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319870CZa)) {
            return false;
        }
        C319870CZa c319870CZa = (C319870CZa) obj;
        return Intrinsics.areEqual(this.LIZ, c319870CZa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319870CZa.LIZIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.LIZIZ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CallBack(text=");
        sb.append(this.LIZ);
        sb.append(", sticker=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319870CZa() {
        this(null, null);
    }

    public C319870CZa(Map<String, String> map, Map<String, String> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
