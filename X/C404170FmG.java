package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404170FmG {

    @SerializedName("preload_page_name")
    public final Map<String, C0CXM> LIZ;

    @SerializedName("mall_rebuild_prefetch")
    public final ArrayList<String> LIZIZ;

    @SerializedName("mall_rebuild_preload_cache")
    public final ArrayList<String> LIZJ;

    @SerializedName("mall_rebuild_delay_task")
    public final ArrayList<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404170FmG)) {
            return false;
        }
        C404170FmG c404170FmG = (C404170FmG) obj;
        return Intrinsics.areEqual(this.LIZ, c404170FmG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404170FmG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404170FmG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404170FmG.LIZLLL);
    }

    public final int hashCode() {
        Map<String, C0CXM> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        ArrayList<String> arrayList = this.LIZIZ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<String> arrayList3 = this.LIZLLL;
        return iHashCode3 + (arrayList3 != null ? arrayList3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallDrainagePreloadOptAB(pageName=");
        sb.append(this.LIZ);
        sb.append(", mallRebuildPrefetch=");
        sb.append(this.LIZIZ);
        sb.append(", mallRebuildPreloadCache=");
        sb.append(this.LIZJ);
        sb.append(", mallRebuildDelayTask=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, C0CXM> LIZIZ() {
        return this.LIZ;
    }

    public C404170FmG() {
        this(null, null, null, null);
    }

    public C404170FmG(Map<String, C0CXM> map, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3) {
        this.LIZ = map;
        this.LIZIZ = arrayList;
        this.LIZJ = arrayList2;
        this.LIZLLL = arrayList3;
    }
}
