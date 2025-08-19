package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02IA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02IA {

    @SerializedName("key")
    public String LIZ;

    @SerializedName("url")
    public String LIZIZ;

    @SerializedName("method")
    public String LIZJ;

    @SerializedName("params")
    public Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02IA)) {
            return false;
        }
        C02IA c02ia = (C02IA) obj;
        return Intrinsics.areEqual(this.LIZ, c02ia.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02ia.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02ia.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c02ia.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotSkyLightApiConfig(key=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", method=");
        sb.append(this.LIZJ);
        sb.append(", params=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C02IA() {
        this(null, null, null, null);
    }

    public C02IA(String str, String str2, String str3, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = map;
    }
}
