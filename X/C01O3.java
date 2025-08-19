package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01O3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01O3 {

    @SerializedName("local_life_poi_dito_translucent")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01O3) && Intrinsics.areEqual(this.LIZ, ((C01O3) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDitoTranslucentSettingEntity(isTranslucent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C01O3(Boolean bool) {
        this.LIZ = bool;
    }
}
