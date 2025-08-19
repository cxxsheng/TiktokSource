package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CW5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CW5 {

    @SerializedName("f")
    public final String LIZ;

    @SerializedName("m")
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CW5)) {
            return false;
        }
        C0CW5 c0cw5 = (C0CW5) obj;
        return Intrinsics.areEqual(this.LIZ, c0cw5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cw5.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicEventProguardResult(sort=");
        sb.append(this.LIZ);
        sb.append(", hashDict=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0CW5() {
        this(null, null);
    }

    public C0CW5(String str, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
