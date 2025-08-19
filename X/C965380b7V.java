package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965380b7V {

    @SerializedName("icon_enable")
    public final boolean LIZ;

    @SerializedName("detail_image_horizontal_count")
    public final int LIZIZ;

    @SerializedName("detail_image_vertical_count")
    public final int LIZJ;

    @SerializedName("item_configs")
    public final Map<String, C1884220z1V> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965380b7V)) {
            return false;
        }
        C965380b7V c965380b7V = (C965380b7V) obj;
        return this.LIZ == c965380b7V.LIZ && this.LIZIZ == c965380b7V.LIZIZ && this.LIZJ == c965380b7V.LIZJ && Intrinsics.areEqual(this.LIZLLL, c965380b7V.LIZLLL);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Map<String, C1884220z1V> map = this.LIZLLL;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePromoteIconPreloadConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", gameDetailIntroImageCountHorizontal=");
        sb.append(this.LIZIZ);
        sb.append(", gameDetailIntroImageCountVertical=");
        sb.append(this.LIZJ);
        sb.append(", itemConfigs=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, C1884220z1V> LIZLLL() {
        return this.LIZLLL;
    }

    public C965380b7V() {
        this(false, 0, 0, null);
    }

    public C965380b7V(boolean z, int i, int i2, Map<String, C1884220z1V> map) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = map;
    }
}
