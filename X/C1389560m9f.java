package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389560m9f {

    @SerializedName("privacy_button")
    public final Map<String, C1389520m9b> LIZ;

    @SerializedName("barrage")
    public final Map<String, C1389520m9b> LIZIZ;

    @SerializedName("tracking")
    public final Map<String, C0UV4> LIZJ;

    @SerializedName("modify_toast")
    public final Map<String, C1389520m9b> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389560m9f)) {
            return false;
        }
        C1389560m9f c1389560m9f = (C1389560m9f) obj;
        return Intrinsics.areEqual(this.LIZ, c1389560m9f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1389560m9f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1389560m9f.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1389560m9f.LIZLLL);
    }

    public final int hashCode() {
        Map<String, C1389520m9b> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, C1389520m9b> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, C0UV4> map3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, C1389520m9b> map4 = this.LIZLLL;
        return iHashCode3 + (map4 != null ? map4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(privacyButton=");
        sb.append(this.LIZ);
        sb.append(", barrage=");
        sb.append(this.LIZIZ);
        sb.append(", tracking=");
        sb.append(this.LIZJ);
        sb.append(", modifyToast=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C1389520m9b> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, C1389520m9b> LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, C1389520m9b> LIZJ() {
        return this.LIZ;
    }

    public final Map<String, C0UV4> LIZLLL() {
        return this.LIZJ;
    }

    public C1389560m9f() {
        this(null, null, null, null);
    }

    public C1389560m9f(Map<String, C1389520m9b> map, Map<String, C1389520m9b> map2, Map<String, C0UV4> map3, Map<String, C1389520m9b> map4) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = map3;
        this.LIZLLL = map4;
    }
}
