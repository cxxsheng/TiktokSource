package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341131Gdo {

    @SerializedName("atmosphere_key")
    public final String LIZ;

    @SerializedName("dynamic_atmosphere_icon")
    public final C1484910odS LIZIZ;

    @SerializedName("show_strategy")
    public final C2341151Gdq LIZJ;

    @SerializedName("track_params")
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341131Gdo)) {
            return false;
        }
        C2341131Gdo c2341131Gdo = (C2341131Gdo) obj;
        return Intrinsics.areEqual(this.LIZ, c2341131Gdo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2341131Gdo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2341131Gdo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2341131Gdo.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1484910odS c1484910odS = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1484910odS == null ? 0 : c1484910odS.hashCode())) * 31;
        C2341151Gdq c2341151Gdq = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2341151Gdq == null ? 0 : c2341151Gdq.hashCode())) * 31;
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

    public final C2341151Gdq LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZLLL;
    }

    public C2341131Gdo() {
        this(null, null, null, null);
    }

    public C2341131Gdo(String str, C1484910odS c1484910odS, C2341151Gdq c2341151Gdq, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = c1484910odS;
        this.LIZJ = c2341151Gdq;
        this.LIZLLL = map;
    }
}
