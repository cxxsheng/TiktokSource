package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341141Gdp {

    @SerializedName("atmosphere_key")
    public final String LIZ;

    @SerializedName("dynamic_atmosphere_icon")
    public final C1484910odS LIZIZ;

    @SerializedName("show_strategy")
    public final C2341161Gdr LIZJ;

    @SerializedName("track_params")
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341141Gdp)) {
            return false;
        }
        C2341141Gdp c2341141Gdp = (C2341141Gdp) obj;
        return Intrinsics.areEqual(this.LIZ, c2341141Gdp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2341141Gdp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2341141Gdp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2341141Gdp.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1484910odS c1484910odS = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1484910odS == null ? 0 : c1484910odS.hashCode())) * 31;
        C2341161Gdr c2341161Gdr = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2341161Gdr == null ? 0 : c2341161Gdr.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeComponentAtmosphereInfo(atmosphereKey=");
        sb.append(this.LIZ);
        sb.append(", dynamicAtmosphereIcon=");
        sb.append(this.LIZIZ);
        sb.append(", showStrategy=");
        sb.append(this.LIZJ);
        sb.append(", trackParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1484910odS LIZIZ() {
        return this.LIZIZ;
    }

    public final C2341161Gdr LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZLLL;
    }

    public C2341141Gdp() {
        this(null, null, null, null);
    }

    public C2341141Gdp(String str, C1484910odS c1484910odS, C2341161Gdr c2341161Gdr, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = c1484910odS;
        this.LIZJ = c2341161Gdr;
        this.LIZLLL = map;
    }
}
