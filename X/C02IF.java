package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02IF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02IF {

    @SerializedName("use_gecko")
    public final int LIZ;

    @SerializedName("dynamic_component_config")
    public final JsonObject LIZIZ;

    @SerializedName("gecko_config")
    public final C02IE LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02IF)) {
            return false;
        }
        C02IF c02if = (C02IF) obj;
        return this.LIZ == c02if.LIZ && Intrinsics.areEqual(this.LIZIZ, c02if.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02if.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        JsonObject jsonObject = this.LIZIZ;
        int iHashCode = (i + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        C02IE c02ie = this.LIZJ;
        return iHashCode + (c02ie != null ? c02ie.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDitoPreloadSettingEntity(useGecko=");
        sb.append(this.LIZ);
        sb.append(", dynamicComponentConfig=");
        sb.append(this.LIZIZ);
        sb.append(", preloadGeckoConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C02IF() {
        this(0, null, null);
    }

    public C02IF(int i, JsonObject jsonObject, C02IE c02ie) {
        this.LIZ = i;
        this.LIZIZ = jsonObject;
        this.LIZJ = c02ie;
    }
}
