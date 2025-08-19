package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C608302Is {

    @SerializedName("skylight_title")
    public final String LIZ;

    @SerializedName("life_service_entries")
    public final C608202Ir LIZIZ;

    @SerializedName("poi_collect_list")
    public final List<Object> LIZJ;

    @SerializedName("poi_recommendation_list")
    public final List<Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608302Is)) {
            return false;
        }
        C608302Is c608302Is = (C608302Is) obj;
        return Intrinsics.areEqual(this.LIZ, c608302Is.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608302Is.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c608302Is.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c608302Is.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C608202Ir c608202Ir = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c608202Ir == null ? 0 : c608202Ir.hashCode())) * 31;
        List<Object> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Object> list2 = this.LIZLLL;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbySkylightStruct(skylightTitle=");
        sb.append(this.LIZ);
        sb.append(", lifeServiceEntries=");
        sb.append(this.LIZIZ);
        sb.append(", collectList=");
        sb.append(this.LIZJ);
        sb.append(", recommendationList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C608302Is() {
        this("", null, null, null);
    }

    public C608302Is(String str, C608202Ir c608202Ir, List<Object> list, List<Object> list2) {
        this.LIZ = str;
        this.LIZIZ = c608202Ir;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
