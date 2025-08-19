package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061607vf {

    @SerializedName("local_life_poi_request_recommend_new")
    public final Boolean LIZ;

    @SerializedName("local_life_poi_update_tab_id")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2061607vf)) {
            return false;
        }
        C2061607vf c2061607vf = (C2061607vf) obj;
        return Intrinsics.areEqual(this.LIZ, c2061607vf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2061607vf.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRequestRecommendSettingEntity(isPoiRequestRecommendNew=");
        sb.append(this.LIZ);
        sb.append(", isPoiNeedUpdateTabId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C2061607vf(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
