package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bB7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967620bB7 {

    @SerializedName("factor_key_list")
    public final List<String> LIZ;

    @SerializedName("virgo_enable")
    public final int LIZIZ;

    @SerializedName("life_poi_preload_characters_android")
    public final Map<String, Object> LIZJ;

    @SerializedName("strategy_api_config")
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967620bB7)) {
            return false;
        }
        C967620bB7 c967620bB7 = (C967620bB7) obj;
        return Intrinsics.areEqual(this.LIZ, c967620bB7.LIZ) && this.LIZIZ == c967620bB7.LIZIZ && Intrinsics.areEqual(this.LIZJ, c967620bB7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c967620bB7.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ) * 31;
        Map<String, Object> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LIZLLL;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLocalLifeStrategySettingsEntity(factorNameList=");
        sb.append(this.LIZ);
        sb.append(", virgoEnable=");
        sb.append(this.LIZIZ);
        sb.append(", lifePoiPreloadCharacters=");
        sb.append(this.LIZJ);
        sb.append(", strategyApiConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZLLL;
    }

    public C967620bB7() {
        this(null, 1, null, null);
    }

    public C967620bB7(List<String> list, int i, Map<String, ? extends Object> map, Map<String, String> map2) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = map;
        this.LIZLLL = map2;
    }
}
