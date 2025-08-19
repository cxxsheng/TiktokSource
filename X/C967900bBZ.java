package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967900bBZ {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("method")
    public final String LIZIZ;

    @SerializedName("headers")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967900bBZ)) {
            return false;
        }
        C967900bBZ c967900bBZ = (C967900bBZ) obj;
        return Intrinsics.areEqual(this.LIZ, c967900bBZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967900bBZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967900bBZ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request(url=");
        sb.append(this.LIZ);
        sb.append(", method=");
        sb.append(this.LIZIZ);
        sb.append(", headers=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C967900bBZ() {
        this(null, null, null);
    }

    public static C967900bBZ LIZ(C967900bBZ c967900bBZ, String str) {
        return new C967900bBZ(str, c967900bBZ.LIZIZ, c967900bBZ.LIZJ);
    }

    public C967900bBZ(String str, String str2, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
    }
}
