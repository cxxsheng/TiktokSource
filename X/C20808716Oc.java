package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20808716Oc {

    @SerializedName("render_cache_valid_time")
    public final Integer LIZ;

    @SerializedName("render_cache_router_keys")
    public final List<String> LIZIZ;

    @SerializedName("render_cache_components_arr")
    public final List<String> LIZJ;

    @SerializedName("render_cache_door")
    public final Boolean LIZLLL;

    @SerializedName("render_pre_request_door")
    public final Boolean LJ;

    @SerializedName("cache_block_rules_list")
    public final List<Map<String, String>> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20808716Oc)) {
            return false;
        }
        C20808716Oc c20808716Oc = (C20808716Oc) obj;
        return Intrinsics.areEqual(this.LIZ, c20808716Oc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20808716Oc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20808716Oc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20808716Oc.LIZLLL) && Intrinsics.areEqual(this.LJ, c20808716Oc.LJ) && Intrinsics.areEqual(this.LJFF, c20808716Oc.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<Map<String, String>> list3 = this.LJFF;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheStrategyConfig(renderCacheValidTime=");
        sb.append(this.LIZ);
        sb.append(", renderCacheRouterKeys=");
        sb.append(this.LIZIZ);
        sb.append(", renderCacheComponentsArr=");
        sb.append(this.LIZJ);
        sb.append(", cacheRenderDoor=");
        sb.append(this.LIZLLL);
        sb.append(", preRequestDoor=");
        sb.append(this.LJ);
        sb.append(", cacheBlockRulesList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Map<String, String>> LIZ() {
        return this.LJFF;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public final List<String> LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LIZ;
    }

    public C20808716Oc() {
        this(300, null, null, Boolean.TRUE, Boolean.TRUE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20808716Oc(Integer num, List<String> list, List<String> list2, Boolean bool, Boolean bool2, List<? extends Map<String, String>> list3) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = bool;
        this.LJ = bool2;
        this.LJFF = list3;
    }
}
