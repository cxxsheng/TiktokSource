package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330710Cr4 {

    @SerializedName("btm_code")
    public final String LIZ;

    @SerializedName("bcm_context")
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C330710Cr4)) {
            return false;
        }
        C330710Cr4 c330710Cr4 = (C330710Cr4) obj;
        return Intrinsics.areEqual(this.LIZ, c330710Cr4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c330710Cr4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTMFields(btmCode=");
        sb.append(this.LIZ);
        sb.append(", bcmContext=");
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

    public C330710Cr4() {
        this(null, null);
    }

    public C330710Cr4(String str, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
