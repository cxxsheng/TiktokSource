package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C8J, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C8J {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("loadFrom")
    public final String LIZIZ;

    @SerializedName("headers")
    public final Map<String, String> LIZJ;

    @SerializedName("options")
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1C8J)) {
            return false;
        }
        C1C8J c1c8j = (C1C8J) obj;
        return Intrinsics.areEqual(this.LIZ, c1c8j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1c8j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1c8j.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1c8j.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZLLL;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(url=");
        sb.append(this.LIZ);
        sb.append(", loadFrom=");
        sb.append(this.LIZIZ);
        sb.append(", headers=");
        sb.append(this.LIZJ);
        sb.append(", options=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1C8J(String str, String str2, Map<String, String> map, Map<String, String> map2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
        this.LIZLLL = map2;
    }
}
